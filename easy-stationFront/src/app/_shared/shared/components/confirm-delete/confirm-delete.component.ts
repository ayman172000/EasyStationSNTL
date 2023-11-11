import {Component, Input, OnInit} from '@angular/core';
import {NbWindowRef} from "@nebular/theme";
import {PompeService} from "../../../../features/gestion-carburant/services/pompe.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {CarburantService} from "../../../../features/gestion-carburant/services/carburant.service";
import {GestionClientsService} from "../../../../features/gestion-clients/services/gestion-clients.service";
import {GestionParcAutoService} from "../../../../features/gestion-clients/services/gestion-parc-auto.service";
import {GestionEmployeService} from "../../../../features/HR/service/gestion-employe.service";
import {CommandesService} from "../../../../features/inventaire/services/commandes.service";
import {GestionFournisseurService} from "../../../../features/inventaire/services/gestion-fournisseur.service";
import {ServiceAutoService} from "../../../../features/service-auto/services/service-auto.service";
import {FacturesDevisService} from "../../../../features/ventes/services/factures-devis.service";
import {HttpClient} from "@angular/common/http";
import {environment} from "../../../../../environments/environment";

@Component({
  selector: 'easy-station-confirm-delete',
  templateUrl: './confirm-delete.component.html',
  styleUrls: ['./confirm-delete.component.scss']
})
export class ConfirmDeleteComponent implements OnInit {

  @Input()
  from!:String
  @Input()
  data:any
  constructor(protected dialogRef: NbWindowRef<ConfirmDeleteComponent>,
              private pompeService:PompeService,
              private utilsService:UtilsService,
              private carburantService:CarburantService,
              private clientService:GestionClientsService,
              private parcautoService:GestionParcAutoService,
              private employeeService:GestionEmployeService,
              private commandeService:CommandesService,
              private fournisseurService:GestionFournisseurService,
              private serviceAutoService:ServiceAutoService,
              private http:HttpClient,
              private devisService:FacturesDevisService) { }

  ngOnInit(): void {
  }

  onDelete() {
    switch (this.from)
    {
      case 'CARBURANT':
        this.carburantService.delete(this.data.idProduit).subscribe({
          next:()=>{
            this.utilsService.displaySucess("Produit Supprimé avec Succes","Succes")
            location.reload()
          }
          ,error:(err)=>{
            this.utilsService.displayError("Erreur technique est servenue","Erreur")
            console.log(err)

          }
        })
        break;
      case 'POMPE':
        this.pompeService.deletePompe(this.data.pompeId).subscribe({
          next:()=>{
            this.utilsService.displaySucess("Pompe Supprimée avec Succes","Succes")
            location.reload()
          }
          ,error:()=>{
            this.utilsService.displayError("Erreur technique est servenue","Erreur")
          }
        })
        break;

      case 'CLIENT':
        this.clientService.deleteClient(this.data.clientId).subscribe({
          next:()=>{
            this.utilsService.displaySucess("Client Supprimé avec Succes","Succes")
            location.reload()
          }
          ,error:(err)=>{
            this.utilsService.displayError("Erreur technique est servenue","Erreur")
            console.log(err.errors)
          }
        })
        break;
      case 'VOITURE':
        this.parcautoService.deleteVoiture(this.data.voitureId).subscribe({
          next:()=>{
            this.utilsService.displaySucess("Voiture Supprimée avec Succes","Succes")
            location.reload()
          }
          ,error:(err)=>{
            this.utilsService.displayError("Erreur technique est servenue","Erreur")
            console.log(err.errors)
          }
        })
        break;
      case 'OPERATEUR':
        this.employeeService.deleteOperateur(this.data.id).subscribe({
          next:()=>{
            this.utilsService.displaySucess("Operateur Supprimé avec Succes","Succes")
            location.reload()
          }
          ,error:(err)=>{
            this.utilsService.displayError("Erreur technique est servenue","Erreur")
            console.log(err.errors)
          }
        })
        break;
      case 'POMPISTE':
        this.employeeService.deleteOperateur(this.data.id).subscribe({
          next:()=>{
            this.utilsService.displaySucess("Pompiste Supprimé avec Succes","Succes")
            location.reload()
          }
          ,error:(err)=>{
            this.utilsService.displayError("Erreur technique est servenue","Erreur")
            console.log(err.errors)
          }
        })
        break;
      case 'COMMANDE':
        this.commandeService.deleteCommande(this.data.commandeId).subscribe({
          next:()=>{
            this.utilsService.displaySucess("Commande Supprimé avec Succes","Succes")
            location.reload()
          }
          ,error:(err)=>{
            this.utilsService.displayError("Erreur technique est servenue","Erreur")
            console.log(err.errors)
          }
        })
        break;
      case 'FOURNISSEUR':
        this.fournisseurService.deleteFournisseur(this.data.fournisseurId).subscribe({
          next:()=>{
            this.utilsService.displaySucess("Fournisseur Supprimé avec Succes","Succes")
            location.reload()
          }
          ,error:(err)=>{
            this.utilsService.displayError("Erreur technique est servenue","Erreur")
            console.log(err.errors)
          }
        })
        break;
      case 'PRODUIT':
        this.carburantService.delete(this.data.idProduit).subscribe({
          next:()=>{
            this.utilsService.displaySucess("Produit/Service Supprimé avec Succes","Succes")
            location.reload()
          }
          ,error:(err)=>{
            this.utilsService.displayError("Erreur technique est servenue","Erreur")
            console.log(err.errors)
          }
        })
        break;
      case 'DETAILS_COMMANDE':
        this.commandeService.deleteLigneCommande(this.data.id).subscribe({
          next:()=>{
            this.utilsService.displaySucess("Ligne commande Supprimé avec Succes","Succes")
            location.reload()
          }
          ,error:(err)=>{
            this.utilsService.displayError("Erreur technique est servenue","Erreur")
            console.log(err.errors)
          }
        })
        break;
      case 'OPERATION_SERVICE':
        this.serviceAutoService.deleteOperation(this.data.operationServiceId).subscribe({
          next:()=>{
            this.utilsService.displaySucess("Ligne service Supprimé avec Succes","Succes")
            location.reload()
          }
          ,error:(err)=>{
            this.utilsService.displayError("Erreur technique est servenue","Erreur")
            console.log(err.errors)
          }
        })
        break;
      case 'operationService-Service':
        this.serviceAutoService.deleteLigneService(this.data).subscribe({
          next:()=>{
            this.utilsService.displaySucess("Ligne service Supprimé avec Succes","Succes")
            location.reload()
          }
          ,error:(err)=>{
            this.utilsService.displayError("Erreur technique est servenue","Erreur")
            console.log(err.errors)
          }
        })
        break;
      case 'DEVIS':
        this.devisService.deleteDevis(this.data.devisId).subscribe({
          next:()=>{
            this.utilsService.displaySucess("Devis Supprimé avec Succes","Succes")
            location.reload()
          }
          ,error:(err)=>{
            this.utilsService.displayError("Erreur technique est servenue","Erreur")
            console.log(err.errors)
          }
        })
        break;
      case 'vignette':
        this.http.delete(environment.api.url+'/vignette/'+this.data.id).subscribe({
          next:()=>{
            this.utilsService.displaySucess("Vignette Supprimé avec Succes","Succes")
            location.reload()
          }
          ,error:(err)=>{
            this.utilsService.displayError("Erreur technique est servenue","Erreur")
            console.log(err.errors)
          }
        })
        break;

      default:
        break
    }
  }

  dismiss() {
    this.dialogRef.close()
  }
}
