import { Routes } from '@angular/router';
import { roleGuardFactory } from '../../core/guards/role.guard';

const routes: Routes = [
  {
    path: '',
    loadComponent: () => import('./dashboard'),
    children: [
      { path: '', redirectTo: 'courses', pathMatch: 'full' },
      { path: 'courses', loadComponent: () => import('../courses/courses'), title: 'Cursos' },
      { path: 'progress', loadComponent: () => import('../progress'), title: 'Progreso' },
      { path: 'admin', loadComponent: () => import('../admin/admin'), canActivate: [roleGuardFactory('ADMIN')], title: 'Admin' },
      { path: '**', redirectTo: 'courses' },
    ],
  },
];

export default routes;

