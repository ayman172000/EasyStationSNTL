import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {environment} from "../../../../environments/environment";
import {applicationConst} from "../../../core/models/parametre";

@Injectable({
  providedIn: 'root'
})
export class ApplicationServiceService {
  private requestMaping:string="easy-station/parametre"
  private API=environment.api.url
  constructor(private http:HttpClient) { }


  public getAllData()
  {
    return this.http.get<applicationConst>(this.API+this.requestMaping+"/const")
  }

  public saveOrUpdateData(req:applicationConst,id:number)
  {
    return this.http.post<applicationConst>(this.API+this.requestMaping+"/const/"+id,req)
  }
}
