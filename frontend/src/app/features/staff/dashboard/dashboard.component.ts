import { Component, OnInit, inject } from '@angular/core';
import { CurrencyPipe } from '@angular/common';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';
import { DashboardService } from '../../../core/services/dashboard.service';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [NavbarComponent, CurrencyPipe],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {
  summary: any = {};
  exposure: any[] = [];
  workload: any[] = [];
  
  private dashboardService = inject(DashboardService);

  ngOnInit() {
    this.dashboardService.getSummary().subscribe(data => this.summary = data);
    this.dashboardService.getExposure().subscribe(data => this.exposure = data);
    this.dashboardService.getWorkload().subscribe(data => this.workload = data);
  }
}
