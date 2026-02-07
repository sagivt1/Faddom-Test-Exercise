import { inject, Injectable, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { DataResponse } from '../models/dataresponse';
import { tap } from 'rxjs/operators';
import { environment } from '../../environments/environment';

/**
 * Service for holding the cpu usage data received from the backend server
 * and to provide the data to the components.
 */
@Injectable({
  providedIn: 'root',
})
export class CpuService {
  private http = inject(HttpClient);

  // signal to hold data received from backend
  public data = signal<DataResponse | undefined>(undefined);

  // url to ip endpoint from environment
  private readonly API_URL = `${environment.apiUrl}/cpu-usage`
  
  /**
   * Send post request to backend and save the response in the data signal.
   * @param request - data send to backend contains ip, start time, end time and interval.
   * @returns Observable of the http response.
   */
  getCpuUsageData(request: any) {
  
    return this.http.post(this.API_URL, request)
      .pipe(
        tap(response => { 
          this.data.set(response as DataResponse);
        })
      );
  }

  clearData() {
      this.data.set(undefined);
  }


}