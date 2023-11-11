import {Component, Input, OnInit} from '@angular/core';
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {ReservoirDTO} from "../../../../core/models/gestion-carburant.model";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {DepotageCarburantRequest, saveProductRequest} from "../../../../core/models/inventaire.model";
import {ProduitServiceService} from "../../services/produit-service.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {StockDepotService} from "../../services/stock-depot.service";
import {DepotageRequest} from "../../../../core/models/inventoty.model";

@Component({
  selector: 'easy-station-depoter-ligne-commande',
  templateUrl: './depoter-ligne-commande.component.html',
  styleUrls: ['./depoter-ligne-commande.component.scss']
})
export class DepoterLigneCommandeComponent implements OnInit {
  reservoir$!: Observable<AppDataState<any>>;
  @Input()
  typeCmd!: string
  @Input()
  ligneCommandeId!: number;
  @Input()
  productId!: number
  public readonly VIEW_MODE = ViewMode
  formGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  reservoirId: Array<number> = [];
  qte: Array<number> = [];
  reservoirQte: { [Key: number]: number } = {}
  id!: number;
  stylesWhenTrue={
    'width':'700px',
    'height': '500px',
    'overflow': 'auto;',
  };
  stylesWhenFalse={
    'width':'700px',
    'height': 'auto',
    'overflow': 'auto;',
  };


  constructor(private service: ProduitServiceService, private fb: FormBuilder,
              private utilsService: UtilsService, protected dialogRef: NbWindowRef<DepoterLigneCommandeComponent>,
              private stockService: StockDepotService) {
  }

  ngOnInit(): void {
    if (this.typeCmd === 'CARBURANT')
      this.reservoir$ = this.stockService.getAllReservoirByProduit(this.productId).pipe(
        map(response => {
          return ({dataState: DataStateEnum.LOADED, data: response})
        }),
        startWith({dataState: DataStateEnum.LOADING}),
        catchError(err => of({
          dataState: DataStateEnum.ERROR,
          errorMessage: err.message,
          this: this.utilsService.displayError('Une erreur technique est survenue', "Erreur")
        }))
      );
    else {
      this.reservoir$ = this.stockService.getAllDepot().pipe(
        map(response => {
          return ({dataState: DataStateEnum.LOADED, data: response})
        }),
        startWith({dataState: DataStateEnum.LOADING}),
        catchError(err => of({
          dataState: DataStateEnum.ERROR,
          errorMessage: err.message,
          this: this.utilsService.displayError('Une erreur technique est survenue', "Erreur")
        }))
      );
    }
    this.initFormGroup()
  }

  initFormGroup() {
    this.formGroup = this.fb.group({
      reservoirId: ["", Validators.required],
      qte: ["", Validators.required],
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

  preparer(data: any) {


    if (this.typeCmd == "CARBURANT") {
      if (this.reservoirQte.hasOwnProperty(data.id)) {
        this.reservoirQte[data.id] = Number(this.formGroup.controls['qte'].value)
      } else {
        this.reservoirQte[data.id] = Number(this.formGroup.controls['qte'].value)
      }
      console.log(this.reservoirQte)
      this.qte.push(Number(this.formGroup.controls['qte'].value))
      this.reservoirId.push(data.id)
    } else {
      this.id = data.depotId
    }
  }

  onAdd() {
    if (this.typeCmd == "CARBURANT") {
      let request = new DepotageCarburantRequest(this.reservoirQte, this.ligneCommandeId)
      this.service.depoterLigneCmdCarburant(request).subscribe({
        next: () => {
          this.utilsService.displaySucess('Quantite Depoter avec succes', 'Success');
          this.dismiss();
          location.reload()
        },
        error: () => {
          this.utilsService.displayError('Une erreur est survenu', 'Erreur');
        }
      })
    } else {
      let req: DepotageRequest = {
        depotId: Number(this.formGroup.controls['reservoirId'].value),
        ligneId: this.ligneCommandeId,
        qte: Number(this.formGroup.controls['qte'].value)
      }
      this.service.depoterLigneCmdHuilePiece(req).subscribe({
        next: () => {
          this.utilsService.displaySucess('Quantite Depoter avec succes', 'Success');
          this.dismiss();
          location.reload()
        },
        error: () => {
          this.utilsService.displayError('Une erreur est survenu', 'Erreur');
        }
      })
    }
  }


  dismiss() {
    this.dialogRef.close();
  }


}
