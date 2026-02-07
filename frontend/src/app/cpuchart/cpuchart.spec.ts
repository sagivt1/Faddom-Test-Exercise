import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CpuChart } from './cpuchart';

describe('Cpuchart', () => {
  let component: CpuChart;
  let fixture: ComponentFixture<CpuChart>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CpuChart]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CpuChart);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
