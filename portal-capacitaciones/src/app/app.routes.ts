import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth.guard';

export const routes: Routes = [
  { path: '', redirectTo: '/auth', pathMatch: 'full' },
  { path: 'auth', loadComponent: () => import('./pages/login'), title: 'Login' },
  { path: 'dashboard', loadChildren: () => import('./pages/dashboard/dashboard.routes'), canActivate: [authGuard] },
  { path: '**', redirectTo: '/auth' }
];
