import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Home } from './home';
import { CpuService } from '../services/cpu-service';
import { Mocked, vi } from 'vitest';
import { of } from 'rxjs';
import { Router } from '@angular/router';


describe('Home', () => {
  let component: Home;
  let fixture: ComponentFixture<Home>;

  beforeEach(async () => {
   
    await TestBed.configureTestingModule({
      imports: [Home],
    })
    .compileComponents();

    fixture = TestBed.createComponent(Home);
    component = fixture.componentInstance;

    // setting default invalid data
    component.dataRequest = {
      ip: '999.999.999.999',
      start: '2026-01-01T12:00',
      end: '2026-01-01T11:00',
      interval: 0
    }

    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should set error for invalid data', () => {
    
    component.onSubmit();

    expect(component.error.ip()).toBe('Invalid IP address');
    expect(component.error.start()).toBe('Start date must be before end date');
    expect(component.error.end()).toBe('End date must be after start date');
    expect(component.error.interval()).toBe('Interval must be greater than 1');
  });

});
