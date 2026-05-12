import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class ProgrammeService {

  programme = [
    {
      titre: 'Idéation',
      description: 'Atelier Design Thinking',
      date: 'Mai 2025'
    },
    {
      titre: 'Business Model',
      description: 'Canvas + étude marché',
      date: 'Juin 2025'
    }
  ];

  getProgramme() {
    return this.programme;
  }

  addProgramme(item: any) {
    this.programme.push(item);
  }
}