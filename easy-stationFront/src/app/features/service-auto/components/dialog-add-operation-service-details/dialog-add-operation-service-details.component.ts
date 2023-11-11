import {Component, Input, OnInit} from '@angular/core';
import {
  OperationServiceDetails,
  OperationServiceDetailsRequest,
  OperationServiceDetailsServiceRequest
} from "../../../../core/models/service-auto.model";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {ServiceAutoService} from "../../services/service-auto.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {ProduitServiceService} from "../../../inventaire/services/produit-service.service";
import {Depot, Product, Stock} from "../../../../core/models/inventaire.model";
import {StockDepotService} from "../../../inventaire/services/stock-depot.service";

@Component({
  selector: 'easy-station-dialog-add-operation-service-details',
  templateUrl: './dialog-add-operation-service-details.component.html',
  styleUrls: ['./dialog-add-operation-service-details.component.scss']
})
export class DialogAddOperationServiceDetailsComponent implements OnInit {

  @Input()
  operationId!: number;
  @Input()
  viewMode!: ViewMode;
  @Input()
  operationsDetails!:OperationServiceDetails
  produits$: Stock[] | undefined
  service$: Product[] | undefined
  depot$: Observable<AppDataState<Depot[]>> | undefined
  public readonly VIEW_MODE = ViewMode
  formGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;

  constructor(private service: ServiceAutoService,
              private produitService: ProduitServiceService,
              private stockDepotService: StockDepotService,
              private fb: FormBuilder, private utilsService: UtilsService,
              protected dialogRef: NbWindowRef<DialogAddOperationServiceDetailsComponent>) {
  }

  ngOnInit(): void {
    this.depot$ = this.stockDepotService.getAllDepot().pipe(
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
    this.formGroup = this.fb.group({
      produitService: ['', Validators.required],
      productId: [''],
      serviceId: [''],
      qte: ['', Validators.required],
      remise: ['', Validators.required],
      depotId: ['']
    })
    if(this.viewMode===ViewMode.UPDATE)
    {
      this.formGroup.patchValue(this.operationsDetails)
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
    } else if (this.viewMode == ViewMode.UPDATE && this.formGroup.valid) {
      this.onUpdate();
    } else if (this.viewMode == ViewMode.ADD && this.formGroup.valid) {
      this.onAdd();
    }
  }

  onInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAdd() {
    let request: OperationServiceDetailsRequest = this.formGroup.value;
    request.operationId = this.operationId
    if (this.formGroup.controls['produitService'].value === 'PRODUIT') {
      this.service.addProductToOpertionService(request).subscribe({
        next: () => {
          this.utilsService.displaySucess('Produit ajouté avec succes', 'Success');
          this.dismiss();
          location.reload()
        },
        error: () => {
          this.utilsService.displayError('Une erreur est survenu', 'Erreur');
        }
      });
    }
    else {
      let req: OperationServiceDetailsServiceRequest = this.formGroup.value;
      req.operationId=this.operationId
      req.productId=this.formGroup.controls['serviceId'].value
      this.service.addServiceToOperationService(req).subscribe({
        next: () => {
          this.utilsService.displaySucess('Produit ajouté avec succes', 'Success');
          this.dismiss();
          location.reload()
        },
        error: () => {
          this.utilsService.displayError('Une erreur est survenu', 'Erreur');
        }
      });
    }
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

  selectedDepot!: number;
  selectedTypeProduit!: string ;
  onDepotChange(value:number) {
    this.selectedDepot=value
    if(this.selectedDepot)
    {
      this.produitService.getAllProductByDepot(Number(this.selectedDepot)).pipe(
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
  }

  onDepotCahnge($event: Event) {
    this.produitService.getAllProductByDepot(Number($event)).subscribe(data=>{
      this.produits$=data
      this.service$=undefined
    },error => {
      this.utilsService.displayError("Error technique","Error")
    })
  }

  onSelectedType($event: any) {
    if($event==='SERVICE')
    {
      this.produitService.getAllService().subscribe(data=>{
        this.service$=data
        this.produits$=undefined
      },error => {
        this.utilsService.displayError("Error technique","Error")
      })
    }
  }
}
