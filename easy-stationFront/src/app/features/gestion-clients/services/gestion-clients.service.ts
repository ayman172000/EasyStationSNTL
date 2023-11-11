import { Injectable } from '@angular/core';
import {environment} from "../../../../environments/environment";
import {HttpClient, HttpParams} from "@angular/common/http";
import {Observable} from "rxjs";
import {
  Client,
  ClientPagination, ClientRequest,
  CustomerAccount, DebitCreditRequest,
  OperationCustomerAccount
} from "../../../core/models/gestion-clients.model";
import {SearchClientRequest} from "../views/gestion-clients/gestion-clients.component";

@Injectable({
  providedIn: 'root'
})
export class GestionClientsService {
  private API=environment.api.url
  private requestMapping="easy-station/clients"
  constructor(private _http:HttpClient) { }

  public search(page:number,size:number,sortDirection:string,sortBy:string,req:SearchClientRequest):Observable<ClientPagination>
  {
    let params=new HttpParams();
    params=params.append('ice',req.ice)
    params=params.append('email',req.addresseMail)
    params=params.append('nom',req.nomComplet)
    params=params.append('raisonSocial',req.raisonSocial)
    params=params.append('repSte',req.representantSte)
    params=params.append('telRepSte',req.telrepresentant)
    return this._http.get<ClientPagination>(this.API+this.requestMapping+
      "/search?page=" + page +
      "&size=" + size +
      "&sort=" +  sortDirection +
      "&sortby=" + sortBy,{params:params})
  }

  public getListClient():Observable<Client[]>
  {
    return this._http.get<Client[]>(this.API+this.requestMapping)
  }


  public getAllOperationAccountByClient(cleintId:number):Observable<OperationCustomerAccount[]>
  {
    return this._http.get<OperationCustomerAccount[]>(this.API+this.requestMapping+`/operation/${cleintId}/history`)
  }


  getAllAccount():Observable<CustomerAccount[]> {
    return this._http.get<CustomerAccount[]>(this.API+this.requestMapping+"/accounts")
  }


  saveClient(request:ClientRequest)
  {
    return this._http.post<Client>(this.API+this.requestMapping,request)
  }
  updateClient(request:Client)
  {
    return this._http.put<Client>(this.API+this.requestMapping+"/"+request.clientId,request)
  }

  debit(request:DebitCreditRequest)
  {
    return this._http.post(this.API+this.requestMapping+"/operation/debit",request)
  }

  credit(request:DebitCreditRequest)
  {
    return this._http.post(this.API+this.requestMapping+"/operation/debit",request)
  }

  public getAccountByClient(clientId:number)
  {
    return this._http.get<CustomerAccount[]>(this.API+this.requestMapping+"/accounts/Client/"+clientId)
  }

  deleteClient(id:number) {
    return this._http.delete(this.API+this.requestMapping+'/'+id)
  }

  getComptePlafonAnalytics()
  {
    return this._http.get<CompteClientPlafon[]>(this.API+'analytics/clients/plafon')
  }

  getSumClientDebiteur() {
    return this._http.get<any>(this.API+'analytics/clients/debiteur')
  }
  getSumClientCriditeur() {
    return this._http.get<any>(this.API+'analytics/clients/criditeur')
  }


}

export interface CompteClientPlafon {
  client: string;
  plafon: number;
  credit: number;
  debit: number;
}
