import { Component, input, output } from '@angular/core';

export type CourseVM = { id: number; title: string; description?: string; module: string; badgeUrl?: string; status?: 'STARTED'|'COMPLETED'|null };

@Component({
  selector: 'course-card',
  standalone: true,
  templateUrl: './course-card.html'
})
export class CourseCard {
  course = input.required<CourseVM>();
  start = output<number>();
  complete = output<number>();
}
