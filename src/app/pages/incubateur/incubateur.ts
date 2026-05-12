import { Component, OnInit, OnDestroy, HostListener, ViewEncapsulation } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { HttpClient, HttpClientModule, HttpParams, HttpHeaders } from '@angular/common/http';

interface StartupDTO    { id:number; nom:string; fondateur:string; secteur:string; phase:string; progress:number; aiScore:number; statut:string; statusLabel:string; couleur:string; initiales:string; description?:string; }
interface DashboardStats{ totalStartups:number; startupsActives:number; startupsEnAttente:number; startupsTerminees:number; scoreIAMoyen:number; secteurs:{name:string;count:number;pct:number}[]; }
interface EvenementDTO  { id:number; titre:string; type:string; typeLabel:string; date:string; day:string; month:string; heureDebut:string; heureFin:string; lieu?:string; }
interface DocumentDTO   { id:number; nom:string; type:string; taille:string; chemin?:string; statut:string; startupNom:string; startupId?:number; uploadedAt:string; }
interface EvaluationDTO { id:number; scoreIA:number; scoreMarket:number; scoreTeam:number; scoreTech:number; scoreFinance:number; commentaire:string; statut:string; startupNom:string; startupId:number; evaluateur:string; createdAt:string; }
interface MessageDTO    { id:number; sender:string; receiver:string; content:string; type:string; lu:boolean; sentAt:string; }
interface Phase         { id?:number; numero:number; mois:string; titre:string; icone:string; description:string; couleur:string; }
interface Contact       { email:string; role:'porteur'|'expert'|'incubateur'; unread:number; }

@Component({
  selector: 'app-incubateur',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule, HttpClientModule],
  templateUrl: './incubateur.html',
  styleUrls: ['./incubateur.css'],
  encapsulation: ViewEncapsulation.None
})
export class IncubateurComponent implements OnInit, OnDestroy {

  private api = 'http://localhost:8083/api';
  private get incId() { return localStorage.getItem('userId') || '1'; }
  private get h() { return new HttpHeaders({ Authorization: 'Bearer ' + (localStorage.getItem('token') || '') }); }

  page='dashboard'; sidebarOpen=true; showUserMenu=false; isLoading=false;
  toasts: {id:number;msg:string;type:string}[] = [];
  private tid=0; private poll:any;

  currentUser = {
    name:     localStorage.getItem('email') || 'Incubateur',
    initials: (localStorage.getItem('email') || 'IN').substring(0,2).toUpperCase(),
    email:    localStorage.getItem('email') || '',
    role:     'Incubateur'
  };

  // Dashboard
  stats: DashboardStats = {totalStartups:0,startupsActives:0,startupsEnAttente:0,startupsTerminees:0,scoreIAMoyen:0,secteurs:[]};
  activites:any[]=[]; upcomingEvents:EvenementDTO[]=[]; unreadCount=0;
  upcomingRdv:EvenementDTO|null=null; rdvDaysLeft=0;

  // Startups
  startups:StartupDTO[]=[]; filteredStartups:StartupDTO[]=[]; searchQuery=''; activeFilter='tous';
  sortField=''; sortDir:'asc'|'desc'='asc'; currentPage=1; itemsPerPage=5;
  filterOptions=[{key:'tous',label:'Tous'},{key:'actif',label:'Actif'},{key:'en_attente',label:'En attente'},{key:'termine',label:'Terminé'}];
  sectorOptions=['Agriculture','EdTech','HealthTech','FinTech','Logistique','GreenTech','E-commerce'];
  phaseOptions=['Idéation','Amorçage','Croissance','Expansion','Déploiement'];
  showFormModal=false; showViewModal=false; showDeleteModal=false; editMode=false; isSaving=false; isDeleting=false;
  selectedStartup:StartupDTO|null=null; startupToDelete:StartupDTO|null=null;
  formErrors:{nom?:boolean;fondateur?:boolean}={};
  formData={nom:'',fondateur:'',secteur:'Agriculture',phase:'Idéation',aiScore:70,statut:'actif',progress:50,description:''};

