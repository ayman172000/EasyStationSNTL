import {PompeDTO, ReservoirDTO} from "./gestion-carburant.model";
import {EmployeeDTO, PompisteDTO} from "./hr.modele";
import {Client, DebitCreditRequest, OperationCustomerAccount} from "./gestion-clients.model";
import {Commande} from "./inventoty.model";
import {OperationService} from "./service-auto.model";
import {Product} from "./inventaire.model";
import {saveSortiePompeRequest} from "../../features/ventes/views/fiche-vente/fiche-vente.component";

export interface SortiePompe {
  ids: number
  date: string
  lastIndex: number
  curentIndex: number
  totalVendueEnLitre: number
  totalVendueEnDh: number
  pompe: PompeDTO
  pompistes: PompisteDTO
  indexer: boolean
}

export interface VenteDirect {
  id: number
  date: string
  montant: number
  indexer: boolean
  client: Client
  commande: Commande
  //ficheVenteJour: FicheVenteJour
}
export interface Facture {
  factureId: number
  date: string
  total: number
  totalEnLettre: string
  typeFacture: string
  tauxTVA: number
  client: Client
  operationService: OperationService
}

export interface Devis {
  devisId: number
  date: string
  totalApayer: number
  totalApayerEnLettre: string
  client: Client
}

export interface DetailsDevis {
  detailsDevisId: number
  product: Product
  devis: Devis
  quantite: number
  remise: number
}

export interface DetailsFactures {
  detailsFactureId: number
  product: Product
  facture: Facture
  quantite: number
  remise: number
}

export class saveSortiePompeRequestLocal {
  pompeId: string
  pompisteId: string
  indice: number
  indiceMeca: number
  pompeName: string
  pompisteName: string

  constructor(pompeId: string, pompisteId: string, indice: number, indiceMeca: number, pompeName: string, pompisteName: string) {
    this.pompeId = pompeId;
    this.pompisteId = pompisteId;
    this.indice = indice;
    this.indiceMeca = indiceMeca;
    this.pompeName = pompeName;
    this.pompisteName = pompisteName;
  }
}

export class venteHuileRequestLocal {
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

export class BilanEnMatiereReqLocal {
  quantiteReel: number;
  quantiteTheorique: number;
  reservoirId: string;

  constructor(quantiteReel: number, quantiteTheorique: number, reservoirId: string) {
    this.quantiteReel = quantiteReel;
    this.quantiteTheorique = quantiteTheorique;
    this.reservoirId = reservoirId;
  }
}

export class bilanEnMatReq
{
  quantiteReel:number
  quantiteTheorique:number
  reservoirId:number

  constructor(quantiteReel: number, quantiteTheorique: number, reservoirId: number) {
    this.quantiteReel = quantiteReel;
    this.quantiteTheorique = quantiteTheorique;
    this.reservoirId = reservoirId;
  }
}

export class DebitCreditRequestFiche {
  compteId: number
  employeId: number
  montant: number
  description: string
  fromWhat: string
  typePaiement: string
  typeOperation: string


  constructor(compteId: number, employeId: number, montant: number, description: string, fromWhat: string, typePaiement: string, typeOperation: string) {
    this.compteId = compteId;
    this.employeId = employeId;
    this.montant = montant;
    this.description = description;
    this.fromWhat = fromWhat;
    this.typePaiement = typePaiement;
    this.typeOperation = typeOperation;
  }
}

export class DebitCreditEmployeReq {
  montant: number
  description: number
  compteId: number

  constructor(montant: number, description: number, compteId: number) {
    this.montant = montant;
    this.description = description;
    this.compteId = compteId;
  }
}

export class venteHuileRequests
{
  employeId: number
  compteId: number
  depotId:number
  productId:number
  quantite:number
  typePaiement:string


