import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Incubateur } from './incubateur';

describe('Incubateur', () => {
  let component: Incubateur;
  let fixture: ComponentFixture<Incubateur>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Incubateur],
    }).compileComponents();

    fixture = TestBed.createComponent(Incubateur);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
