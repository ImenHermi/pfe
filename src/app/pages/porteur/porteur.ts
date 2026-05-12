import { Component, OnInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule, Router } from '@angular/router';
import { Subscription } from 'rxjs';
import { PhaseService, Phase } from '../../services/phase.service';

@Component({
  selector: 'app-porteur',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './porteur.html',
  styleUrls: ['./porteur.css'],
})
export class PorteurComponent implements OnInit, OnDestroy {

  // ── Navigation ────────────────────────────────────────────
  activeNav = 'tableau';

  // ── Phases depuis le service partagé ─────────────────────
  phases: Phase[] = [];
  currentPhaseIndex = 0; // phase actuelle du porteur (0 = Idéation)

  private sub!: Subscription;

  constructor(
    private phaseService: PhaseService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.sub = this.phaseService.phases$.subscribe(p => {
      this.phases = p;
    });
  }

  ngOnDestroy(): void { this.sub?.unsubscribe(); }

  // ── KPI calculés dynamiquement ────────────────────────────
  get currentPhaseName(): string {
    return this.phases[this.currentPhaseIndex]?.name || '—';
  }

  get progressPct(): number {
    if (!this.phases.length) return 0;
    return Math.round((this.currentPhaseIndex / this.phases.length) * 100);
  }

  get nextJalon(): string {
    const next = this.phases[this.currentPhaseIndex];
    return next?.items[0] || '—';
  }

  // ── Navigation ────────────────────────────────────────────
  goTo(path: string): void {
    this.router.navigate([path]);
  }

  setNav(nav: string): void {
    this.activeNav = nav;
  }
}