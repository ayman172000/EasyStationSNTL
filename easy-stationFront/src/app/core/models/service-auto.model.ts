import {Client, Voiture} from "./gestion-clients.model";
import {OperateurDTO} from "./hr.modele";
import {Product} from "./inventaire.model";

export interface OperationService {
  date: string
  totalApayer: number
  indexer: boolean
  factured: boolean
  voiture: Voiture
  etatOperation: string
  client: Client
  operateur: OperateurDTO
  operationServiceId: number
}

export interface OperationServiceRequest {
  operateurId:number;
  clientId:number;
  voitureId:number;
}

export interface OperationServiceDetails {
  product: Product
  operationService: OperationService
  quantite: number
  remise: number
  detailsOperationServiceId: number
}

export interface OperationServiceDetailsRequest {
  operationId:number;
  productId:number;
  qte:number;
  remise:number;
  depotId:number;
}

export interface ReglerOperationRequest{
  compteId:number
  typePaiement:string
}

export interface OperationServiceDetailsServiceRequest {
  operationId:number;
  productId:number;
  qte:number;
  remise:number;
}
