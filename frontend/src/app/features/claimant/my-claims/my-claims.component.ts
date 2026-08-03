import { Component, OnInit, inject } from '@angular/core';
import { Router } from '@angular/router';
import { DatePipe, CurrencyPipe } from '@angular/common';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { StatusBadgeComponent } from '../../../shared/components/status-badge/status-badge.component';
import { ClaimService } from '../../../core/services/claim.service';
import { Claim } from '../../../core/models/claim.model';

@Component({
  selector: 'app-my-claims',
  standalone: true,
  imports: [NavbarComponent, StatusBadgeComponent, DatePipe, CurrencyPipe],
  templateUrl: './my-claims.component.html',
  styleUrls: ['./my-claims.component.css']
})
export class MyClaimsComponent implements OnInit {
  claims: Claim[] = [];
  private claimService = inject(ClaimService);
  private router = inject(Router);

  ngOnInit() {
    this.loadClaims();
  }

  loadClaims() {
    this.claimService.getMyClaims().subscribe(data => {
      this.claims = data;
    });
  }

  viewDetail(id: number) {
    this.router.navigate(['/claimant/claim-detail', id]);
  }
}