  // Programme
  phases:Phase[]=[
    {id:1,numero:1,mois:'MOIS 1',titre:'Idéation & Validation',    icone:'💡',description:'Analyse du problème et validation de l\'idée.',    couleur:'#7c3aed'},
    {id:2,numero:2,mois:'MOIS 2',titre:'Business Model & Stratégie',icone:'🎯',description:'Modèle économique et proposition de valeur.',       couleur:'#3b82f6'},
    {id:3,numero:3,mois:'MOIS 3',titre:'Étude de faisabilité',      icone:'📊',description:'Analyse technique, financière et opérationnelle.', couleur:'#10b981'},
    {id:4,numero:4,mois:'MOIS 4',titre:'Solution et Prototypage',   icone:'⚡',description:'MVP, tests utilisateurs et itérations.',           couleur:'#f59e0b'},
    {id:5,numero:5,mois:'MOIS 5',titre:'Branding',                  icone:'🎨',description:'Identité de marque et marketing.',                 couleur:'#ec4899'},
    {id:6,numero:6,mois:'MOIS 6',titre:"Préparation à l'incubation",icone:'🚀',description:'Pitch, financement et plan de croissance.',        couleur:'#6366f1'}
  ];
  programmeStatut='actif'; showPhaseModal=false; isSavingPhase=false; editPhaseMode=false;
  phaseToDelete:Phase|null=null; showPhaseDeleteModal=false;
  phaseForm:Phase={numero:1,mois:'MOIS 1',titre:'',icone:'📌',description:'',couleur:'#7c3aed'};
  iconOptions=['💡','🎯','📊','⚡','🎨','🚀','📋','🤝','💰','📱','🔬','🌱','🏆','🔧','📈'];
  colorOptions=['#7c3aed','#3b82f6','#10b981','#f59e0b','#ec4899','#6366f1','#f43f5e','#14b8a6','#22c55e','#a855f7'];

  // Événements — dates en string ISO pour le binding HTML
  allEvents:EvenementDTO[]=[]; showEventModal=false; isSavingEvent=false;
  eventForm = {
    titre:      '',
    type:       'workshop',
    date:       '',          // format 'YYYY-MM-DD' (input type=date)
    heureDebut: '09:00',     // format 'HH:mm'     (input type=time)
    heureFin:   '11:00',     // format 'HH:mm'
    lieu:       '',
    description:''
  };

  // Documents
  documents:DocumentDTO[]=[]; filteredDocuments:DocumentDTO[]=[]; docFilter='tous'; docSearch='';
  isDragging=false; isUploading=false; uploadProgress=0; uploadFileName='';
  showDocDeleteModal=false; isDeletingDoc=false; docToDelete:DocumentDTO|null=null;

  // Évaluations
  evaluations:EvaluationDTO[]=[]; showEvalModal=false; isSavingEval=false;
  evalForm={startupId:0,scoreIA:70,scoreMarket:70,scoreTeam:70,scoreTech:70,scoreFinance:70,commentaire:''};

  // Messages
  contacts:Contact[]=[]; filteredContacts:Contact[]=[]; contactFilter='tous';
  activeContact=''; activeContactRole=''; messages:MessageDTO[]=[]; newMessage='';

  constructor(private http:HttpClient, private router:Router) {}

  ngOnInit() {
    this.loadDashboard();
    this.poll = setInterval(() => {
      this.loadUnreadCount();
      if (this.page==='messages' && this.activeContact) this.loadMessages();
    }, 5000);
  }
  ngOnDestroy() { clearInterval(this.poll); }
  @HostListener('document:keydown.escape') onEsc() { this.closeAll(); }

  go(p:string) {
    this.page = p;
    switch(p) {
      case 'dashboard':   this.loadDashboard();   break;
      case 'startups':    this.loadStartups();    break;
      case 'programme':   this.loadEvents();      break;
      case 'documents':   this.loadDocuments();   break;
      case 'evaluations': this.loadEvaluations(); break;
      case 'messages':    this.loadContacts();    break;
    }
  }
  toggleSb()   { this.sidebarOpen=!this.sidebarOpen; }
  closeDrops() { this.showUserMenu=false; }
  closeAll()   { this.showFormModal=this.showViewModal=this.showDeleteModal=this.showEventModal=this.showEvalModal=this.showPhaseModal=this.showPhaseDeleteModal=false; }
  logout()     { localStorage.clear(); this.router.navigate(['/login']); }

