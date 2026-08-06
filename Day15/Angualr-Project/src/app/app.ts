import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
// import { MyComponent } from './Components/my-comaponent/my-component';
import { Dashboard } from './Components/dashboard/dashboard';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet,Dashboard],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('Angualr-Project');
}
