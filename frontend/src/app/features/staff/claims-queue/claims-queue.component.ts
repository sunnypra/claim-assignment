import { Component, OnInit, inject } from '@angular/core';
import { Router } from '@angular/router';
import { DatePipe, CurrencyPipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { StatusBadgeComponent } from '../../../shared/components/status-badge/status-badge.component';
import { ClaimService } from '../../../core/services/claim.service';
import { Claim } from '../../../core/models/claim.model';

@Component({
  selector: 'app-claims-queue',
  standalone: true,
  imports: [NavbarComponent, StatusBadgeComponent, DatePipe, CurrencyPipe, FormsModule],
  templateUrl: './claims-queue.component.html',
  styleUrls: ['./claims-queue.component.css']
})
export class ClaimsQueueComponent implements OnInit {
  claims: Claim[] = [];
  filteredClaims: Claim[] = [];
  
  filterStatus = '';
  filterType = '';
  
  private claimService = inject(ClaimService);
  private router = inject(Router);

  ngOnInit() {
    this.loadClaims();
  }

  loadClaims() {
    this.claimService.getAllClaims().subscribe(data => {
      this.claims = data;
      this.applyFilters();
    });
  }

  applyFilters() {
    this.filteredClaims = this.claims.filter(c => {
      const matchStatus = !this.filterStatus || c.status === this.filterStatus;
      const matchType = !this.filterType || c.claimType === this.filterType;
      return matchStatus && matchType;
    });
  }

  viewReview(id: number) {
    this.router.navigate(['/staff/claim-review', id]);
  }
}
