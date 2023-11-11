import { Component, OnInit } from '@angular/core';
import {applicationConst} from "../../../../core/models/parametre";
import {ApplicationServiceService} from "../../services/application-service.service";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {Router} from "@angular/router";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {UtilsService} from "../../../../core/services/utils.service";

@Component({
  selector: 'easy-station-parametre',
  templateUrl: './parametre.component.html',
  styleUrls: ['./parametre.component.scss']
})
export class ParametreComponent implements OnInit {

  formParam!:FormGroup;
  data$!:Observable<AppDataState<applicationConst>>
  id!:number
  readonly DataStateEnum = DataStateEnum;
  constructor(private formBuilder:FormBuilder,
              private service:ApplicationServiceService,
              private utilsService:UtilsService) { }

  ngOnInit(): void {
    this.formParam=this.formBuilder.group({
      nom:['',Validators.required],
      rc:['',Validators.required],
      patente:['',Validators.required],
      cnss:['',Validators.required],
      ice:['',Validators.required],
      identifinatFiscal:['',Validators.required],
      compteBancaire:['',Validators.required],
      siege:['',Validators.required],
      fixe:['',Validators.required],
      telephone:['',Validators.required],
      tauxTvaCarburant:['',[Validators.required,Validators.max(0.99)]],
      tauxTvaService:['',[Validators.required,Validators.max(0.99)]],
      melange:['',Validators.required],
      plafonRepture:['',Validators.required],
      cheminStockageFile:['',Validators.required],
      numeroAgrementSntl:['',Validators.required],
      nomAgrementSntl:['',Validators.required],
    })
    this.data$=this.service.getAllData().pipe(
      map(response => {
        this.id=response.id
        this.formParam.patchValue(response)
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

  updateOrAddParam() {
      let req :applicationConst=this.formParam.value
      this.service.saveOrUpdateData(req,this.id).subscribe({
        next : data=>{
          this.utilsService.displaySucess("Parameters modifiés avec succes merci de se connecter à nouveau",'Succes');
          location.reload()
          //this.authService.logOut();
        },
        error : err => {
          this.utilsService.displayError('Erreur est servenue','Error')
        }
      });
    }


}
