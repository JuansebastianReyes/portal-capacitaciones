import { Component, inject, signal } from '@angular/core';
import { ApiService } from '../core/services/api.service';
import { AuthStore } from '../core/store/auth.store';
import { Router } from '@angular/router';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [ReactiveFormsModule],
  templateUrl: './login.html'
})
export default class LoginPage {
  private api = inject(ApiService);
  private auth = inject(AuthStore);
  private router = inject(Router);
  private fb = inject(FormBuilder);

  loading = signal(false);
  submitError = signal<string | null>(null);
  form = this.fb.group({
    username: ['', [Validators.required, Validators.minLength(3), Validators.maxLength(20)]],
    password: ['', [Validators.required, Validators.minLength(6), Validators.maxLength(50)]],
  });

  login() {
    this.submitError.set(null);
    if (this.form.invalid) { this.form.markAllAsTouched(); return; }
    this.loading.set(true);
    const v = this.form.getRawValue();
    this.api.login(v.username!.trim(), v.password!).subscribe({
      next: (resp) => {
        this.auth.setAuth(resp);
        this.api.currentUser().subscribe(u => this.auth.setUserFromCurrent(u));
        this.router.navigateByUrl('/dashboard');
      },
      error: (err) => {
        this.loading.set(false);
        if (err?.status === 401) {
          this.submitError.set('Usuario o contraseña incorrectos');
        } else {
          this.submitError.set('Error al iniciar sesión. Intenta de nuevo');
        }
      },
      complete: () => this.loading.set(false)
    });
  }
}