  // ── DASHBOARD ────────────────────────────────────────────────
  loadDashboard() {
    this.http.get<DashboardStats>(`${this.api}/incubateur/${this.incId}/startups/stats`,{headers:this.h}).subscribe({next:s=>this.stats=s,error:()=>{}});
    this.http.get<EvenementDTO[]>(`${this.api}/incubateur/${this.incId}/evenements/upcoming`,{headers:this.h}).subscribe({next:e=>{this.upcomingEvents=e;this.checkRdv(e);},error:()=>{}});
    this.http.get<any[]>(`${this.api}/incubateur/${this.incId}/activites`,{headers:this.h}).subscribe({next:a=>this.activites=a,error:()=>{}});
    this.loadUnreadCount();
  }
  loadUnreadCount() { this.http.get<{count:number}>(`${this.api}/messages/unread`,{headers:this.h}).subscribe({next:r=>this.unreadCount=r.count,error:()=>{}}); }
  checkRdv(evs:EvenementDTO[]) {
    const today=new Date();
    const soon=evs.find(e=>{const d=new Date(e.date);const diff=Math.ceil((d.getTime()-today.getTime())/86400000);return diff>=0&&diff<=7;});
    if(soon){this.upcomingRdv=soon;this.rdvDaysLeft=Math.ceil((new Date(soon.date).getTime()-today.getTime())/86400000);}else this.upcomingRdv=null;
  }

