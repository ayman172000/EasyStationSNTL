import { Injectable } from '@angular/core';
import {HttpClient, HttpParams} from "@angular/common/http";
import {map, Observable} from "rxjs";
import {
  PompeDTO,
  PompePagination,
  SavePompeRequest,
  SearchPompeDTO
} from "../../../core/models/gestion-carburant.model";
import {environment} from "../../../../environments/environment";

@Injectable({
  providedIn: 'root'
})
export class PompeService {
  private requestMaping:string="easy-station/pompes"
  private API=environment.api.url
  constructor(private _http:HttpClient) {
  }

  public getAllPompe(page:number,size:number,sortDirection:string,sortBy:string,searchPompeDTO:SearchPompeDTO):Observable<PompePagination> {
    let params=new HttpParams()
    params=params.append('carburant',searchPompeDTO.carburant)
    params=params.append('nom',searchPompeDTO.nom)
    params=params.append('reservoir',searchPompeDTO.reservoir)
    params=params.append('indice',searchPompeDTO.indice)
    params=params.append('melage',searchPompeDTO.melange)
    return this._http.get<PompePagination>(this.API + this.requestMaping + "/search?page=" + page + "&size=" + size + "&sort=" +  sortDirection + "&sortby=" + sortBy,{params:params})
  }
  public getAllPompewithoutPagination():Observable<PompeDTO[]> {
    return this._http.get<PompeDTO[]>(this.API + this.requestMaping)
  }


  public getPompe(id:number):Observable<PompeDTO>
  {
    return this._http.get<PompeDTO>(this.API+this.requestMaping+"/"+id)
  }

  public savePompe(request:SavePompeRequest):Observable<PompeDTO>
  {
    return this._http.post<PompeDTO>(this.API+this.requestMaping,request)

  }
  public updatePompe(pompeDTO:PompeDTO):Observable<PompeDTO>
  {
    return this._http.put<PompeDTO>(this.API+this.requestMaping+"/"+pompeDTO.pompeId,pompeDTO)
  }

  public deletePompe(id:number):Observable<void>
  {
    return this._http.delete<void>(this.API+this.requestMaping+"/"+id)
  }
}
