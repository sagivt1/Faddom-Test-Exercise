import { Component, Input, OnChanges, SimpleChanges, ViewChild} from '@angular/core';
import { CommonModule } from '@angular/common';
import { BaseChartDirective } from 'ng2-charts';
import { ChartConfiguration, ChartType} from 'chart.js';

/**
 * Component that visualizes the cpu usage data 
 * using Chart.js and ng2-charts
 * 
 * from: https://valor-software.com/ng2-charts/line
 */
@Component({
  selector: 'app-cpuchart',
  imports: [CommonModule, BaseChartDirective],
  templateUrl: './cpuchart.html',
  styleUrl: './cpuchart.css',
})
export class CpuChart {

  // data from the parent component(cpudata)
  @Input() dataPoints: any[] = [];

  /**
   * Chart data configuration 
   * define label, dataset and styling
   */
  public lineChartData: ChartConfiguration['data'] = {
    labels: [],
    datasets: [
      {
        data: [],
        label: 'CPU Usage',
        backgroundColor: 'rgba(37, 99, 235, 0.1)',
        borderColor: '#2563eb',
        pointBackgroundColor: '#ffffff',
        pointBorderColor: '#2563eb',
        pointHoverBackgroundColor: '#2563eb',
        pointHoverBorderColor: '#ffffff',
        fill: 'origin',
      }
    ]
  }

  /**
   * Chart options Configuration 
   * define axis, animations and more...
   */
  public lineChartOptions: ChartConfiguration['options'] = {
    responsive: true,
    maintainAspectRatio: false,
    animation: false, 
    elements: {
      line: {
        tension: 0, 
      },
      point: {
        radius: 4, 
        hoverRadius: 6
      }
    },
    scales: {
      x: {
        title: { display: true, text: 'Time' }
      },
      y: {
        grace: '5%',
        title: { display: true, text: 'CPU Usage %' }
      }
    },
    plugins: {
      legend: { display: true },
      tooltip: {
        callbacks: {
          label: (context) => ` ${context.parsed.y}%`
        }
      }
    }
  };

  @ViewChild(BaseChartDirective) chart?: BaseChartDirective;

  public lineChartType: ChartType = 'line';

  /**
   * when new data arrive to daataPoints update the dataset
   * @param data New data from parent component
   */
  ngOnChanges(data: SimpleChanges): void {
    if(data['dataPoints'] && this.dataPoints) {
      
      // save leabel from timestamp (HH:MM)
      const labels = this.dataPoints.map(point => {
        return new Date(point.timestamp).toLocaleTimeString([], {
          hour: '2-digit',
          minute: '2-digit'
        });
      });

      // save data from average 
      const data = this.dataPoints.map(point => parseInt(point.average));

       // Update the dataset
      this.lineChartData.datasets[0].data = data;
      this.lineChartData.labels = labels;

      // Refresh the visual
      this.chart?.update();
    } 
  }
}
