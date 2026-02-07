import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { DataRequest } from '../models/datarequest';
import { CpuService } from '../services/cpu-service';
import { Router } from '@angular/router';

/**
 * Main page for the user to provide input.
 * validate data and navigation.
 */
@Component({
  selector: 'app-home',
  imports: [FormsModule],
  templateUrl: './home.html',
  styleUrl: './home.css',
})

export class Home {
  
  private router = inject(Router);
  private cpuService = inject(CpuService);

  // Track lodaing state to prevent more than one button pressing 
  isLoading = signal<boolean>(false);

  // Hold data input set to defaults values
  dataRequest: DataRequest = {
    ip: '',
    start: '',
    end: '',
    interval: 1
  }

  // validation ms errors for each invalid input
  error = {
    ip: signal<string>(''),
    start: signal<string>(''),
    end: signal<string>(''),
    interval: signal<string>('')
  }

  // Submit event handler
  onSubmit() {

    // Reset errors and Stop if input is invalid 
    this.clearErrors();
    if(!this.isValid()){      
      return;
    }

    
    this.isLoading.set(true);

    // data to be sent to the backend
    const data = {
      ip: this.dataRequest.ip,
      start: this.dataRequest.start + ':00Z',
      end: this.dataRequest.end + ':00Z',
      interval: (this.dataRequest.interval * 60).toString()
    }


    // send and receive data from backend 
    // if successed navigate to cpudata
    this.cpuService.getCpuUsageData(data).subscribe({
      next: (response) => {
        this.router.navigate(['/cpudata']);
      },
      error: (err) =>{
        console.log(err.message)
        this.isLoading.set(false);
      }
    });
   
}

/**
 * input validation
 * @returns true if all check pass else false.
 */
private isValid(): boolean {

    let isValid: boolean = true;
    

    if(this.dataRequest.interval <= 0) {
      this.error.interval.set('Interval must be greater than 1');
      isValid = false;
    }

    if(!this.dataRequest.start || !this.dataRequest.end) {
      this.error.start.set('Start date is required');
      this.error.end.set('End date is required');
      isValid = false;
    }

    const start = new Date(this.dataRequest.start);
    const end  = new Date(this.dataRequest.end);

    if(start >= end) {
      this.error.start.set('Start date must be before end date');
      this.error.end.set('End date must be after start date');
      isValid = false;
    }

    const ipPattern = /^(?:(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.){3}(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$/;
    if(!ipPattern.test(this.dataRequest.ip)) {
      this.error.ip.set('Invalid IP address');
      isValid = false;
    }
    return isValid;
  }

  private clearErrors() {
    this.error.ip.set('');
    this.error.start.set('');
    this.error.end.set('');
    this.error.interval.set('');
  }
}


