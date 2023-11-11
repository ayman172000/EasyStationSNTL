import { Component, OnInit } from '@angular/core';
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {EmployeeDTO, PompisteDTO} from "../../../../core/models/hr.modele";
import {GestionEmployeService} from "../../../HR/service/gestion-employe.service";
import {PompeDTO, ReservoirDTO} from "../../../../core/models/gestion-carburant.model";
import {PompeService} from "../../../gestion-carburant/services/pompe.service";
import {
  BilanEnMatiereReqLocal, bilanEnMatReq, CaisseReq, DebitCreditEmployeReq, DebitCreditRequestFiche, FicheVenteReq,
  saveSortiePompeRequestLocal,
  venteHuileRequestLocal, venteHuileRequests
} from "../../../../core/models/ventes";
import {CustomerAccount, DebitCreditRequest} from "../../../../core/models/gestion-clients.model";
import {GestionClientsService} from "../../../gestion-clients/services/gestion-clients.service";
import {StockDepotService} from "../../../inventaire/services/stock-depot.service";
import {Depot, Stock} from "../../../../core/models/inventaire.model";
import {ReservoirService} from "../../../gestion-carburant/services/reservoir.service";
import {FicheVenteService} from "../../services/fiche-vente.service";
import {DataStateEnum} from "../../../../core/state/state";
import {UtilsService} from "../../../../core/services/utils.service";
import {Router} from "@angular/router";

@Component({
  selector: 'easy-station-fiche-vente',
  templateUrl: './fiche-vente.component.html',
  styleUrls: ['./fiche-vente.component.scss']
})
export class FicheVenteComponent implements OnInit {

  sortiePompeFrom!:FormGroup
  pompistes!:Observable<Array<PompisteDTO>>
  pompes!:Observable<Array<PompeDTO>>
  selectedPompe!:number;
  selectedPompeObject!: PompeDTO;
  ecart: number=0;
  sortiePompeRequest:saveSortiePompeRequestLocal[]=[]
  constructor(private _formBuilder:FormBuilder,private employeeService:GestionEmployeService,
              private pompeService:PompeService,private serviceClient:GestionClientsService,
              private stockServive:StockDepotService,private serviceReservoir:ReservoirService,
              private service:FicheVenteService,private utilsService:UtilsService,
              private router:Router) { }

  ngOnInit(): void {
    this.sortiePompeFrom=this._formBuilder.group({
      IndiceEle:['',[Validators.required,Validators.min(0)]],
      pompiste:['',Validators.required],
      pompe:['',Validators.required],
      pompisteName:[''],
      pompeName:['']
    })
    this.pompistes=this.employeeService.getAllPompiste();
    this.pompes=this.pompeService.getAllPompewithoutPagination()

    //two steep
    this.venteDirectFrom=this._formBuilder.group({
      typePaiment:[Validators.required],
      employe:['',Validators.required],
      Compte:['',Validators.required],
      operationType:['',Validators.required],
      depot:['',Validators.required],
      produit:['',Validators.required],
      qte:['',[Validators.required,Validators.min(1)]]
    })
    this.employe=this.employeeService.getAllOperateur();
    this.depot=this.stockServive.getAllDepot()
    this.account=this.serviceClient.getAllAccount();
    //two steep

    //three steep
    this.BilanForm=this._formBuilder.group({
      quantiteReel:['',[Validators.required,Validators.min(0)]],
      reservoir:['',Validators.required]
      //quantiteTheorique:['',[Validators.required,Validators.min(0)]]
    })
    this.reservoirs=this.serviceReservoir.getAllReservoirs();
    //three steep

    //foor steep
    this.operationFrom=this._formBuilder.group({
      amount : ['',[Validators.required,Validators.min(0)]],
      description :['', Validators.required],
      typePaiment:['',Validators.required],
      Compte:['',Validators.required],
      employe:['',Validators.required],
      operationType:['',Validators.required]
    })
    //foor steep

    //five steep
    this.formEmploye=this._formBuilder.group({
      Montant:['',[Validators.required,Validators.min(0)]],
      desc:['',Validators.required],
      employe:['',Validators.required]
    })

    this.CarurantServiceEspeceForm=this._formBuilder.group({
      employe:['',Validators.required],
      especeRendu:['',[Validators.required,Validators.min(0)]]
    })
    //five steep
  }

