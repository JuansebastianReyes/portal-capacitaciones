import { Component, input, output } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'ui-input',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './input.html',
})
export class UIInput {
  label = input<string>('');
  type = input<'text'|'password'|'number'>('text');
  placeholder = input<string>('');
  value = input<string>('');
  changed = output<string>();
  model = this.value();
}
