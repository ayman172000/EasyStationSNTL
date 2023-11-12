import {Product} from "./inventaire.model";

export interface FournisseurDTO {
  fournisseurId: number
  nomComplet: string
  ice: string
  identifiantFiscal: string
  cnss: string
  patente: string
  tel: string
  mail: string
  rc: string
}
export interface FournisseurPagination{
  content:[FournisseurDTO],
  totalPages:number,
  totalElements:number,
  size:number,
  number:number,
  first:boolean,
  last:boolean
}

export interface SearchFournisseur{
  nomComplet:string
  ice:string
  tel:string
  mail:string
}

export interface Commande {
  commandeId: number
  dateCommande: string
  refCommande: string
  typeCommande: string
  fournisseur: FournisseurDTO
  etatCommande: string
  factureN: string
  livraissonN: string
  matCam: string
  matChauf: string
  transport: string
  description: string
}

export interface InitCommandeRequest{
  fournisseurId: number
  typeCommande: string
}

export interface DetailsCommande {
  id: number
  commande: Commande
  product: Product
  quantiteDemande: number
  quantiteRecu: number
  quantiteDepoter: number
  quantiteVenduDirectement: number
  loocked: boolean
}
export interface LigneCommandeRequest {
  commandeId:number;
  productId:number;
  qte:number;
}

export interface DepotageRequest{
  ligneId:number
  depotId:number
  qte:number
}

export interface StockResponse{
  desognation:string
  depot:string
  qte:number
}



