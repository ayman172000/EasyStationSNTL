import { Injectable } from '@angular/core';
import {environment} from "../../../../environments/environment";
import {HttpClient, HttpParams} from "@angular/common/http";
import {Observable} from "rxjs";
import {SaveVoitureRequest, Voiture, VoiturePagination} from "../../../core/models/gestion-clients.model";
import {searchVoiture} from "../views/gestion-parc-auto/gestion-parc-auto.component";

@Injectable({
  providedIn: 'root'
})
export class GestionParcAutoService {

  private API=environment.api.url
  private requestMapping="easy-station/clients"

  constructor(private _http:HttpClient) { }
  public searchVoiture(page:number,size:number,sort:string,sortBy:string,request:searchVoiture):Observable<VoiturePagination>
  {
    let params=new HttpParams()
    params=params.append('carburant',request.carburant)
    params=params.append('contourKilometrage',request.contourKilometrage)
    params=params.append('matricule',request.matricule)
    params=params.append('model',request.model)
    params=params.append('numeroChassis',request.numeroChassis)
    return this._http.get<VoiturePagination>(this.API+this.requestMapping+"/search/voiture" +
      "?page="+page+
      "&size="+size+
      "&sort="+sort+
      "&sortby="+sortBy,
      {params:params})
  }

  public getListVoiture()
  {
    return this._http.get<Voiture[]>(this.API+this.requestMapping+"/voiture")
  }


  searchVoitureByClient(clientId: number, page: number, size: number, sort: string, sortBy: string):Observable<VoiturePagination>
  {
    return this._http.get<VoiturePagination>(this.API+this.requestMapping+`/voiture/client/${clientId}` +
      "?page="+page+
      "&size="+size+
      "&sort="+sort+
      "&sortby="+sortBy)
  }

  allVoitureByClient(clientId: number):Observable<Voiture[]>
  {
    return this._http.get<Voiture[]>(this.API+this.requestMapping+`/voitures/client/${clientId}`)
  }

  saveVoiture(request:SaveVoitureRequest)
  {
    return this._http.post<Voiture>(this.API+this.requestMapping+"/voiture",request)
  }

  updateVoitute(voiture:SaveVoitureRequest,voitureId:number) {
    return this._http.put<Voiture>(this.API+this.requestMapping+"/voiture/"+voitureId,voiture)

  }

  deleteVoiture(voitureId:number) {
    return this._http.delete(this.API+this.requestMapping+"/voiture/"+voitureId)
  }
}
