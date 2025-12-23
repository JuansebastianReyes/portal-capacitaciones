import { Component, computed, inject } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { AuthStore } from '../core/store/auth.store';

@Component({
  selector: 'app-header',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './header.html'
})
export class HeaderComponent {
  auth = inject(AuthStore);
  private router = inject(Router);
  isAdmin = computed(() => this.auth.isAdmin());
  logout() { this.auth.clear(); this.router.navigateByUrl('/auth'); }
}
