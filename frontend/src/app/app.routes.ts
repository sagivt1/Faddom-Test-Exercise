import { Routes } from '@angular/router';
import { Home } from './home/home';
import { Cpudata } from './cpudata/cpudata';

export const routes: Routes = [
    {path: '', component: Home},

    {path: 'cpudata', component: Cpudata},

    {path: '**', redirectTo: ''}

];
