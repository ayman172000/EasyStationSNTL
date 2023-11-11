import { Injectable } from '@angular/core';
import {HttpClient, HttpParams} from "@angular/common/http";
import {environment} from "../../../../environments/environment";
import {
  DebitCreditEmployeReq,
  EmployeeDTO,
  EmployeePagination,
  OperateurDTO, OperationEmployeAccount,
  PompisteDTO,
  SearchEmployee
} from "../../../core/models/hr.modele";
import {Observable} from "rxjs";
import {ObjectPagination} from "../../../_shared/shared/models";

@Injectable({
  providedIn: 'root'
})
export class GestionEmployeService {
  private API=environment.api.url
  private requestMapping="easy-station/hr/employees"
  private requestMappingPomoiste="easy-station/pompistes"
  constructor(private _http:HttpClient) { }

  public savePompiste(employe:PompisteDTO):Observable<EmployeeDTO>
  {
    return this._http.post<EmployeeDTO>(this.API+"easy-station/pompistes",employe)
  }
  public saveOperateur(employe:OperateurDTO):Observable<EmployeeDTO>
  {
    return this._http.post<EmployeeDTO>(this.API+"easy-station/service-auto/operateur",employe)
  }

  public updateOperateur(employe:EmployeeDTO):Observable<EmployeeDTO>
  {
    return this._http.put<EmployeeDTO>(this.API+"easy-station/service-auto/operateur"+"/"+employe.id,employe)
  }
  public updatePompiste(employe:EmployeeDTO):Observable<EmployeeDTO>
  {
    return this._http.put<EmployeeDTO>(this.API+"easy-station/pompistes"+"/"+employe.id,employe)
  }

  public serachEmployee(page:number,size:number,sortDirection:string,sortBy:string,searchEmployee:SearchEmployee)
  {
    return this._http.post<EmployeePagination>(this.API+this.requestMapping+"/search?" +
      "page=" + page +
      "&size=" + size +
      "&sort=" +  sortDirection +
      "&sortby=" + sortBy,searchEmployee)
  }
  public serachPompiste(page:number,size:number,sortDirection:string,sortBy:string,request:SearchEmployee):Observable<PompisteDTO[]>
  {
    return this._http.get<PompisteDTO[]>(this.API+"easy-station/pompistes")
    /*return this._http.post<EmployeePagination>(this.API+this.requestMapping+"/search/pompiste?" +
      "page=" + page +
      "&size=" + size +
      "&sort=" +  sortDirection +
      "&sortby=" + sortBy,searchEmployee)*/
  }

  public serachOperateur(page:number,size:number,sortDirection:string,sortBy:string):Observable<ObjectPagination<OperateurDTO>>
  {
    return this._http.get<ObjectPagination<OperateurDTO>>(this.API+"easy-station/hr/employees/search/operateur"+"?page=" + page + "&size=" + size + "&sort=" +  sortDirection + "&sortby=" + sortBy)
  }

  public getAllPompiste():Observable<PompisteDTO[]>
  {
    return this._http.get<PompisteDTO[]>(this.API+this.requestMappingPomoiste)
  }

  getAllOperateur():Observable<EmployeeDTO[]> {
    return this._http.get<EmployeeDTO[]>(this.API+'easy-station/service-auto/operateur')
  }

  getAllOperationAccountByEmploye(employeId: number):Observable<OperationEmployeAccount[]> {
    return this._http.get<OperationEmployeAccount[]>(this.API+this.requestMapping+"/comptes/historique/"+employeId)
  }

  getAllEmployee()
  {
    return this._http.get<EmployeeDTO[]>(this.API+"easy-station/hr/employes")
  }

  debit(request: DebitCreditEmployeReq) {
    return this._http.post(this.API+'easy-station/hr/comptes-employes/debit',request)
  }

  credit(request: DebitCreditEmployeReq) {
    return this._http.post(this.API+'easy-station/hr/comptes-employes/credit',request)
  }

  deleteOperateur(id:number) {
    return this._http.delete(this.API+"easy-station/service-auto/operateur/"+id)
  }
}
