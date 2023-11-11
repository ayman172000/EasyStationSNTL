import { Component, OnInit } from '@angular/core';
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {Product} from "../../../../core/models/inventaire.model";
import {CarburantService} from "../../../gestion-carburant/services/carburant.service";
import {HttpClient} from "@angular/common/http";
import {environment} from "../../../../../environments/environment";
import {UtilsService} from "../../../../core/services/utils.service";
import {ActivatedRoute, Router} from "@angular/router";
import {Vignette} from "../list-vignettes/list-vignettes.component";
import {NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {CrudPompeComponent} from "../../../gestion-carburant/components/crud-pompe/crud-pompe.component";
import {DialogNumberFactureComponent} from "../../components/dialog-number-facture/dialog-number-facture.component";

@Component({
  selector: 'easy-station-vignete',
  templateUrl: './vignete.component.html',
  styleUrls: ['./vignete.component.scss']
})
export class VigneteComponent implements OnInit {
  formGroup!: FormGroup;
  produits!: Product[];
  vignetteId!:number

  constructor(private _formBuilder:FormBuilder,private carburantService:CarburantService,
              private _http:HttpClient,private _utilsService:UtilsService,
              private _router:Router,private route:ActivatedRoute,private  windowService:NbWindowService) { }

  ngOnInit(): void {
    this.vignetteId=this.route.snapshot.params['id']
    this.initFormGroup()
    this.getProduct()
    if(this.vignetteId)
    {
      this.getVignette(this.vignetteId);
    }
  }

  initFormGroup(){
    this.formGroup=this._formBuilder.group({
      NULERO_BON:['',Validators.required],
      DATE_BON:[new Date(),Validators.required],
      MATRICULE:['',Validators.required],
      KILOMETRAGE:[0,Validators.required],
      PRODUIT:[0,Validators.required],
      QUANTITE:[1,Validators.required],
      PRIX_U:[1,Validators.required],
      avecTimber:[true,Validators.required],
    })
  }

  getProduct()
  {
    this.carburantService.getAllCarburant().subscribe({
      next:(data=>{
        this.produits=data
      })
    })
  }

  save() {
    if(this.vignetteId)
    {
      this._http.put(environment.api.url+"vignette/"+this.vignetteId,this.formGroup.value).subscribe({
        next:(data)=>{
          this._utilsService.displaySucess("Vignette modifiée avec succes","Vignette")
        },
        error:(err)=>{
          this._utilsService.displayError("Erreur est servenue","Vignette")
        }
      })
    }
    else
    {
      this._http.post(environment.api.url+"vignette",this.formGroup.value).subscribe({
        next:(data)=>{
          this._utilsService.displaySucess("Vignette enregistrée avec succes","Vignette")
        },
        error:(err)=>{
          this._utilsService.displayError("Erreur est servenue","Vignette")
        }
      })
    }
  }

  goToListVignettes() {
    this._router.navigateByUrl('vignette_list')
  }

  private getVignette(vignetteId: number) {
    this._http.get<Vignette>(environment.api.url+"/vignette/"+vignetteId).subscribe({
      next:(data)=>{
          this.formGroup.controls['NULERO_BON'].setValue(data.nulero_BON)
          this.formGroup.controls['DATE_BON'].setValue(data.date_BON)
          this.formGroup.controls['MATRICULE'].setValue(data.matricule)
          this.formGroup.controls['KILOMETRAGE'].setValue(data.kilometrage)
          this.formGroup.controls['PRODUIT'].setValue(data.produit)
          this.formGroup.controls['QUANTITE'].setValue(data.quantite)
          this.formGroup.controls['avecTimber'].setValue(data.avecTimber)
          this.formGroup.controls['PRIX_U'].setValue(data.prix_UNITAIRE)
        this.formGroup.patchValue(data)
      },error:(err)=>{

      }
    })
  }

  generer() {
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(DialogNumberFactureComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      title:'Generer des fichiers SNTL'
    },);
  }
}

export interface VignetteReq{
   NULERO_BON:string;//
   DATE_BON:string;
   MATRICULE:string;
   KILOMETRAGE:string;
   PRODUIT:number;
   QUANTITE:number;
   PRIX_U:number;
   avecTimber:boolean;
}