  constructor(employeId: number, compteId: number, depotId: number, productId: number, quantite: number, typePaiement: string) {
    this.employeId = employeId;
    this.compteId = compteId;
    this.depotId = depotId;
    this.productId = productId;
    this.quantite = quantite;
    this.typePaiement = typePaiement;
  }
}

export class FicheVenteReq{
  bilanEnMatiereRequestList:bilanEnMatReq[]
  debitCreditEmployeReqs:DebitCreditEmployeReq[]
  creditDebitRequests:DebitCreditRequest[]
  sortiePompeRequests:saveSortiePompeRequest[]
  venteHuileRequests: venteHuileRequests[]
  caisseReqs:CaisseReq[]


  constructor(bilanEnMatiereRequestList: bilanEnMatReq[],
              debitCreditEmployeReqs: DebitCreditEmployeReq[],
              creditDebitRequests: DebitCreditRequest[],
              sortiePompeRequests: saveSortiePompeRequest[],
              venteHuileRequests: venteHuileRequests[],
              caisseReqs: CaisseReq[]) {
    this.bilanEnMatiereRequestList = bilanEnMatiereRequestList;
    this.debitCreditEmployeReqs = debitCreditEmployeReqs;
    this.creditDebitRequests = creditDebitRequests;
    this.sortiePompeRequests = sortiePompeRequests;
    this.venteHuileRequests = venteHuileRequests;
    this.caisseReqs = caisseReqs;
  }
}

export class CaisseReq {
  pompisteId:number;
  montantRendu:number;


  constructor(pompisteId: number, montantRendu: number) {
    this.pompisteId = pompisteId;
    this.montantRendu = montantRendu;
  }
}

export class LigneFactureCarburantRequest
{
  factureId:number;
  carburantId:number;
  qte:number;
  remise:number


  constructor(factureId: number, carburantId: number, qte: number, remise: number) {
    this.factureId = factureId;
    this.carburantId = carburantId;
    this.qte = qte;
    this.remise = remise;
  }
}

export class DetailsDevisRequest {
  productId:number;
  qte:number;
  remise:number


  constructor(productId: number, qte: number, remise: number) {
    this.productId = productId;
    this.qte = qte;
    this.remise = remise;
  }
}

export interface FicheVenteJourDTO {
  ficheId: string
  date: Date
  sortiePompes: SortiePompe[]
  totalCarburantVendu: number
  totalCarburantVenduEspeces: number
  totalCarburantVenduCarte_Guichet: number
  totalCarburantVenduCarte_Fidelite: number
  totalCarburantVenduCheque: number
  totalCarburantVenduVingnette: number
  totalCarburantVenduClientEnCompte: number
  operationServices: OperationService[]
  totalOperationService: number
  totalOperationServiceVenduEspeces: number
  totalOperationServiceVenduCarte_Guichet: number
  totalOperationServiceVenduCarte_Fidelite: number
  totalOperationServiceVenduCheque: number
  totalOperationServiceVenduVingnette: number
  totalOperationServiceVenduClientEnCompte: number
  operationComptes: OperationCustomerAccount[]
  totalClientCompteDebit: number
  totalClientCompteCredit: number
  renduCarburantEspece: number
  renduOperationServiceEspece: number
  venteCarburantDirects: VenteCarburantDirect[]
  restCarburantEspece: number
  restOperationServiceEspece: number
  bilanEnMatieres: BilanEnMatiere[]
  operationCompteEmployes: any[]
  venteHuilePompistes: VenteHuilePompiste[]
  totalHuileVenduEspeces: number
  totalHuileVenduCarte_Guichet: number
  totalHuileVenduCarte_Fidelite: number
  totalHuileVenduCheque: number
  totalHuileVenduVingnette: number
  totalHuileVenduClientEnCompte: number
  totalHuile: number
  totalCarburantEtHuile: number
  caisses: Caisse[]
}
export interface VenteCarburantDirect {

