import { Injectable } from '@angular/core';
import {HttpClient, HttpParams} from "@angular/common/http";
import {environment} from "../../../../environments/environment";
import {Observable} from "rxjs";
import {ObjectPagination} from "../../../_shared/shared/models";
import {SortiePompe} from "../../../core/models/ventes";
import {SaveSortiePompe, SortiePompeSearchRequest} from "../../../core/models/gestion-carburant.model";
import {UtilsService} from "../../../core/services/utils.service";

@Injectable({
  providedIn: 'root'
})
export class SortiePompesService {

  private API=environment.api.url
  private requestMapping="easy-station/sortie-pompes"
  constructor(private http:HttpClient,private utilsService:UtilsService) { }

  getAllSortiePompe(page:number,size:number,sortDirection:string,sortBy:string,request:SortiePompeSearchRequest):Observable<ObjectPagination<SortiePompe>>
  {
    let params = new HttpParams();
    if(request.date)
      console.log(this.utilsService.formatDate(request.date.start,"yyyy-MM-dd").toString())
    params = params.append('date', this.utilsService.formatDate(request.date.start,"yyyy-MM-dd'T'HH:mm").toString());
    params = params.append('ancienIndex', request.lastIndex);
    params = params.append('currentIndex', request.curentIndex);
    params = params.append('venteEnL', request.totalVendueEnLitre);
    params = params.append('venteEnDH', request.totalVendueEnDh);
    params = params.append('pompeName', request.pompe);
    params = params.append('carburantName', request.carburant);
    params = params.append('pompisteName', request.pompistes);
    return this.http.get<ObjectPagination<SortiePompe>>(this.API+this.requestMapping+"?page=" + page + "&size=" + size + "&sort=" +  sortDirection + "&sortby=" + sortBy,{params:params});
  }

  saveSortiePompe(request:SaveSortiePompe):Observable<SortiePompe>
  {
    return this.http.post<SortiePompe>(this.API+this.requestMapping,request)
  }
}
