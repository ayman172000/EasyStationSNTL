import { Injectable } from '@angular/core';
import {environment} from "../../../../environments/environment";
import {HttpClient, HttpParams} from "@angular/common/http";
import {Observable} from "rxjs";
import {ObjectPagination} from "../../../_shared/shared/models";
import {
  OperationService,
  OperationServiceDetails, OperationServiceDetailsRequest, OperationServiceDetailsServiceRequest,
  OperationServiceRequest, ReglerOperationRequest
} from "../../../core/models/service-auto.model";

@Injectable({
  providedIn: 'root'
})
export class ServiceAutoService {

  private requestMaping:string="easy-station/service-auto"
  private API=environment.api.url
  constructor(private _http:HttpClient) { }

  public searchOperations(page:number,size:number,sortDirection:string,sortBy:string,request:SearchOperationServiceRequest):Observable<ObjectPagination<OperationService>>
  {
    let params=new HttpParams()
    params = params.append('date',request.date.toString())
    params = params.append('client',request.client)
    params = params.append('voiture',request.voiture)
    params = params.append('operateur',request.operateur)
    params = params.append('status',request.etatOperation)
    return this._http.get<ObjectPagination<OperationService>>(this.API+this.requestMaping+
      "/operations/search?page=" + page + "&size=" + size + "&sort=" +  sortDirection + "&sortby=" + sortBy,{params:params})
  }

  public searchOperationsDetails(id:number)
  {
    return this._http.get<OperationServiceDetails[]>(this.API+this.requestMaping+"/operation/details/"+id)
  }


  public searchOperationsByCar(carId:number,page:number,size:number,sortDirection:string,sortBy:string):Observable<ObjectPagination<OperationService>>
  {
    return this._http.get<ObjectPagination<OperationService>>(this.API+this.requestMaping+
      "/operation/voiture/"+carId+"?page=" + page + "&size=" + size + "&sort=" +  sortDirection + "&sortby=" + sortBy)
  }

  public saveOperationService(req:OperationServiceRequest)
  {
    return this._http.post(this.API+this.requestMaping+"/operation",req)
  }

  public addProductToOpertionService(req:OperationServiceDetailsRequest)
  {
    return this._http.post(this.API+this.requestMaping+'/operation/details',req)
  }


  reglerOperation(request: ReglerOperationRequest,operationId:number) {
    return this._http.put(this.API+this.requestMaping+'/operation/cloture/'+operationId,request)
  }

  deleteLigneOperationService(depotId: number, productId: number, qte: number,ligneId:number) {
    return this._http.delete(this.API+this.requestMaping+'/operation/details/'+ligneId+"?productId="+productId+"&depotId="+depotId+"&qte="+qte)
  }

  deleteOperation(operationServiceId: number) {
    return this._http.delete(this.API+'easy-station/service-auto/operation/'+operationServiceId)
  }

  addServiceToOperationService(request: OperationServiceDetailsServiceRequest) {
    return this._http.post(this.API+this.requestMaping+'/service/details',request)

  }

  deleteLigneService(detailsOperationServiceId: number) {
    return this._http.delete(this.API+'easy-station/service-auto//service/details/'+detailsOperationServiceId)

  }
}

interface SearchOperationServiceRequest {
  date: Date;
  client: string;
  voiture: string;
  operateur: string;
  etatOperation: string;
}
