import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, Observable } from 'rxjs';

export interface Phase {
  id?: number;
  name: string;
  icon: string;
  iconBg: string;
  color: string;
  duration: string;
  items: string[];
}

@Injectable({ providedIn: 'root' })
export class PhaseService {

  private apiUrl = 'http://localhost:8082/api/phases';

  // ── Source partagée entre incubateur et porteur ──────────
  private phasesSubject = new BehaviorSubject<Phase[]>(this.loadFromStorage());
  phases$ = this.phasesSubject.asObservable();

  constructor(private http: HttpClient) {
    // Essaie de charger depuis le backend au démarrage
    this.http.get<Phase[]>(this.apiUrl).subscribe({
      next: (data) => {
        if (data && data.length > 0) {
          this.phasesSubject.next(data);
          this.saveToStorage(data);
        }
      },
      error: () => {
        // Fallback : localStorage ou données par défaut
        const local = this.loadFromStorage();
        this.phasesSubject.next(local);
      }
    });
  }

  // ── Getter courant ────────────────────────────────────────
  get phases(): Phase[] {
    return this.phasesSubject.getValue();
  }

  // ── CRUD ─────────────────────────────────────────────────
  addPhase(phase: Phase): void {
    this.http.post<Phase>(this.apiUrl, phase).subscribe({
      next: (created) => this.update([...this.phases, created]),
      error: ()        => this.update([...this.phases, phase])
    });
  }

  updatePhase(index: number, phase: Phase): void {
    const list = [...this.phases];
    if (phase.id) {
      this.http.put<Phase>(`${this.apiUrl}/${phase.id}`, phase).subscribe({
        next: (updated) => { list[index] = updated; this.update(list); },
        error: ()        => { list[index] = phase;   this.update(list); }
      });
    } else {
      list[index] = phase;
      this.update(list);
    }
  }

  deletePhase(index: number): void {
    const phase = this.phases[index];
    const list  = this.phases.filter((_, i) => i !== index);
    if (phase.id) {
      this.http.delete(`${this.apiUrl}/${phase.id}`).subscribe({
        next: () => this.update(list),
        error: () => this.update(list)
      });
    } else {
      this.update(list);
    }
  }

  saveAll(): void {
    this.saveToStorage(this.phases);
  }

  // ── Helpers ───────────────────────────────────────────────
  private update(phases: Phase[]): void {
    this.phasesSubject.next(phases);
    this.saveToStorage(phases);
  }

  private saveToStorage(phases: Phase[]): void {
    localStorage.setItem('s2t_phases', JSON.stringify(phases));
  }

  private loadFromStorage(): Phase[] {
    try {
      const saved = localStorage.getItem('s2t_phases');
      if (saved) return JSON.parse(saved);
    } catch {}
    return this.defaultPhases();
  }

  private defaultPhases(): Phase[] {
    return [
      { name: 'Idéation',                   icon: '💡', iconBg: '#ede9fe', color: '#7c3aed', duration: '1 mois', items: ['Atelier Design Thinking', 'Mme. Sameh Chenni, ESECT'] },
      { name: 'Business Model & Stratégie', icon: '🎯', iconBg: '#dbeafe', color: '#3b82f6', duration: '1 mois', items: ['Atelier Green BMC', 'Experte en Développement Durable', 'Veille marché'] },
      { name: 'Étude de faisabilité',       icon: '📊', iconBg: '#d1fae5', color: '#10b981', duration: '1 mois', items: ['Propriété Intellectuelle', 'Étude financière: Mme Lamia Ben Ammar'] },
      { name: 'Solution et Prototypage',    icon: '⚡', iconBg: '#ffedd5', color: '#f97316', duration: '1 mois', items: ['Atelier PoC Timmo Vanderbeek', 'Stages d\'immersion S2T'] },
      { name: 'Branding',                   icon: '📣', iconBg: '#fce7f3', color: '#ec4899', duration: '1 mois', items: ['Marketing digital et Veille E-réputation', 'Techniques de communication'] },
      { name: 'Préparation incubation',     icon: '🚀', iconBg: '#dcfce7', color: '#22c55e', duration: '1 mois', items: ['Atelier pre label Startup ACT', 'Networking investisseurs', 'Pitch jury experts'] },
    ];
  }
}