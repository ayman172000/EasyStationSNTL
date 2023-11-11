import { Injectable } from '@angular/core';
import {HttpClient, HttpParams} from "@angular/common/http";
import {
  CarburantDTO,
  CarburantPagination, ChangementDesPrixCarburant, ChangementDesPrixCarburantResponse,
  SaveCarburantRequest,
  SearchCarburantDTO
} from "../../../core/models/gestion-carburant.model";
import {environment} from "../../../../environments/environment";
import {Observable} from "rxjs";
import {DetailsCommande, LigneCommandeRequest} from "../../../core/models/inventoty.model";

@Injectable({
  providedIn: 'root'
})
export class CarburantService {
  private requestMaping:string="easy-station/carburants"
  private API=environment.api.url
  constructor(private _http:HttpClient) { }

  public searchCarburant(page:number,size:number,sortDirection:string,sortBy:string,searchCarburantDTO:SearchCarburantDTO):Observable<CarburantPagination>
  {
    let params=new HttpParams()
    params = params.append('nom', searchCarburantDTO.nom);
    params = params.append('ref', searchCarburantDTO.ref);
    params = params.append('cout', searchCarburantDTO.cout);
    params = params.append('prix', searchCarburantDTO.prix);
    return this._http.get<CarburantPagination>(this.API+this.requestMaping+
      "/search?page=" + page + "&size=" + size + "&sort=" +  sortDirection + "&sortby=" + sortBy,{params:params})
  }
  public getAllCarburant():Observable<CarburantDTO[]>
  {
    return this._http.get<CarburantDTO[]>(this.API+this.requestMaping)
  }

  public saveCarburant(request:SaveCarburantRequest):Observable<CarburantDTO>
  {
    return this._http.post<CarburantDTO>(this.API+this.requestMaping,request)
  }

  public updateCarburant(carburantDTO:CarburantDTO):Observable<CarburantDTO>
  {
    return this._http.put<CarburantDTO>(this.API+this.requestMaping+"/"+carburantDTO.idProduit,carburantDTO)
  }

  changementPrix(request: ChangementDesPrixCarburant) {
    return this._http.post<ChangementDesPrixCarburant>(this.API+this.requestMaping+"/changementPrix",request)
  }


  getAllCahngementPrix()
  {
    return this._http.get<ChangementDesPrixCarburantResponse[]>(this.API+this.requestMaping+"/changementPrix")
  }

  addLigneCommande(request:LigneCommandeRequest) {
    return this._http.post(this.API+'easy-station/commande/details',request)
  }

  updateLigneCommande(detailsCommande: DetailsCommande) {
    return this._http.put(this.API+'easy-station/commande/details/'+detailsCommande.id,detailsCommande)
  }

  delete(id:number) {
    return this._http.delete(this.API+this.requestMaping+"/"+id)
  }
}
