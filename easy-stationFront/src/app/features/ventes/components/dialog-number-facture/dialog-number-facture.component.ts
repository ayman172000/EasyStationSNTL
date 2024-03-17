import { Component, OnInit } from '@angular/core';
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {NbWindowRef} from "@nebular/theme";
import {HttpClient} from "@angular/common/http";
import {environment} from "../../../../../environments/environment";
import {UtilsService} from "../../../../core/services/utils.service";

@Component({
  selector: 'easy-station-dialog-number-facture',
  templateUrl: './dialog-number-facture.component.html',
  styleUrls: ['./dialog-number-facture.component.scss']
})
export class DialogNumberFactureComponent implements OnInit {
  formGroup!: FormGroup;
  submitted = false;

  constructor(private _formBuilder:FormBuilder,protected dialogRef: NbWindowRef<DialogNumberFactureComponent>,
              private _http:HttpClient,private utilsServiec:UtilsService) { }

  ngOnInit(): void {
    this.formGroup=this._formBuilder.group({
      numero:['',[Validators.required,Validators.min(0)]]
    })
  }

  get c() {
    return this.formGroup.controls;
  }

  onSubmit()
  {
    console.log(this.formGroup.value)
    this.submitted = true;
    this._http.post(environment.api.url+"vignette/generate-file",Number(this.formGroup.controls['numero'].value)).subscribe({
      next:()=>{
        this.utilsServiec.displaySucess("Fichiers generes avec succres","Fichiers SNTL")
        this.utilsServiec.delayExecution(1000,()=>{
          location.reload()
        })
      },
      error:(err)=>{
        this.utilsServiec.displayError("Une erreur est survenu",'Easy station')
      }
    })
  }

  dismiss() {
    this.dialogRef.close();
  }

}

