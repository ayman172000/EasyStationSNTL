import { Injectable } from '@angular/core';
import {environment} from "../../../../environments/environment";
import {HttpClient} from "@angular/common/http";
import { Observable } from 'rxjs';
import {FournisseurDTO, FournisseurPagination, SearchFournisseur} from "../../../core/models/inventoty.model";
import {OperationFournisseur} from "../../../core/models/inventaire.model";
import {
  OperationFournisseurRequest
} from "../components/operation-fournisseur-accounts/operation-fournisseur-accounts.component";

@Injectable({
  providedIn: 'root'
})
export class GestionFournisseurService {

  private requestMaping:string="easy-station/fournisseurs"
  private API=environment.api.url
  constructor(private _http:HttpClient) { }

  public searchFournisseur(page:number,size:number,sortDirection:string,sortBy:string,searchFournisseurDTO:SearchFournisseur):Observable<FournisseurPagination>
  {
    return this._http.post<FournisseurPagination>(this.API+this.requestMaping+"/search"+
      "?page=" + page
      + "&size=" + size
      + "&sort=" +  sortDirection
      + "&sortby=" + sortBy,searchFournisseurDTO
    )
  }

  public getAllFournisseur():Observable<FournisseurDTO[]>
  {
    return this._http.get<FournisseurDTO[]>(this.API+this.requestMaping)
  }



  public saveFournisseur(request:FournisseurDTO):Observable<FournisseurDTO>
  {
    return this._http.post<FournisseurDTO>(this.API+this.requestMaping,request)
  }

  public updateFournisseur(fournisseurDTO:FournisseurDTO):Observable<FournisseurDTO>
  {
    return this._http.put<FournisseurDTO>(this.API+this.requestMaping+"/"+fournisseurDTO.fournisseurId,fournisseurDTO)
  }

  deleteFournisseur(fournisseurId:number) {
    return this._http.delete(this.API+this.requestMaping+'/'+fournisseurId)
  }

  getAllOperationByFournisseur(fournisseurId:number)
  {
    return this._http.get<OperationFournisseur[]>(this.API+this.requestMaping+"/account/"+fournisseurId+"/history")
  }

  saveOperationFournisseur(req: OperationFournisseurRequest) {
    return this._http.post<OperationFournisseur>(this.API+this.requestMaping+"/account",req)
  }
}
