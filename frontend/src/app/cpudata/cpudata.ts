import { Component, computed, inject, OnDestroy, Signal} from '@angular/core';
import { CommonModule } from '@angular/common';
import {Router} from '@angular/router';
import { CpuService } from '../services/cpu-service';

import { CpuChart } from '../cpuchart/cpuchart';

/**
 * Presenting the cpu usage data
 */
@Component({
  selector: 'app-cpudata',
  imports: [CommonModule, CpuChart],
  templateUrl: './cpudata.html',
  styleUrl: './cpudata.css',
})
export class Cpudata {

  private router = inject(Router);
  private cpuService = inject(CpuService);
  
  // cpu data from service (signal)
  data = this.cpuService.data;

  intervalInMinutes = computed(() => {
    return (this.data()?.interval || 0) / 60;
  });

  // clear data when component is destroyed 
  ngOnDestroy() {
    this.cpuService.clearData();
  }

  // go back to home page
  goBack() {
    this.router.navigate(['/']);
  }

}
