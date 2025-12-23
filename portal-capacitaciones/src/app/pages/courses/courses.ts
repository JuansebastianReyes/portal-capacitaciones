import { Component, inject, signal, computed } from '@angular/core';
import { ApiService } from '../../core/services/api.service';
import { Course } from '../../core/models/models';
import { CourseCard, CourseVM } from './course-card';
import { AuthStore } from '../../core/store/auth.store';

const MODULES = ['Fullstack', 'APIs e Integraciones', 'Cloud', 'Data Engineer'];

@Component({
  selector: 'app-courses',
  standalone: true,
  imports: [CourseCard],
  templateUrl: './courses.html'
})
export default class CoursesPage {
  private api = inject(ApiService);
  private auth = inject(AuthStore);
  modules = MODULES;
  module = signal<string>('');
  courses = signal<Course[]>([]);
  progressByCourse = signal<Record<number, 'STARTED'|'COMPLETED'|null>>({});

  constructor() {
    this.loadCourses();
    if (this.auth.isAuthenticated()) this.loadProgress();
  }

  loadCourses() {
    this.api.listCourses().subscribe(cs => this.courses.set(cs));
  }

  loadProgress() {
    this.api.listProgress().subscribe(ps => {
      const map: Record<number, 'STARTED'|'COMPLETED'|null> = {};
      ps.forEach(p => { map[p.courseId] = p.status as any; });
      this.progressByCourse.set(map);
    });
  }

  viewCourses = computed<CourseVM[]>(() => {
    const mod = this.module();
    return this.courses()
      .filter(c => !mod || c.module === mod)
      .map(c => ({ ...c, id: c.id!, status: this.progressByCourse()[c.id!] ?? null }));
  });

  onStart(courseId: number) {
    this.api.startCourse(courseId).subscribe(p => {
      const map = { ...this.progressByCourse() };
      map[courseId] = p.status as any;
      this.progressByCourse.set(map);
    });
  }

  onComplete(courseId: number) {
    this.api.completeCourse(courseId).subscribe(p => {
      const map = { ...this.progressByCourse() };
      map[courseId] = p.status as any;
      this.progressByCourse.set(map);
    });
  }
}
