import { Routes } from '@angular/router';
import { HomeComponent } from './pages/home/home';
import { LoginComponent } from './modules/login/login';
import { RegisterComponent } from './pages/register/register';
import { PorteurComponent } from './pages/porteur/porteur';
import { AdminComponent } from './pages/admin/admin';
import { IncubateurComponent } from './pages/incubateur/incubateur';
import { DashboardComponent } from './pages/pagesIncubateur/dashboard/dashboard';
import { ProgrammeComponent } from './pages/pagesIncubateur/programme/programme';
import { DocumentsComponent } from './pages/pagesIncubateur/documents/documents';
import { EvaluationsComponent } from './pages/pagesIncubateur/evaluations/evaluations';
import { MessagesComponent } from './pages/pagesIncubateur/messages/messages';
import { ProfilComponent } from './pages/pagesIncubateur/profil/profil';
import { ParametresComponent } from './pages/pagesIncubateur/paramètres/parametres';




export const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },

  // 🔥 dashboards
  { path: 'porteur', component: PorteurComponent },
  { path: 'admin', component: AdminComponent },
  { path: 'incubateur', component: IncubateurComponent },
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },

  { path: 'dashboard', component: DashboardComponent },
  { path: 'programme', component: ProgrammeComponent },
  { path: 'documents', component: DocumentsComponent },
  { path: 'evaluations', component: EvaluationsComponent },
  { path: 'messages', component: MessagesComponent },
  { path: 'profil', component: ProfilComponent },
  { path: 'parametres', component: ParametresComponent }
];