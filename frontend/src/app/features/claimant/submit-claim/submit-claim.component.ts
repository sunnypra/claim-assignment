import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { ClaimService } from '../../../core/services/claim.service';

@Component({
  selector: 'app-submit-claim',
  standalone: true,
  imports: [FormsModule, NavbarComponent],
  templateUrl: './submit-claim.component.html',
  styleUrls: ['./submit-claim.component.css']
})
export class SubmitClaimComponent {
  claimData = {
    claimType: 'MOTOR',
    incidentDate: '',
    incidentLocation: '',
    policyNumber: '',
    description: '',
    estimatedLoss: null
  };
  
  successMessage = '';
  error = '';
  
  private claimService = inject(ClaimService);
  private router = inject(Router);

  onSubmit() {
    this.claimService.submitClaim(this.claimData).subscribe({
      next: (res) => {
        this.successMessage = `Claim submitted successfully. Your claim number is: ${res.claimNumber}`;
        setTimeout(() => {
          this.router.navigate(['/claimant/my-claims']);
        }, 3000);
      },
      error: (err) => {
        this.error = 'Failed to submit claim';
      }
    });
  }
}
