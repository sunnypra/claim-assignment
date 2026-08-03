import { Component, OnInit, inject } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { DatePipe, CurrencyPipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { StatusBadgeComponent } from '../../../shared/components/status-badge/status-badge.component';
import { ClaimService } from '../../../core/services/claim.service';

@Component({
  selector: 'app-claim-detail',
  standalone: true,
  imports: [NavbarComponent, StatusBadgeComponent, DatePipe, CurrencyPipe, FormsModule],
  templateUrl: './claim-detail.component.html',
  styleUrls: ['./claim-detail.component.css']
})
export class ClaimDetailComponent implements OnInit {
  claim: any;
  notes: any[] = [];
  events: any[] = [];
  newNote = '';
  
  private claimService = inject(ClaimService);
  private route = inject(ActivatedRoute);
  private router = inject(Router);

  ngOnInit() {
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
    });
  }

  submitNote() {
    if (!this.newNote.trim()) return;
    this.claimService.addNote(this.claim.id, this.newNote).subscribe(() => {
      this.newNote = '';
      this.loadClaim(this.claim.id);
    });
  }

  withdrawClaim() {
    if (confirm('Are you sure you want to withdraw this claim?')) {
      this.claimService.withdrawClaim(this.claim.id).subscribe(() => {
        this.loadClaim(this.claim.id);
      });
    }
  }
}