  onPompeChange(value:string) {
    let pompeId = Number(value.substring(0,2))
    //this.selectedPompe=pompeId
    this.pompeService.getPompe(pompeId).subscribe(data=>{
      this.selectedPompeObject=data;
    },error => {
      this.utilsService.displayError("Une erreur technique est survenue\n"+error.error.message, "Erreur")
    })
  }

  onKey(event: any) { // without type info
    this.ecart=event.target.value-this.selectedPompeObject.indiceElectronique

  }

  prepareSortiesPompes() {
    if(this.ecart>=0)
    {
      let indiceEle = this.sortiePompeFrom.controls['IndiceEle'].value;
      let pompisteId = this.sortiePompeFrom.controls['pompiste'].value;
      let pompeId = this.sortiePompeFrom.controls['pompe'].value;
      let pompeName = this.sortiePompeFrom.controls['pompeName'].value;
      let pompisteName = this.sortiePompeFrom.controls['pompisteName'].value;
      let request=new saveSortiePompeRequestLocal(pompeId,pompisteId,indiceEle,indiceEle,pompeName,pompisteName)
      this.sortiePompeRequest.map(data=>
      {
        if(data.pompeId==pompeId)
        {
          this.sortiePompeRequest.splice(this.sortiePompeRequest.indexOf(data),1)
        }
      })
      this.sortiePompeRequest.push(request);
      this.ecart=0;
    }
  }

  handleDeleteSPRow(data: saveSortiePompeRequestLocal) {
    this.sortiePompeRequest.splice(this.sortiePompeRequest.indexOf(data),1)
  }


  //two steep
  venteDirectFrom!:FormGroup;
  employe!:Observable<Array<EmployeeDTO>>
  account!: Observable<Array<CustomerAccount>>;
  selectedDepot!:string;
  produit!:Observable<Array<Stock>>;
  depot!:Observable<Array<Depot>>;
  venteHuileRequestLocal: venteHuileRequestLocal[]=[];
  onDepotChange(value:string) {
    let depotId=Number((value).substring(0,4));
    this.selectedDepot=value
    if(this.selectedDepot)
    {
      this.produit=this.stockServive.getAllProductByDepot(depotId)
    }
  }

  prepareVenteHuilePieceDirect() {
    let employeId=Number(this.venteDirectFrom.controls['employe'].value)
    let clientId=Number(this.venteDirectFrom.controls['Compte'].value)
    let depot=this.venteDirectFrom.controls['depot'].value;
    let produit=this.venteDirectFrom.controls['produit'].value;
    let qte=this.venteDirectFrom.controls['qte'].value;
    let typePaiment=this.venteDirectFrom.controls['typePaiment'].value
    let req=new venteHuileRequestLocal(employeId,clientId,depot,produit,qte,typePaiment)
    this.venteHuileRequestLocal.push(req)
  }

  handleDeleteVHRow(data:venteHuileRequestLocal) {
    this.venteHuileRequestLocal.splice(this.venteHuileRequestLocal.indexOf(data),1)
  }

  //two steep


  //three steep
  BilanForm!:FormGroup
  reservoirs!:Observable<Array<ReservoirDTO>>
  bilanEnMatReq:BilanEnMatiereReqLocal[]=[]
  prepareBilan() {
    let qntReel = this.BilanForm.controls['quantiteReel'].value;
    let reservoir = this.BilanForm.controls['reservoir'].value;
    let req=new BilanEnMatiereReqLocal(qntReel,0,reservoir)
    this.bilanEnMatReq.push(req)
  }
  handleDeleteBMRow(data: BilanEnMatiereReqLocal) {
    this.bilanEnMatReq.splice(this.bilanEnMatReq.indexOf(data),1)

  }
  //three steep

  //foor steep
  operationFrom!:FormGroup;
  tabOperation:DebitCreditRequest[]=[]

  addOperation() {
    let row=new DebitCreditRequestFiche(
      Number(this.operationFrom.controls['Compte'].value),
      Number(this.operationFrom.controls['employe'].value),
      Number(this.operationFrom.controls['amount'].value),
      this.operationFrom.controls['description'].value,
      "From_Carburant",
      this.operationFrom.controls['typePaiment'].value,
      this.operationFrom.controls['operationType'].value
    )
    this.tabOperation.push(row)
  }
  handleDeleteRow(data: DebitCreditRequest) {
    this.tabOperation.splice(this.tabOperation.indexOf(data),1)
  }
  //foor steep

