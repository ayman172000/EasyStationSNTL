import { Injectable } from '@angular/core';
import {environment} from "../../../../environments/environment";
import {HttpClient, HttpParams} from "@angular/common/http";
import {ObjectPagination} from "../../../_shared/shared/models";
import {Commande, DetailsCommande, InitCommandeRequest} from "../../../core/models/inventoty.model";
import {Observable} from "rxjs";
import {VenteDirectRequest} from "../../../core/models/ventes";
import {SearchCommandeRequest} from "../views/gestion-commande/gestion-commande.component";

@Injectable({
  providedIn: 'root'
})
export class CommandesService {
  private API=environment.api.url
  private requestMapping="easy-station/commande"
  constructor(private _http:HttpClient) { }

  public searchCommande(page:number,size:number,sort:string,sortBy:string,request:SearchCommandeRequest,fournisseurId:number):Observable<ObjectPagination<Commande>>
  {
    let params=new HttpParams()
    params=params.append('fournisseur',request.fournisseur)
    params=params.append('date',request.dateCommande)
    params=params.append('type',request.typeCommande)
    params=params.append('etat',request.etatCommande)
    params=params.append('fournisseurId',fournisseurId)
    return this._http.get<ObjectPagination<Commande>>(this.API+this.requestMapping
      +"?page="+page
    +"&size="+size
    +"&sort="+sort
    +"&sortby="+sortBy,{params:params})
  }

  public searchCommandeByFournisseur(fid:number,page:number,size:number,sort:string,sortBy:string,request:SearchCommandeRequest):Observable<ObjectPagination<Commande>>
  {
    let params=new HttpParams()
    params=params.append('fournisseur',request.fournisseur)
    params=params.append('date',request.dateCommande)
    params=params.append('type',request.typeCommande)
    params=params.append('etat',request.etatCommande)
    return this._http.get<ObjectPagination<Commande>>(this.API+this.requestMapping+"/fournisseur/"+fid
      +"?page="+page
      +"&size="+size
      +"&sort="+sort
      +"&sortby="+sortBy,{params:params})
  }

  public getCommandeById(id:number):Observable<Commande>
  {
    return this._http.get<Commande>(this.API+this.requestMapping+"/"+id)
  }

  public initCommande(req:InitCommandeRequest):Observable<Commande>
  {
    return this._http.post<Commande>(this.API+this.requestMapping,req)
  }



  public getDetailsCommande(id:number,page:number,size:number,sort:string,sortBy:string):Observable<ObjectPagination<DetailsCommande>>
  {
    return this._http.get<ObjectPagination<DetailsCommande>>(this.API+this.requestMapping+"/details/"+id
      +"?page="+page
      +"&size="+size
      +"&sort="+sort
      +"&sortby="+sortBy)
  }

  venteDirect(request: VenteDirectRequest) {
    return this._http.post(this.API+"easy-station/commande/venteDirect",request)
  }

  deleteCommande(commandeId:number) {
    return this._http.delete(this.API+this.requestMapping+'/'+commandeId)
  }

  deleteLigneCommande(id:number) {
    return this._http.delete(this.API+this.requestMapping+'/details/'+id)
  }
}
