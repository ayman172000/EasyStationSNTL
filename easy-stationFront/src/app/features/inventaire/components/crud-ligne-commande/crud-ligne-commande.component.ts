import {Component, Input, OnInit} from '@angular/core';
import {Product} from "../../../../core/models/inventaire.model";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {DetailsCommande, LigneCommandeRequest} from "../../../../core/models/inventoty.model";
import {ProduitServiceService} from "../../services/produit-service.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {CarburantService} from "../../../gestion-carburant/services/carburant.service";

@Component({
  selector: 'easy-station-crud-ligne-commande',
  templateUrl: './crud-ligne-commande.component.html',
  styleUrls: ['./crud-ligne-commande.component.scss']
})
export class CrudLigneCommandeComponent implements OnInit {

  @Input()
  detailsCommande!: DetailsCommande;
  @Input()
  commandeId!: number;
  @Input()
  viewMode!: ViewMode;
  @Input()
  typeCommande!:string

  data$: Observable<AppDataState<DetailsCommande>> | undefined;
  public readonly VIEW_MODE=ViewMode
  formGroup!: FormGroup;
  submitted = false;
  produit$!: Observable<AppDataState<Product[]>>
  readonly DataStateEnum = DataStateEnum;
  constructor(private produitService:ProduitServiceService, private fb: FormBuilder,
              private utilsService: UtilsService, protected dialogRef: NbWindowRef<CrudLigneCommandeComponent>,
              private carburantService:CarburantService,private commandeService:CarburantService) {
  }

  ngOnInit(): void {
    if(this.typeCommande==="HUILE_PIECES")
    {
      this.produit$=this.produitService.getListProduitsForService().pipe(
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
    else
    {
      this.produit$=this.carburantService.getAllCarburant().pipe(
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
    this.initFormGroup();
  }

  initFormGroup() {
    if(this.viewMode===ViewMode.ADD)
    {
      this.formGroup = this.fb.group({
        productId: [""],
        qte: ["", [Validators.required,Validators.min(0)]],
      })
    }else if(this.viewMode===ViewMode.UPDATE)
    {
      this.formGroup = this.fb.group({
        qteRecue: [this.detailsCommande.quantiteRecu,[Validators.required,Validators.min(0)]],
        qte: [this.detailsCommande.quantiteDemande, [Validators.required,Validators.min(0)]],
      })
    }
  }






  get c() {
    return this.formGroup.controls;
  }



  onSubmit() {
    this.submitted = true;
    // stop here if form is invalid
    if (!this.formGroup.valid) {
      this.onInvalid();
    } else if ( this.viewMode == ViewMode.UPDATE &&this.formGroup.valid) {
      this.onUpdate();
    } else if (this.viewMode == ViewMode.ADD && this.formGroup.valid) {
      this.onAdd();
    }
  }

  onInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAdd() {
    let request: LigneCommandeRequest = this.formGroup.value;
    request.commandeId=this.commandeId
    this.commandeService.addLigneCommande(request).subscribe({
      next: () => {
        this.utilsService.displaySucess('Ligne ajoutée avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });
  }

  onUpdate() {
    this.detailsCommande.quantiteDemande=this.formGroup.controls['qte'].value
    this.detailsCommande.quantiteRecu=this.formGroup.controls['qteRecue'].value
    this.commandeService.updateLigneCommande(this.detailsCommande).subscribe({
      next: () => {
        this.utilsService.displaySucess('Ligne modifiée avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });
  }



  dismiss() {
    this.dialogRef.close();
  }

}
