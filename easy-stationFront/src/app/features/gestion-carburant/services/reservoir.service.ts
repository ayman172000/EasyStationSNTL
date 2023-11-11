import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {environment} from "../../../../environments/environment";
import {Observable} from "rxjs";
import {ReservoirDTO, SaveReservoirRequest, UpdateReservoirRequest} from "../../../core/models/gestion-carburant.model";

@Injectable({
  providedIn: 'root'
})
export class ReservoirService {
  private requestMaping:string="easy-station/reservoirs"
  private API=environment.api.url
  constructor(private _http:HttpClient) { }


  public getAllReservoirs():Observable<ReservoirDTO[]>
  {
    return this._http.get<Array<ReservoirDTO>>(this.API+this.requestMaping);
  }

  public getReservoir(id:number):Observable<ReservoirDTO>
  {
    return this._http.get<ReservoirDTO>(this.API+this.requestMaping+"/"+id);
  }

  public saveResrvoir(request:SaveReservoirRequest):Observable<ReservoirDTO>
  {
    return this._http.post<ReservoirDTO>(this.API+this.requestMaping,request);
  }

  public updateReservoir(request:UpdateReservoirRequest):Observable<ReservoirDTO>
  {
    return this._http.put<ReservoirDTO>(this.API+this.requestMaping+"/"+request.reservoirId,request);
  }
}


