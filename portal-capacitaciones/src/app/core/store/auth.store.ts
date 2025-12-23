import { Injectable, signal, computed } from '@angular/core';
import { AuthResponse } from '../models/models';

@Injectable({ providedIn: 'root' })
export class AuthStore {
  private tokenSig = signal<string | null>(localStorage.getItem('token'));
  private userSig = signal<AuthResponse | null>(null);

  token = computed(() => this.tokenSig());
  user = computed(() => this.userSig());
  isAuthenticated = computed(() => !!this.token());
  isAdmin = computed(() => this.user()?.role === 'ADMIN');

  setAuth(resp: AuthResponse) {
    this.tokenSig.set(resp.token);
    this.userSig.set(resp);
    localStorage.setItem('token', resp.token);
  }

  setUserFromCurrent(resp: AuthResponse) {
    this.userSig.set(resp);
  }

  clear() {
    this.tokenSig.set(null);
    this.userSig.set(null);
    localStorage.removeItem('token');
    sessionStorage.removeItem('token');
    document.cookie = 'token=; Max-Age=0; path=/';
    document.cookie = 'Authorization=; Max-Age=0; path=/';
  }
}
