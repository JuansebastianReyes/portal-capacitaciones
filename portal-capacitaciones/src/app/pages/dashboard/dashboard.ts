import { Component } from '@angular/core';
import { HeaderComponent } from "../../layout/header";
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  templateUrl: './dashboard.html',
  imports: [HeaderComponent, RouterOutlet]
})
export default class DashboardPage {}
