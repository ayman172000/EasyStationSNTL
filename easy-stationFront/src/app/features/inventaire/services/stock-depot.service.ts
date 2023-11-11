import { Injectable } from '@angular/core';
import {environment} from "../../../../environments/environment";
import {HttpClient} from "@angular/common/http";
import {Observable} from "rxjs";
import {Depot, Stock} from "../../../core/models/inventaire.model";
import {ObjectPagination} from "../../../_shared/shared/models";
import {StockResponse} from "../../../core/models/inventoty.model";
import {CarburantEnRepture} from "../../../_shared/shared/components/home/home.component";

@Injectable({
  providedIn: 'root'
})
export class StockDepotService {
  private API=environment.api.url
  private requestMapping="easy-station/depot"
  constructor(private _http:HttpClient) { }

  public getAllDepot():Observable<Depot[]>
  {
    return this._http.get<Depot[]>(this.API+this.requestMapping)
  }

  public getStockByDepot(id:number,page:number,size:number,keyword:string,sort:string,sortBy:string):Observable<ObjectPagination<Stock>>
  {
    return this._http.get<ObjectPagination<Stock>>(this.API+"easy-station/stock/depot/"+id
      +"?page="+page
    +"&size="+size
    +"&sort="+sort
    +"&sortby="+sortBy
    +"&keyword="+keyword)
  }

  getAllProductByDepot(depotId: number) {
    return this._http.get<Array<Stock>>(this.API+"easy-station/product/depot/"+depotId)
  }

  saveDepot(depot:Depot)
  {
    return this._http.post(this.API+"easy-station/depot",depot)
  }

  updateDepot(depot:Depot)
  {
    return this._http.put(this.API+"easy-station/depot/"+depot.depotId,depot)
  }

  getAllReservoirByProduit(productId: number) {
    return this._http.get<Array<any>>(this.API + "easy-station/stockReservoir/" + productId)
  }

  getListProductInRepture()
  {
    return this._http.get<StockResponse[]>(this.API+'easy-station/productInRepture')
  }

  getCarburanteEnRepture()
  {
    return this._http.get<CarburantEnRepture[]>(this.API+'analytics/carburant/repture')
  }


  getStockCarburant()
  {
    return this._http.get<any>(this.API+'analytics/stock/carburant')
  }


  getStockHuilePieces()
  {
    return this._http.get<any>(this.API+'analytics/stock/pieces-huile')
  }

  getCommandeEnCoursCount()
  {
    return this._http.get<any>(this.API+'analytics/commande/count')
  }

  situationfournisseur()
  {
    return this._http.get<any>(this.API+'analytics/situation/fournisseur')
  }
}