  //five steep
  formEmploye!:FormGroup
  CarurantServiceEspeceForm!:FormGroup;
  avanceEmploye:DebitCreditEmployeReq[]=[]
  especeRendu:CaisseReq[]=[]
  prepareAvanceEmp() {
    let montant = this.formEmploye.controls['Montant'].value;
    let description = this.formEmploye.controls['desc'].value;
    let idEmp = this.formEmploye.controls['employe'].value;
    this.avanceEmploye.map(av=>{
      if(av.compteId==idEmp)
      {
        this.avanceEmploye.splice(this.avanceEmploye.indexOf(av),1)
      }
    })
    let request=new DebitCreditEmployeReq(montant,description,idEmp)
    this.avanceEmploye.push(request)
  }

  handleDeleteRowAVE(data: DebitCreditEmployeReq) {
    this.avanceEmploye.splice(this.avanceEmploye.indexOf(data),1)
  }

  ValiderEspecesRendu() {
    let employeId=Number(this.CarurantServiceEspeceForm.controls['employe'].value);
    let especeRendu=this.CarurantServiceEspeceForm.controls['especeRendu'].value;
    let req=new CaisseReq(employeId,especeRendu)
    this.especeRendu.push(req)
  }
  //five steep

  finalSortiePompeRequest:saveSortiePompeRequest[]=[]
  finalBilanEnMatReq:bilanEnMatReq[]=[]
  venteHuileRequest2: venteHuileRequest2[]=[];
  venteHuileRequest: venteHuileRequests[]=[];

  submited!:boolean
  ValiderFiche2(){
    this.submited=true
    this.finalSortiePompeRequest.splice(0,this.finalSortiePompeRequest.length)
    this.sortiePompeRequest.map(data=>{
      let pompeId = Number(data.pompeId.substring(0,2));
      let pompisteId = Number(data.pompisteId.substring(0,2));
      let req=new saveSortiePompeRequest(pompeId,pompisteId,data.indice,data.indiceMeca);
      this.finalSortiePompeRequest.push(req);
    })
    this.finalBilanEnMatReq.splice(0,this.finalBilanEnMatReq.length)
    this.bilanEnMatReq.map(data=>{
      let reservoiId = Number(data.reservoirId.substring(0,2));
      let req=new bilanEnMatReq(data.quantiteReel,data.quantiteTheorique,reservoiId)
      this.finalBilanEnMatReq.push(req)
    })

    //sortie pompe

    this.venteHuileRequestLocal.map(data=>{
      let employeId=data.employeId
      let clientId=data.compteId
      let productId=Number((data.productId).substring(0,4));
      let depotId=Number((data.depotId).substring(0,4));
      let qte=data.quantite
      let typePaiment=data.typePaiement
      let req=new venteHuileRequests(employeId,clientId,depotId,productId,qte,typePaiment)
      this.venteHuileRequest.push(req);
    })

    let req= new FicheVenteReq(
      this.finalBilanEnMatReq,
      this.avanceEmploye,
      this.tabOperation,
      this.finalSortiePompeRequest,
      this.venteHuileRequest,
      this.especeRendu)

    this.service.initialFiche(req).subscribe({
      next: (data) => {
        this.submited=false
        this.router.navigateByUrl('fiche-vente/details/'+data.ficheId)
      },
      error: (err) => {
        this.utilsService.displayError("Une erreur technique est survenue\n"+err.error.message, "Erreur")
        this.finalBilanEnMatReq.splice(0,this.finalBilanEnMatReq.length)
        this.finalSortiePompeRequest.splice(0,this.finalSortiePompeRequest.length)
        this.venteHuileRequestLocal.splice(0,this.venteHuileRequestLocal.length)
        this.submited=false
      }
    });
  }

}

export class saveSortiePompeRequest{
  pompeId:number
  pompisteId:number
  indice:number
  indiceMeca:number


  constructor(pompeId: number, pompisteId: number, indice: number, indiceMeca: number) {
    this.pompeId = pompeId;
    this.pompisteId = pompisteId;
    this.indice = indice;
    this.indiceMeca = indiceMeca;
  }
}

export class venteHuileRequest2 {
  employeId: number
  compteId: number
  depotId: string
  productId: string
  quantite: number
  typePaiement:string


  constructor(employeId: number, compteId: number, depotId: string, productId: string, quantite: number, typePaiement: string) {
    this.employeId = employeId;
    this.compteId = compteId;
    this.depotId = depotId;
    this.productId = productId;
    this.quantite = quantite;
    this.typePaiement = typePaiement;
  }
}

