import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Cpudata } from './cpudata';

describe('Cpudata', () => {
  let component: Cpudata;
  let fixture: ComponentFixture<Cpudata>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Cpudata]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Cpudata);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
