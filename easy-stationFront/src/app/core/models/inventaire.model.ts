export interface Product {
  idProduit: number
  nom: string
  cout: number
  prix: number
  ref: string
  service: boolean
}

export interface ProductPagination{
  content:[Product],
  totalPages:number,
  totalElements:number,
  size:number,
  number:number,
  first:boolean,
  last:boolean
}

export interface saveProductRequest{
  nom: string
  cout: number
  prix: number
  ref: string
  service: boolean
  fournisseurId: number;
}

export interface Depot {
  depotId: number
  address: string
}

export interface Stock {
  stockId: number
  product: Product
  depot: Depot
  quantite: number
}

export class DepotageCarburantRequest {


  //reservoirQte:{ [key: number]: number } = {};
  reservoirQte: ReservoirQuantiteDepotageRequest[]
  ligneId:     number;


  constructor(reservoirQte: ReservoirQuantiteDepotageRequest[], ligneId: number) {
    this.reservoirQte = reservoirQte;
    this.ligneId = ligneId;
  }
}


export interface OperationFournisseur{
  id:number
  date:Date
  type:string
  typePaiement:string
  montant:number
}

export interface ReservoirQuantiteDepotageRequest {
  reservoirId: number
  qte: number
}




