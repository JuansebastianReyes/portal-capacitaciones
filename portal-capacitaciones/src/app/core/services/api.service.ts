import { inject, Injectable, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Course, AuthResponse, UserProgress } from '../models/models';

const BASE_URL = 'http://localhost:8080';

@Injectable({ providedIn: 'root' })
export class ApiService {
  private http = inject(HttpClient);
  baseUrl = signal(BASE_URL);

  login(username: string, password: string) {
    return this.http.post<AuthResponse>(`${this.baseUrl()}/api/auth/login`, { username, password });
  }

  currentUser() {
    return this.http.get<AuthResponse>(`${this.baseUrl()}/api/auth/current-user`);
  }

  listCourses(module?: string) {
    const url = module ? `${this.baseUrl()}/api/courses?module=${encodeURIComponent(module)}` : `${this.baseUrl()}/api/courses`;
    return this.http.get<Course[]>(url);
  }

  getCourse(id: number) {
    return this.http.get<Course>(`${this.baseUrl()}/api/courses/${id}`);
  }

  createCourse(course: Course) {
    return this.http.post<Course>(`${this.baseUrl()}/api/courses`, course);
  }

  updateCourse(id: number, course: Course) {
    return this.http.put<Course>(`${this.baseUrl()}/api/courses/${id}`, course);
  }

  listProgress() {
    return this.http.get<UserProgress[]>(`${this.baseUrl()}/api/progress`);
  }

  startCourse(courseId: number) {
    return this.http.post<UserProgress>(`${this.baseUrl()}/api/progress/${courseId}/start`, {});
  }

  completeCourse(courseId: number) {
    return this.http.post<UserProgress>(`${this.baseUrl()}/api/progress/${courseId}/complete`, {});
  }
}
