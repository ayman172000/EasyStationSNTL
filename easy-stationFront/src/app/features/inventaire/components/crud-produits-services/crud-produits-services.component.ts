import {Component, Input, OnInit} from '@angular/core';
import {PompeDTO} from "../../../../core/models/gestion-carburant.model";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {Product} from "../../../../core/models/inventaire.model";
import {ProduitServiceService} from "../../services/produit-service.service";
import {GestionFournisseurService} from "../../services/gestion-fournisseur.service";
import {FournisseurDTO} from "../../../../core/models/inventoty.model";

@Component({
  selector: 'easy-station-crud-produits-services',
  templateUrl: './crud-produits-services.component.html',
  styleUrls: ['./crud-produits-services.component.scss']
})
export class CrudProduitsServicesComponent implements OnInit {

  @Input()
  produit!: Product;
  @Input()
  viewMode!: ViewMode;

  data$: Observable<AppDataState<PompeDTO>> | undefined;
  public readonly VIEW_MODE=ViewMode
  formGroup!: FormGroup;
  submitted = false;
  reservoir$!: Observable<AppDataState<FournisseurDTO[]>>
  readonly DataStateEnum = DataStateEnum;
  typeProduct!: string;
  constructor(private service:ProduitServiceService, private fb: FormBuilder,
              private utilsService: UtilsService, protected dialogRef: NbWindowRef<CrudProduitsServicesComponent>,
              private fournisseurService:GestionFournisseurService) {
  }

  ngOnInit(): void {
    this.reservoir$=this.fournisseurService.getAllFournisseur().pipe(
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
    if(this.typeProduct!="service")
    {
      this.formGroup = this.fb.group({
        nom: ["", Validators.required],
        ref: ["", Validators.required],
        cout: ["", [Validators.required,Validators.min(1)]],
        prix: ["", [Validators.required,Validators.min(1)]],
        fournisseurId: ["",Validators.required],
      })
    }
    else {
      this.formGroup = this.fb.group({
        nom: ["", Validators.required],
        ref: ["", Validators.required],
        cout: ["", [Validators.required,Validators.min(1)]],
        prix: ["", [Validators.required,Validators.min(1)]],
      })
    }

    if (this.viewMode==ViewMode.UPDATE) {
      this.formGroup = this.fb.group({
        nom: ["", Validators.required],
        ref: ["", Validators.required],
        cout: ["", [Validators.required,Validators.min(1)]],
        prix: ["", [Validators.required,Validators.min(1)]],
      })
        this.formGroup.patchValue(this.produit);
    }
  }


  get c() {
    return this.formGroup.controls;
  }



  onSubmit() {
    this.submitted = true;
    if(!this.typeProduct && this.viewMode==ViewMode.ADD) {
      this.onInvalid()
    }
    // stop here if form is invalid
    if (!this.formGroup.valid ) {
      this.onInvalid();
    } else if ( this.viewMode == ViewMode.UPDATE && this.formGroup.valid) {
      console.log("update")
      this.onUpdate();
    } else if (this.viewMode == ViewMode.ADD && this.formGroup.valid) {
      this.onAdd();
    }
  }

  onInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAdd() {
    let request: any = this.formGroup.value;
    if(this.typeProduct==='service')
    {
      this.service.saveLavage(request).subscribe({
        next: () => {
          this.utilsService.displaySucess('Service ajoutée avec succes', 'Success');
          this.dismiss();
          location.reload()
        },
        error: () => {
          this.utilsService.displayError('Une erreur est survenu', 'Erreur');
        }
      })
    }else if(this.typeProduct==='HUILE')
    {
      this.service.saveHuile(request).subscribe({
        next: () => {
          this.utilsService.displaySucess('Produit ajoutée avec succes', 'Success');
          this.dismiss();
          location.reload()
        },
        error: () => {
          this.utilsService.displayError('Une erreur est survenu', 'Erreur');
        }
      })
    }else {
      this.service.savePiece(request).subscribe({
        next: () => {
          this.utilsService.displaySucess('Produit ajoutée avec succes', 'Success');
          this.dismiss();
          location.reload()
        },
        error: () => {
          this.utilsService.displayError('Une erreur est survenu', 'Erreur');
        }
      })
    }
    /*this.pompeService.savePompe(pompe).subscribe({
      next: () => {
        this.utilsService.displaySucess('Produit/service ajoutée avec succes', 'Success');
        this.dismiss();
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });*/
  }

  onUpdate() {
    this.service.updateProduct({idProduit:this.produit.idProduit,
      service:this.produit.service,
      nom:this.c['nom'].value,
      ref:this.c['ref'].value,
      prix:this.c['prix'].value,
      cout:this.c['cout'].value}).subscribe({
      next: () => {
        this.utilsService.displaySucess('Produit/service modifiée avec succes', 'Success');
        location.reload()
        this.dismiss();
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });
    /*this.pompeService.updatePompe({pompeId:this.pompe.pompeId,
      nom:this.pompeFormGroup.controls['nom'].value,
      reservoir:this.pompe.reservoir,
      melange:this.pompeFormGroup.controls['melange'].value,
      indiceMecanique:this.pompeFormGroup.controls['indiceMecanique'].value,
      indiceElectronique:this.pompeFormGroup.controls['indiceMecanique'].value}).subscribe({
      next: () => {
        this.utilsService.displaySucess('Pompe modifiée avec succes', 'Success');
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

  onSelectType($event: any) {
    this.typeProduct=$event
    this.initFormGroup()
  }
}
