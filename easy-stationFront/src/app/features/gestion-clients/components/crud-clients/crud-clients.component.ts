import {Component, Input, OnInit} from '@angular/core';
import {ViewMode} from "../../../../core/models/viewMode.model";
import {Observable} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {Client, ClientRequest} from "../../../../core/models/gestion-clients.model";
import {GestionClientsService} from "../../services/gestion-clients.service";

@Component({
  selector: 'easy-station-crud-clients',
  templateUrl: './crud-clients.component.html',
  styleUrls: ['./crud-clients.component.scss']
})
export class CrudClientsComponent implements OnInit {

  @Input()
  client!: Client;
  @Input()
  viewMode!: ViewMode;

  data$: Observable<AppDataState<Client>> | undefined;
  public readonly VIEW_MODE=ViewMode
  formGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  constructor(private clientService: GestionClientsService, private fb: FormBuilder,
              private utilsService: UtilsService, protected dialogRef: NbWindowRef<CrudClientsComponent>) {
  }

  ngOnInit(): void {
    this.initFormGroup();
  }

  initFormGroup() {

    this.formGroup = this.fb.group({
      nomComplet: ['', Validators.required],
      raisonSocial: ['', Validators.required],
      rc: ['', Validators.required],
      ice: ['', Validators.required],
      identifiantFiscal: ['', Validators.required],
      addresse: ['', Validators.required],
      telephone: ['', Validators.required],
      addresseMail: ['', [Validators.required, Validators.email]],
      representantSte: ['', Validators.required],
      telrepresentant: ['', Validators.required],
      plafon: ['', Validators.required],
      }
    )
    if(this.viewMode==ViewMode.UPDATE)
    {
      this.formGroup.patchValue(this.client)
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
    let client: ClientRequest = this.formGroup.value;

    this.clientService.saveClient(client).subscribe({
      next: () => {
        this.utilsService.displaySucess('Client ajouté avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });
  }

  onUpdate() {
    let client: Client = this.formGroup.value;
    client.clientId=this.client.clientId
    this.clientService.updateClient(client).subscribe({
      next: () => {
        this.utilsService.displaySucess('Client modifié avec succes', 'Success');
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
