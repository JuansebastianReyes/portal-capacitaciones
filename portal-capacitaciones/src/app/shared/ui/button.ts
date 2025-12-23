import { Component, input, output } from '@angular/core';

@Component({
  selector: 'ui-button',
  standalone: true,
  templateUrl: './button.html',
})
export class UIButton {
  label = input.required<string>();
  disabled = input<boolean>(false);
  clicked = output<void>();
}
