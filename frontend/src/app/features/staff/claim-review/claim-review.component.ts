import { Component, OnInit, inject } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { DatePipe, CurrencyPipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { StatusBadgeComponent } from '../../../shared/components/status-badge/status-badge.component';
import { ClaimService } from '../../../core/services/claim.service';
import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-claim-review',
  standalone: true,
  imports: [NavbarComponent, StatusBadgeComponent, DatePipe, CurrencyPipe, FormsModule],
  templateUrl: './claim-review.component.html',
  styleUrls: ['./claim-review.component.css']
})
export class ClaimReviewComponent implements OnInit {
  claim: any;
  notes: any[] = [];
  events: any[] = [];
  newNote = '';
  settleAmount: number | null = null;
  currentUser: any;
  
  private claimService = inject(ClaimService);
  private authService = inject(AuthService);
  private route = inject(ActivatedRoute);

  ngOnInit() {
    this.currentUser = this.authService.getCurrentUser();
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.loadClaim(Number(id));
    }
  }

  loadClaim(id: number) {
    this.claimService.getClaim(id).subscribe(data => {
      this.claim = data.claim;
      this.notes = data.notes;
      this.events = data.events;
      if (!this.settleAmount && this.claim.estimatedLoss) {
        this.settleAmount = this.claim.estimatedLoss;
      }
    });
  }

  assignToMe() {
    this.claimService.assignClaim(this.claim.id, this.currentUser.userId).subscribe(() => this.loadClaim(this.claim.id));
  }

  approve() {
    // Basic mock: we'll use settle to approve/settle.
    if (this.settleAmount) {
      this.claimService.settleClaim(this.claim.id, this.settleAmount).subscribe(() => this.loadClaim(this.claim.id));
    }
  }

  reject() {
    this.claimService.rejectClaim(this.claim.id).subscribe(() => this.loadClaim(this.claim.id));
  }

  requestInfo() {
    this.claimService.requestInfo(this.claim.id).subscribe(() => this.loadClaim(this.claim.id));
  }

  submitNote() {
    if (!this.newNote.trim()) return;
    this.claimService.addStaffNote(this.claim.id, this.newNote).subscribe(() => {
      this.newNote = '';
      this.loadClaim(this.claim.id);
    });
  }
}