  // ── STARTUPS ─────────────────────────────────────────────────
  loadStartups() {
    this.isLoading=true;
    this.http.get<StartupDTO[]>(`${this.api}/incubateur/${this.incId}/startups`,{headers:this.h}).subscribe({next:s=>{this.startups=s;this.applyFilters();this.isLoading=false;},error:()=>{this.isLoading=false;this.toast('Erreur chargement','error');}});
  }
  applyFilters() {
    let r=[...this.startups];
    if(this.activeFilter!=='tous') r=r.filter(s=>s.statut===this.activeFilter);
    if(this.searchQuery.trim()){const q=this.searchQuery.toLowerCase();r=r.filter(s=>s.nom.toLowerCase().includes(q)||s.fondateur.toLowerCase().includes(q)||s.secteur.toLowerCase().includes(q));}
    if(this.sortField){r.sort((a,b)=>{const va=(a as any)[this.sortField],vb=(b as any)[this.sortField];const c=typeof va==='string'?va.localeCompare(vb):va-vb;return this.sortDir==='asc'?c:-c;});}
    this.filteredStartups=r;this.currentPage=1;
  }
  setFilter(f:string){this.activeFilter=f;this.applyFilters();}
  sortBy(f:string){this.sortDir=this.sortField===f&&this.sortDir==='asc'?'desc':'asc';this.sortField=f;this.applyFilters();}
  getFilterCount(k:string){return k==='tous'?this.startups.length:this.startups.filter(s=>s.statut===k).length;}
  clearSearch(){this.searchQuery='';this.applyFilters();}
  get totalPages(){return Math.max(1,Math.ceil(this.filteredStartups.length/this.itemsPerPage));}
  get paged(){const s=(this.currentPage-1)*this.itemsPerPage;return this.filteredStartups.slice(s,s+this.itemsPerPage);}
  get pageNums(){const p:number[]=[],s=Math.max(1,this.currentPage-1);for(let i=s;i<=Math.min(this.totalPages,s+2);i++)p.push(i);return p;}
  gotoPage(p:number){this.currentPage=Math.max(1,Math.min(p,this.totalPages));}
  prevPage(){this.gotoPage(this.currentPage-1);}nextPage(){this.gotoPage(this.currentPage+1);}
  trackById(_:number,s:StartupDTO){return s.id;}trackByPhId(_:number,p:Phase){return p.id??p.numero;}
  openAdd(){this.editMode=false;this.formData={nom:'',fondateur:'',secteur:'Agriculture',phase:'Idéation',aiScore:70,statut:'actif',progress:50,description:''};this.formErrors={};this.showFormModal=true;}
  openEdit(s:StartupDTO){this.editMode=true;this.selectedStartup=s;this.formData={nom:s.nom,fondateur:s.fondateur,secteur:s.secteur,phase:s.phase,aiScore:s.aiScore,statut:s.statut,progress:s.progress,description:s.description||''};this.formErrors={};this.showFormModal=true;}
  openView(s:StartupDTO){this.selectedStartup=s;this.showViewModal=true;}
  openDel(s:StartupDTO){this.startupToDelete=s;this.showDeleteModal=true;}
  save() {
    this.formErrors={};
    if(!this.formData.nom.trim())this.formErrors.nom=true;
    if(!this.formData.fondateur.trim())this.formErrors.fondateur=true;
    if(Object.keys(this.formErrors).length)return;
    this.isSaving=true;
    const url=this.editMode&&this.selectedStartup?`${this.api}/incubateur/${this.incId}/startups/${this.selectedStartup.id}`:`${this.api}/incubateur/${this.incId}/startups`;
    const req=this.editMode?this.http.put<StartupDTO>(url,this.formData,{headers:this.h}):this.http.post<StartupDTO>(url,this.formData,{headers:this.h});
    req.subscribe({next:()=>{this.isSaving=false;this.showFormModal=false;this.toast(this.editMode?'Startup mise à jour':'Startup ajoutée 🚀','success');this.loadStartups();this.loadDashboard();},error:(e)=>{this.isSaving=false;this.toast(e.error?.error||'Erreur','error');}});
  }
  del() {
    if(!this.startupToDelete)return;this.isDeleting=true;
    this.http.delete(`${this.api}/incubateur/${this.incId}/startups/${this.startupToDelete.id}`,{headers:this.h}).subscribe({next:()=>{this.isDeleting=false;this.showDeleteModal=false;this.toast('Startup supprimée','warning');this.startupToDelete=null;this.loadStartups();this.loadDashboard();},error:()=>{this.isDeleting=false;this.toast('Erreur suppression','error');}});
  }
  exportCSV(){const h='Nom,Fondateur,Secteur,Phase,Score IA,Statut,Progression\n';const r=this.filteredStartups.map(s=>`"${s.nom}","${s.fondateur}","${s.secteur}","${s.phase}",${s.aiScore},"${s.statusLabel}",${s.progress}%`).join('\n');const a=document.createElement('a');a.href=URL.createObjectURL(new Blob([h+r],{type:'text/csv'}));a.download='startups.csv';a.click();this.toast('Export CSV téléchargé','success');}
  sc(score:number){return score>=75?'hi':score>=50?'md':'lo';}

  // ── PROGRAMME ────────────────────────────────────────────────
  openAddPhase(){this.editPhaseMode=false;const n=this.phases.length+1;this.phaseForm={numero:n,mois:`MOIS ${n}`,titre:'',icone:'📌',description:'',couleur:'#7c3aed'};this.showPhaseModal=true;}
  openEditPhase(p:Phase){this.editPhaseMode=true;this.phaseForm={...p};this.showPhaseModal=true;}
  savePhase(){
    if(!this.phaseForm.titre.trim()){this.toast('Titre requis','error');return;}
    this.isSavingPhase=true;
    setTimeout(()=>{
      if(this.editPhaseMode){const i=this.phases.findIndex(p=>p.id===this.phaseForm.id||p.numero===this.phaseForm.numero);if(i>-1)this.phases[i]={...this.phaseForm};this.toast('Phase mise à jour ✅','success');}
      else{this.phases.push({...this.phaseForm,id:Date.now()});this.toast('Phase ajoutée ✅','success');}
      this.isSavingPhase=false;this.showPhaseModal=false;
    },300);
  }
  openDelPhase(p:Phase){this.phaseToDelete=p;this.showPhaseDeleteModal=true;}
  delPhase(){if(!this.phaseToDelete)return;this.phases=this.phases.filter(p=>p.id!==this.phaseToDelete!.id&&p.numero!==this.phaseToDelete!.numero);this.phases.forEach((p,i)=>{p.numero=i+1;p.mois=`MOIS ${i+1}`;});this.toast('Phase supprimée','warning');this.phaseToDelete=null;this.showPhaseDeleteModal=false;}
  movePhase(i:number,d:-1|1){const t=i+d;if(t<0||t>=this.phases.length)return;[this.phases[i],this.phases[t]]=[this.phases[t],this.phases[i]];this.phases.forEach((p,j)=>{p.numero=j+1;p.mois=`MOIS ${j+1}`;});}
  toggleProg(){this.programmeStatut=this.programmeStatut==='actif'?'inactif':'actif';this.toast(`Programme ${this.programmeStatut==='actif'?'activé':'désactivé'}`,'info');}

