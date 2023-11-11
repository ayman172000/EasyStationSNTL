import { Injectable } from '@angular/core';
import {FicheResponse, FicheVenteJourDTO, FicheVenteReq, FicheVenteResponse} from "../../../core/models/ventes";
import {Observable} from "rxjs";
import {HttpClient} from "@angular/common/http";
import {environment} from "../../../../environments/environment";

@Injectable({
  providedIn: 'root'
})
export class FicheVenteService {

  private API=environment.api.url
  constructor(private _http:HttpClient) { }

  public initialFiche(req:FicheVenteReq):Observable<FicheVenteJourDTO>
  {
    return this._http.post<FicheVenteJourDTO>(this.API+"ficheVente",req);
  }

  public getFiche(id:number):Observable<FicheVenteResponse>
  {
    return this._http.get<FicheVenteResponse>(this.API+"ficheVente/"+id)
  }

  public getAll()
  {
    return this._http.get<FicheResponse[]>(this.API+"ficheVente")
  }
}
