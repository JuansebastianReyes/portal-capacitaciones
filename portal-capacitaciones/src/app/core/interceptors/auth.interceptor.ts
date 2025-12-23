import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { Router } from '@angular/router';
import { catchError, throwError } from 'rxjs';
import { AuthStore } from '../store/auth.store';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const token = localStorage.getItem('token');
  if (token) {
    req = req.clone({ setHeaders: { Authorization: `Bearer ${token}` } });
  }
  const router = inject(Router);
  const auth = inject(AuthStore);
  return next(req).pipe(
    catchError(err => {
      if (err?.status === 401) {
        auth.clear();
        router.navigateByUrl('/auth');
      }
      return throwError(() => err);
    })
  );
};
