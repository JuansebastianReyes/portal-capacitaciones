import { Component, inject, signal, computed } from '@angular/core';
import { ApiService } from '../core/services/api.service';
import { UserProgress } from '../core/models/models';

@Component({
  selector: 'app-progress',
  standalone: true,
  templateUrl: './progress.html'
})
export default class ProgressPage {
  private api = inject(ApiService);
  progress = signal<UserProgress[]>([]);
  filter = signal<''|'STARTED'|'COMPLETED'>('');
  view = computed(() => {
    const f = this.filter();
    return this.progress().filter(p => (p.status === 'STARTED' || p.status === 'COMPLETED') && (!f || p.status === f));
  });
  constructor() {
    this.api.listProgress().subscribe(ps => this.progress.set(ps));
  }
}
