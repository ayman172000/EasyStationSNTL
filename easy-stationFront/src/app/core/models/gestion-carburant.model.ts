export interface ReservoirDTO {
  reservoirId: number
  nom: string
  capacite: number
  quantiteTheorique: number
  quantiteRell: number
  carburant: CarburantDTO
}

export interface SaveReservoirRequest {
  nom: string;
  capacite: number;
  carburantId: number;
}

export interface CarburantDTO {
  idProduit: any
  nom: any
  cout: number
  prix: number
  ref: any
  service: boolean
  typeCarburant: string
  remiseSntl: number
  codeSntl:string
}

export interface SearchCarburantDTO {
  nom: string
  cout: number
  prix: number
  ref: string
}

export interface SaveCarburantRequest {
  nom: string
  cout: number
  prix: number
  ref: string
  typeCarburant: string
  fournisseurId: number
  remiseSntl: number
  codeSntl: string
}

export interface PompeDTO {
  pompeId: number
  nom: string
  indiceMecanique: number
  indiceElectronique: number
  melange: boolean
  reservoir: ReservoirDTO
}

export interface PompePagination {
  content: [PompeDTO],
  totalPages: number,
  totalElements: number,
  size: number,
  number: number,
  first: boolean,
  last: boolean
}

export interface SavePompeRequest {
  nom: string;
  indiceMecanique: number;
  melange: boolean;
  reservoirId: number;
}

export interface SearchPompeDTO {
  nom: string;
  indice: number;
  reservoir: string;
  carburant: string;
  melange: boolean;
}


export interface CarburantPagination {
  content: [CarburantDTO],
  totalPages: number,
  totalElements: number,
  size: number,
  number: number,
  first: boolean,
  last: boolean
}

export interface SaveSortiePompe {
  pompeId: number
  pompisteId: number
  indice: number
  indiceMeca: number
}

export interface ChangementDesPrixCarburant {
  carburantId: number
  price: number
}

export interface UpdateReservoirRequest {
  reservoirId: number
  nom: string
  capacite: string
}

export interface ChangementDesPrixCarburantResponse {
  date: Date
  carburant: string
  lastPrice: number
  curretPrice: number
}


export interface SortiePompeSearchRequest {
  date: any;
  lastIndex: number;
  curentIndex: number;
  totalVendueEnLitre: number;
  totalVendueEnDh: number;
  pompe: string;
  carburant: string;
  pompistes: string;
}

