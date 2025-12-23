import { Component, inject, signal } from '@angular/core';
import { ApiService } from '../../core/services/api.service';
import { Course } from '../../core/models/models';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';

@Component({
  selector: 'app-admin',
  standalone: true,
  imports: [ReactiveFormsModule],
  templateUrl: './admin.html'
})
export default class AdminPage {
  private api = inject(ApiService);
  private fb = inject(FormBuilder);
  courses = signal<Course[]>([]);
  editingId = signal<number | null>(null);
  modules = ['Fullstack', 'APIs e Integraciones', 'Cloud', 'Data Engineer'];
  form = this.fb.group({
    title: ['', [Validators.required, Validators.maxLength(100)]],
    module: ['', [Validators.required, Validators.maxLength(50)]],
    description: ['', [Validators.maxLength(10000)]],
    badgeUrl: ['', [Validators.maxLength(200)]],
  });

  constructor() { this.load(); }
  load() { this.api.listCourses().subscribe(cs => this.courses.set(cs)); }
  edit(c: Course) {
    this.editingId.set(c.id!);
    this.form.patchValue({
      title: c.title,
      description: c.description || '',
      module: c.module,
      badgeUrl: c.badgeUrl || ''
    });
  }
  reset() {
    this.editingId.set(null);
    this.form.reset();
  }
  save() {
    if (this.form.invalid) { this.form.markAllAsTouched(); return; }
    const v = this.form.getRawValue();
    const course: Course = { title: v.title!, description: v.description || '', module: v.module!, badgeUrl: v.badgeUrl || '' };
    const op = this.editingId() ? this.api.updateCourse(this.editingId()!, course) : this.api.createCourse(course);
    op.subscribe(() => { this.reset(); this.load(); });
  }
}
