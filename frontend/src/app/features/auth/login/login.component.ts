import { Component, inject } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, RouterLink],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  email = '';
  password = '';
  error = '';
  
  private authService = inject(AuthService);
  private router = inject(Router);

  onSubmit() {
    this.authService.login({ email: this.email, password: this.password }).subscribe({
      next: () => {
        const user = this.authService.getCurrentUser();
        if (user && user.role === 'CLAIMANT') {
          this.router.navigate(['/claimant/my-claims']);
        } else {
          this.router.navigate(['/staff/claims-queue']);
        }
      },
      error: (err: any) => {
        this.error = 'Invalid email or password';
      }
    });
  }
}
