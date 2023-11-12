import {Component, Input, OnInit} from '@angular/core';
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {ProduitServiceService} from "../../services/produit-service.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {CustomerAccount} from "../../../../core/models/gestion-clients.model";
import {saveProductRequest} from "../../../../core/models/inventaire.model";
import {GestionClientsService} from "../../../gestion-clients/services/gestion-clients.service";
import {CommandesService} from "../../services/commandes.service";
import {VenteDirectRequest} from "../../../../core/models/ventes";
import {DetailsCommande} from "../../../../core/models/inventoty.model";
import {EmployeeDTO} from "../../../../core/models/hr.modele";
import {GestionEmployeService} from "../../../HR/service/gestion-employe.service";

@Component({
  selector: 'easy-station-dialog-vente-direct-commande',
  templateUrl: './dialog-vente-direct-commande.component.html',
  styleUrls: ['./dialog-vente-direct-commande.component.scss']
})
export class DialogVenteDirectCommandeComponent implements OnInit {
  account$!: Observable<AppDataState<CustomerAccount[]>>;
  public readonly VIEW_MODE=ViewMode
  formGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  @Input()
  ligneCommande!: DetailsCommande;
  employee!: EmployeeDTO[];

  constructor(private service:CommandesService, private fb: FormBuilder,
              private utilsService: UtilsService, protected dialogRef: NbWindowRef<DialogVenteDirectCommandeComponent>,
              private clientService:GestionClientsService,private hrService:GestionEmployeService) {
  }

  ngOnInit(): void {
    this.hrService.getAllPompiste().subscribe({
      next:(data)=>{
        this.employee=data
      },
      error:(err)=>{

      }
    })
    this.initFormGroup()
    this.account$=this.clientService.getAllAccount().pipe(
      map(function (response) {
        return ({dataState: DataStateEnum.LOADED, data: response})
      }),
      startWith({dataState: DataStateEnum.LOADING}),
      catchError(err => of({
        dataState: DataStateEnum.ERROR,
        errorMessage: err.error.message,
        this: this.utilsService.displayError('Une erreur technique est survenue', "Erreur")
      }))
    );
  }

  initFormGroup() {
    this.formGroup = this.fb.group({
      compteId: ["",Validators.required],
      employeId:["",Validators.required],
      qte: ["", Validators.required],
      typePaiement: ["", Validators.required],
    })
  }






  get c() {
    return this.formGroup.controls;
  }



  onSubmit() {
    this.submitted = true;

    // stop here if form is invalid
    if (!this.formGroup.valid) {
      this.onInvalid();
      return;
    }
    this.onAdd();
  }

  onInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAdd() {
    let request: VenteDirectRequest = this.formGroup.value;
    request.ligneCommandeId=this.ligneCommande.id
    request.employeId=1
    request.typePaiement
    this.service.venteDirect(request).subscribe({
      next: () => {
        this.utilsService.displaySucess('Quantite vendue avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    })
  }




  dismiss() {
    this.dialogRef.close();
  }

}
