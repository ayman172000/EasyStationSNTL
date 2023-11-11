import { Injectable } from '@angular/core';
import {environment} from "../../../../environments/environment";
import {HttpClient, HttpParams} from "@angular/common/http";
import {Observable} from "rxjs";
import {ObjectPagination} from "../../../_shared/shared/models";
import {SearchVenteDirect, VenteDirect} from "../../../core/models/ventes";

@Injectable({
  providedIn: 'root'
})
export class VentesDirectService {
  private API=environment.api.url
  private requestMapping="easy-station/commande/venteDirect"
  constructor(private http:HttpClient) { }

  getAllVenteDirect(page:number,size:number,sortDirection:string,sortBy:string,request:SearchVenteDirect):Observable<ObjectPagination<VenteDirect>>
  {
    let params = new HttpParams();
    params = params.append('date', request.date);
    params = params.append('montant', request.montant);
    params = params.append('client', request.client);
    params = params.append('commande', request.commande);
    return this.http.get<ObjectPagination<VenteDirect>>(this.API+this.requestMapping+"?page=" + page + "&size=" + size + "&sort=" +  sortDirection + "&sortby=" + sortBy,{params:params});
  }

}