  // ── ÉVÉNEMENTS ───────────────────────────────────────────────
  loadEvents() {
    this.http.get<EvenementDTO[]>(`${this.api}/incubateur/${this.incId}/evenements`,{headers:this.h})
      .subscribe({next:e=>this.allEvents=e, error:()=>{}});
  }

  openEvModal() {
    // Date d'aujourd'hui en format YYYY-MM-DD pour input type=date
    const today = new Date();
    const yyyy  = today.getFullYear();
    const mm    = String(today.getMonth()+1).padStart(2,'0');
    const dd    = String(today.getDate()).padStart(2,'0');
    this.eventForm = {
      titre:'', type:'workshop',
      date:`${yyyy}-${mm}-${dd}`,
      heureDebut:'09:00', heureFin:'11:00',
      lieu:'', description:''
    };
    this.showEventModal = true;
  }

  saveEv() {
    // Validations
    if (!this.eventForm.titre.trim()) { this.toast('Le titre est requis','error'); return; }
    if (!this.eventForm.date)          { this.toast('La date est requise','error');  return; }

    this.isSavingEvent = true;

    // Le backend attend LocalDate (YYYY-MM-DD) et LocalTime (HH:mm)
    // Les inputs HTML renvoient déjà ces formats
    const payload = {
      titre:       this.eventForm.titre.trim(),
      type:        this.eventForm.type,
      date:        this.eventForm.date,       // "2026-05-12"
      heureDebut:  this.eventForm.heureDebut, // "09:00"
      heureFin:    this.eventForm.heureFin,   // "11:00"
      lieu:        this.eventForm.lieu?.trim() || null,
      description: this.eventForm.description?.trim() || null
    };

    this.http.post<EvenementDTO>(
      `${this.api}/incubateur/${this.incId}/evenements`,
      payload,
      { headers: this.h }
    ).subscribe({
      next: (ev) => {
        this.isSavingEvent  = false;
        this.showEventModal = false;
        this.toast(`"${ev.titre}" créé le ${ev.day} ${ev.month} ✅`, 'success');
        this.loadEvents();
        this.loadDashboard();
      },
      error: (err) => {
        this.isSavingEvent = false;
        const msg = err.error?.message || err.error?.error || 'Erreur création événement';
        this.toast(msg, 'error');
        console.error('saveEv error:', err);
      }
    });
  }

  delEv(id:number) {
    if (!confirm('Supprimer cet événement ?')) return;
    this.http.delete(`${this.api}/incubateur/${this.incId}/evenements/${id}`,{headers:this.h})
      .subscribe({next:()=>{this.toast('Événement supprimé','warning');this.loadEvents();this.loadDashboard();},error:()=>this.toast('Erreur','error')});
  }

  // ── DOCUMENTS ────────────────────────────────────────────────
  loadDocuments() {
    this.isLoading=true;
    let url=`${this.api}/incubateur/${this.incId}/documents`;
    if(this.docFilter!=='tous') url+=`?statut=${this.docFilter}`;
    this.http.get<DocumentDTO[]>(url,{headers:this.h}).subscribe({
      next:d=>{this.documents=d;this.filterDocuments();this.isLoading=false;},
      error:()=>{this.isLoading=false;this.toast('Erreur chargement documents','error');}
    });
  }
  filterDocuments(){const q=this.docSearch.toLowerCase().trim();this.filteredDocuments=q?this.documents.filter(d=>d.nom.toLowerCase().includes(q)||(d.startupNom&&d.startupNom.toLowerCase().includes(q))||d.type.toLowerCase().includes(q)):[...this.documents];}
  setDocF(f:string){this.docFilter=f;this.loadDocuments();}
  countDocByStatut(s:string){return this.documents.filter(d=>d.statut===s).length;}

