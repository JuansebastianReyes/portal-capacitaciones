import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthStore } from '../store/auth.store';

export const roleGuardFactory = (role: string): CanActivateFn => () => {
  const auth = inject(AuthStore);
  const router = inject(Router);
  if (!auth.isAuthenticated()) { router.navigateByUrl('/auth'); return false; }
  if (auth.user()?.role !== role) { router.navigateByUrl('/dashboard'); return false; }
  return true;
};

