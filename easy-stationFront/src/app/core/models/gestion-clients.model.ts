import {EmployeeDTO} from "./hr.modele";

export interface Client {
  clientId: number
  ice: string
  identifiantFiscal: string
  telephone: string
  addresseMail: string
  addresse: string
  representantSte: string
  telrepresentant: string
  nomComplet: string
  raisonSocial: string
  rc: string
}

export interface ClientRequest {
  clientId: number
  ice: string
  identifiantFiscal: string
  telephone: string
  addresseMail: string
  addresse: string
  representantSte: string
  telrepresentant: string
  nomComplet: string
  raisonSocial: string
  rc: string
  plafon:number
}

export interface ClientPagination{
  content:[Client],
  totalPages:number,
  totalElements:number,
  size:number,
  number:number,
  first:boolean,
  last:boolean
}

export interface Voiture {
  voitureId: number
  matricule: string
  numeroChassis: string
  model: string
  marque: string
  contourKilometrage: number
  categorieVoiture: string
  carburant: string
  nombreCylindre: number
  puissanceFiscale: number
  client: Client
  hybride: boolean
}


export interface VoiturePagination{
  content:[Voiture],
  totalPages:number,
  totalElements:number,
  size:number,
  number:number,
  first:boolean,
  last:boolean
}

export interface SaveVoitureRequest {
  matricule: string
  numeroChassis: string
  model: string
  marque: string
  contourKilometrage: number
  categorieVoiture: string
  carburant: string
  nombreCylindre: number
  puissanceFiscale: number
  clientId: number
  hybride: boolean
}
export interface CustomerAccount {
  compteId: number
  credit: number
  debit: number
  plafon: number
  client: Client
}

export interface OperationCustomerAccount {
  operationId: number
  dateOperation: string
  typeOperation: string
  typePaiement: string
  montant: number
  fromWhat: string
  description: string
  compte: CustomerAccount
  employee: EmployeeDTO
  //ficheVenteJour:
  indexer: boolean
}

export interface DebitCreditRequest {
  compteId: number
  employeId: number
  montant: number
  description: string
  fromWhat: string
  typePaiement: string
  typeOperation: string
}