  onFileSelected(event:any) {
    const file:File=event.target.files[0];
    event.target.value='';
    if(file) this.uploadFile(file);
  }
  onDrop(event:DragEvent) {
    event.preventDefault();
    this.isDragging=false;
    const file=event.dataTransfer?.files[0];
    if(file) this.uploadFile(file);
  }
  uploadFile(file:File) {
    if(file.size>10*1024*1024){this.toast('Fichier trop volumineux (max 10 MB)','error');return;}
    this.isUploading=true; this.uploadProgress=0; this.uploadFileName=file.name;
    const fd=new FormData();
    const token=localStorage.getItem('token')||'';
    fd.append('file',file);
    const xhr=new XMLHttpRequest();
    xhr.upload.addEventListener('progress',(e)=>{if(e.lengthComputable)this.uploadProgress=Math.round((e.loaded/e.total)*100);});
    xhr.addEventListener('load',()=>{
      this.isUploading=false;
      if(xhr.status===200){
        this.toast(`"${file.name}" uploadé ✅`,'success');
        this.loadDocuments();
      } else {
        let msg="Erreur lors de l'upload";
        try{const r=JSON.parse(xhr.responseText);msg=r.message||r.error||msg;}catch{}
        this.toast(msg,'error');
      }
    });
    xhr.addEventListener('error',()=>{this.isUploading=false;this.toast('Erreur réseau — serveur injoignable','error');});
    xhr.addEventListener('timeout',()=>{this.isUploading=false;this.toast('Timeout — fichier trop lourd','error');});
    xhr.open('POST',`${this.api}/incubateur/${this.incId}/documents/upload`);
    xhr.setRequestHeader('Authorization',`Bearer ${token}`);
    xhr.timeout=60000;
    xhr.send(fd);
  }
  updateDocStat(id:number,statut:string) {
    this.http.patch<DocumentDTO>(`${this.api}/incubateur/${this.incId}/documents/${id}/statut`,{statut},{headers:this.h})
      .subscribe({next:updated=>{const idx=this.documents.findIndex(d=>d.id===id);if(idx>-1){this.documents[idx]={...this.documents[idx],statut:updated.statut};this.filterDocuments();}this.toast('Statut mis à jour','success');},error:()=>this.toast('Erreur mise à jour statut','error')});
  }
  downloadDoc(d:DocumentDTO) {
    const token=localStorage.getItem('token')||'';
    const url=`${this.api}/incubateur/${this.incId}/documents/${d.id}/download`;
    this.toast(`Téléchargement de "${d.nom}"...`,'info');
    fetch(url,{headers:{Authorization:`Bearer ${token}`}})
      .then(r=>{if(!r.ok)throw new Error('Erreur serveur');return r.blob();})
      .then(blob=>{const a=document.createElement('a');a.href=URL.createObjectURL(blob);a.download=d.nom;document.body.appendChild(a);a.click();document.body.removeChild(a);URL.revokeObjectURL(a.href);})
      .catch(()=>this.toast('Erreur téléchargement','error'));
  }
  confirmDelDoc(d:DocumentDTO){this.docToDelete=d;this.showDocDeleteModal=true;}
  delDocConfirmed() {
    if(!this.docToDelete)return;this.isDeletingDoc=true;
    this.http.delete(`${this.api}/incubateur/${this.incId}/documents/${this.docToDelete.id}`,{headers:this.h})
      .subscribe({next:()=>{this.isDeletingDoc=false;this.showDocDeleteModal=false;this.toast(`"${this.docToDelete!.nom}" supprimé 🗑️`,'warning');this.docToDelete=null;this.loadDocuments();},error:()=>{this.isDeletingDoc=false;this.toast('Erreur suppression','error');}});
  }
  docIcon(type:string):string{const m:Record<string,string>={PDF:'📄',DOCX:'📝',DOC:'📝',XLSX:'📊',XLS:'📊',JPG:'🖼️',JPEG:'🖼️',PNG:'🖼️',GIF:'🖼️',ZIP:'🗜️',RAR:'🗜️',MP4:'🎬',MP3:'🎵',TXT:'📃'};return m[type?.toUpperCase()]||'📎';}
  getDocTypeClass(type:string):string{return(type||'').toLowerCase();}

