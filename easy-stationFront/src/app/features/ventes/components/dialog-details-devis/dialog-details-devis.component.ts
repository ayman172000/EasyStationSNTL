import {Component, Input, OnInit} from '@angular/core';
import {
  DetailsDevis,
  DetailsDevisRequest,
  DetailsFactures,
  LigneFactureCarburantRequest
} from "../../../../core/models/ventes";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {CarburantDTO} from "../../../../core/models/gestion-carburant.model";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {CarburantService} from "../../../gestion-carburant/services/carburant.service";
import {FacturesDevisService} from "../../services/factures-devis.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {ProduitServiceService} from "../../../inventaire/services/produit-service.service";
import {Product} from "../../../../core/models/inventaire.model";
import {ActivatedRoute} from "@angular/router";

@Component({
  selector: 'easy-station-dialog-details-devis',
  templateUrl: './dialog-details-devis.component.html',
  styleUrls: ['./dialog-details-devis.component.scss']
})
export class DialogDetailsDevisComponent implements OnInit {
  @Input() detailsDevis!: DetailsDevis;
  @Input() devisId!: number;
  @Input()
  viewMode!: ViewMode;
  carburant$: Observable<AppDataState<Product[]>> | undefined
  public readonly VIEW_MODE=ViewMode
  formGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  constructor(private productService:ProduitServiceService,private service:FacturesDevisService,
              private fb:FormBuilder,private utilsService:UtilsService,
              protected dialogRef: NbWindowRef<DialogDetailsDevisComponent>,
              private route:ActivatedRoute) { }

  ngOnInit(): void {
    this.carburant$=this.productService.getAllProductService().pipe(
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
    this.initFormGroup();
  }

  initFormGroup() {
    if(this.viewMode==ViewMode.UPDATE)
    {
      this.formGroup = this.fb.group({
        productId: ["", Validators.required],
        qte:["", [Validators.required,Validators.min(0)]],
        remise: ["", [Validators.required,Validators.min(0)]],
      })
      this.formGroup.patchValue(this.detailsDevis)
    }
    else if(this.viewMode==ViewMode.ADD){
      this.formGroup = this.fb.group({
        productId: ["", Validators.required],
        qte:["", [Validators.required,Validators.min(0)]],
        remise: ["", [Validators.required,Validators.min(0)]],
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
      this.onFormsInvalid();
    } else if ( this.viewMode == ViewMode.UPDATE &&this.formGroup.valid) {
      this.onUpdate();
    } else if (this.viewMode == ViewMode.ADD && this.formGroup.valid) {
      this.onAdd();
    }
  }

  onFormsInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAdd() {
    let request: DetailsDevisRequest = this.formGroup.value;
    this.service.addLigneDevis(request,this.devisId).subscribe({
      next: () => {
        this.utilsService.displaySucess('Produit ajouté avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenue', 'Erreur');
      }
    });
  }

  onUpdate() {
    /*this.service.updateCarburant(this.carburantFormGroup.value).subscribe({
      next: () => {
        this.utilsService.displaySucess('Produit modifié avec succes', 'Success');
        this.dismiss();
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });*/
  }



  dismiss() {
    this.dialogRef.close();
  }

}