  id:number
  date:Date;
  montant:number;
  indexer:boolean;
  client:Client;
  commande:Commande;
}

export interface BilanEnMatiere {
  id: number;
  date: string;
  quantiteReel: number;
  quantitetheorique: number;
  ecart:number
  reservoir: ReservoirDTO;
  indexer: boolean;
}


export interface VenteHuilePompiste {
  id:number;
  date:number;
  productDTO:Product ;
  quantite:number;
  employeeDTO:EmployeeDTO
  indexer:boolean;
}

export interface Caisse {
  caisseId: number
  date: string
  rendu: number
  reste: number
  employee: EmployeeDTO
  ficheVenteJour: any
  arendre: number
  arendu: number
}








































export interface FicheVenteResponse {
  date:string
  sortiePompes: SortiePompeForFicheVenteResponse[]
  venteCarburantDirects: VenteCarburantDirectForFicheVenteResponse[]
  venteHuilePompistes: VenteHuilePompisteForFicheVenteResponse[]
  operationServices: OperationServiceForFicheVenteResponse[]
  operationComptes: OperationCompteForFicheVenteResponse[]
  operationCompteEmployes: OperationCompteEmployeForFicheVenteResponse[]
  bilanEnMatieres: BilanEnMatiereForFicheVenteResponse[]
  caisses: CaissForFicheVenteResponse[]
  venteCarburantDetails: VenteCarburantDetails
  venteHuileDetails: VenteHuileDetails
  venteOperationServiceDetails: VenteOperationServiceDetails
}

export interface SortiePompeForFicheVenteResponse {
  pompisteName: string
  pompeName: string
  lastIndex: number
  currentIndex: number
  totalVenduL: number
  totalVenduDh: number
}

export interface VenteCarburantDirectForFicheVenteResponse {
  date: string
  commande: string
  customerName: string
  montant: number
}

export interface VenteHuilePompisteForFicheVenteResponse {
  pompisteName: string
  productName: string
  qte: number
  montant: number
}

export interface OperationServiceForFicheVenteResponse {
  customerName: string
  operateurName: string
  montant: number
}

export interface OperationCompteForFicheVenteResponse {
  customerName: string
  typeOperation: string
  montant: number
  description: string
}

export interface OperationCompteEmployeForFicheVenteResponse {
  numeroOperation: number
  typeOperation: number
  montant: number
  description: string
}

export interface BilanEnMatiereForFicheVenteResponse {
  reservoirName: string
  qteReel: number
  qtethr: number
  ecart: number
}

export interface CaissForFicheVenteResponse {
  date: string
  pompisteName: string
  rendu: number
  rest: number
  arendu: number
}

export interface VenteCarburantDetails {
  totalCarburantVendu: number
  totalCarburantVenduEspeces: number
  totalCarburantVenduCarte_Guichet: number
  totalCarburantVenduCarte_Fidelite: number
  totalCarburantVenduCheque: number
  totalCarburantVenduVingnette: number
  totalCarburantVenduClientEnCompte: number
}

export interface VenteHuileDetails {
  totalHuileVenduEspeces: number
  totalHuileVenduCarte_Guichet: number
  totalHuileVenduCarte_Fidelite: number
  totalHuileVenduCheque: number
  totalHuileVenduVingnette: number
  totalHuileVenduClientEnCompte: number
}

export interface VenteOperationServiceDetails {
  totalOperationService: number
  totalOperationServiceVenduEspeces: number
  totalOperationServiceVenduCarte_Guichet: number
  totalOperationServiceVenduCarte_Fidelite: number
  totalOperationServiceVenduCheque: number
  totalOperationServiceVenduVingnette: number
  totalOperationServiceVenduClientEnCompte: number
}

export interface VenteDirectRequest{
  ligneCommandeId:number
  compteId:number
  employeId:number
  qte:number
  typePaiement:string
}


export interface FicheResponse{
  id:string
  date:Date
}

export interface SearchVenteDirect{
  date: string,
  montant: number,
  client: string,
  commande:number,
}
