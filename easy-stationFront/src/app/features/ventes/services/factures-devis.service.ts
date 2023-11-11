import { Injectable } from '@angular/core';
import {environment} from "../../../../environments/environment";
import {HttpClient, HttpParams} from "@angular/common/http";
import {Observable} from "rxjs";
import {ObjectPagination} from "../../../_shared/shared/models";
import {
  DetailsDevis,
  DetailsDevisRequest,
  DetailsFactures,
  Devis,
  Facture,
  LigneFactureCarburantRequest
} from "../../../core/models/ventes";
import {SearchDevisFactureRequest} from "../views/factures/factures.component";

@Injectable({
  providedIn: 'root'
})
export class FacturesDevisService {
  private API=environment.api.url
  private requestMappingFacture="easy-station/service-auto/facture"
  private requestMappingDevis="easy-station/service-auto/devis"
  constructor(private http:HttpClient) { }

  getAllFacture(page:number,size:number,sortDirection:string,sortBy:string,request:SearchDevisFactureRequest):Observable<ObjectPagination<Facture>>
  {
    let params = new HttpParams();

    params = params.append('date', request.date.toString());
    params = params.append('montant', request.total);
    params = params.append('client', request.client);
    return this.http.get<ObjectPagination<Facture>>(this.API+this.requestMappingFacture+"?page=" + page + "&size=" + size + "&sort=" +  sortDirection + "&sortby=" + sortBy,{params:params});
  }

  getAllDevis(page:number,size:number,sortDirection:string,sortBy:string,request:SearchDevisFactureRequest):Observable<ObjectPagination<Devis>>
  {
    let params=new HttpParams()
    params = params.append('date', request.date.toString());
    params = params.append('montant', request.total);
    params = params.append('client', request.client);
    return this.http.get<ObjectPagination<Devis>>(this.API+this.requestMappingDevis+"?page=" + page + "&size=" + size + "&sort=" +  sortDirection + "&sortby=" + sortBy,{params:params});
  }

  saveDevis(clientId:number):Observable<Devis>
  {
    return this.http.post<Devis>(this.API+this.requestMappingDevis,clientId)
  }

  saveFactureService(clientId:number):Observable<Facture>
  {
    return this.http.post<Facture>(this.API+this.requestMappingFacture,clientId)
  }
  saveFactureCarburant(clientId:number):Observable<Facture>
  {
    return this.http.post<Facture>(this.API+"easy-station/service-auto/carburant/facture",clientId)
  }

  getDetailsDevis(devisId:number):Observable<DetailsDevis[]>
  {
    return this.http.get<DetailsDevis[]>(this.API+this.requestMappingDevis+"/details/"+devisId);
  }

  gatDetailsFacturs(factureId:number):Observable<DetailsFactures[]>
  {
    return this.http.get<DetailsFactures[]>(this.API+this.requestMappingFacture+"/details/"+factureId);
  }

  public addLigneFactureCarburant(req:LigneFactureCarburantRequest)
  {
    return this.http.post<DetailsFactures>(this.API+"easy-station/service-auto/carburant/facture/details",req)
  }

  public addLigneDevis(req:DetailsDevisRequest,devisId:number)
  {
    return this.http.post<DetailsFactures>(this.API+this.requestMappingDevis+"/details/"+devisId,req)
  }

  deleteDevis(devisId:number) {
    return this.http.delete(this.API+this.requestMappingDevis+'/'+devisId)

  }
}