  // ── ÉVALUATIONS ──────────────────────────────────────────────
  loadEvaluations(){this.http.get<EvaluationDTO[]>(`${this.api}/incubateur/${this.incId}/evaluations`,{headers:this.h}).subscribe({next:e=>this.evaluations=e,error:()=>{}});}
  openEvalM(){if(!this.startups.length)this.loadStartups();this.evalForm={startupId:this.startups[0]?.id||0,scoreIA:70,scoreMarket:70,scoreTeam:70,scoreTech:70,scoreFinance:70,commentaire:''};this.showEvalModal=true;}
  saveEval(){if(!this.evalForm.startupId){this.toast('Sélectionnez une startup','error');return;}this.isSavingEval=true;this.http.post<EvaluationDTO>(`${this.api}/incubateur/${this.incId}/evaluations`,this.evalForm,{headers:this.h}).subscribe({next:()=>{this.isSavingEval=false;this.showEvalModal=false;this.toast('Évaluation créée','success');this.loadEvaluations();},error:()=>{this.isSavingEval=false;this.toast('Erreur','error');}});}
  delEval(id:number){if(!confirm('Supprimer ?'))return;this.http.delete(`${this.api}/incubateur/${this.incId}/evaluations/${id}`,{headers:this.h}).subscribe({next:()=>{this.toast('Supprimée','warning');this.loadEvaluations();},error:()=>this.toast('Erreur','error')});}
  avg(e:EvaluationDTO){return Math.round((e.scoreIA+e.scoreMarket+e.scoreTeam+e.scoreTech+e.scoreFinance)/5);}

  // ── MESSAGES ─────────────────────────────────────────────────
  loadContacts(){this.http.get<string[]>(`${this.api}/messages/contacts`,{headers:this.h}).subscribe({next:list=>{this.contacts=list.map(email=>({email,role:this.guessRole(email),unread:0}));this.filterContacts();},error:()=>{}});}
  guessRole(e:string):'porteur'|'expert'|'incubateur'{return e.includes('expert')||e.includes('mentor')?'expert':'porteur';}
  filterContacts(){this.filteredContacts=this.contactFilter==='tous'?this.contacts:this.contacts.filter(c=>c.role===this.contactFilter);}
  setCF(f:string){this.contactFilter=f;this.filterContacts();}
  selectContact(c:Contact){this.activeContact=c.email;this.activeContactRole=c.role;this.loadMessages();}
  loadMessages(){if(!this.activeContact)return;this.http.get<MessageDTO[]>(`${this.api}/messages/conversation`,{headers:this.h,params:new HttpParams().set('with',this.activeContact)}).subscribe({next:m=>this.messages=m,error:()=>{}});}
  sendMsg(){if(!this.newMessage.trim()||!this.activeContact)return;const c=this.newMessage.trim();this.newMessage='';this.http.post<MessageDTO>(`${this.api}/messages/send`,{receiver:this.activeContact,content:c,type:'PRIVATE'},{headers:this.h}).subscribe({next:m=>{this.messages.push(m);this.loadUnreadCount();},error:()=>this.toast('Erreur envoi','error')});}
  isMine(m:MessageDTO){return m.sender===this.currentUser.email;}

  // ── TOASTS ───────────────────────────────────────────────────
  toast(msg:string,type:string='info'){const t={id:++this.tid,msg,type};this.toasts.push(t);setTimeout(()=>this.toasts=this.toasts.filter(x=>x.id!==t.id),3500);}
  rmToast(id:number){this.toasts=this.toasts.filter(t=>t.id!==id);}
}