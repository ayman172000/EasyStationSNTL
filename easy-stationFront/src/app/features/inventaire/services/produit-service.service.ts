import { Injectable } from '@angular/core';
import {environment} from "../../../../environments/environment";
import {HttpClient} from "@angular/common/http";
import {Observable} from "rxjs";
import {
  DepotageCarburantRequest,
  Product,
  ProductPagination,
  saveProductRequest,
  Stock
} from "../../../core/models/inventaire.model";
import {DepotageRequest} from "../../../core/models/inventoty.model";

@Injectable({
  providedIn: 'root'
})
export class ProduitServiceService {
  private API=environment.api.url

  constructor(private _http:HttpClient) { }

  public getAllProductService():Observable<Product[]>
  {
    return this._http.get<Product[]>(this.API+"easy-station/product-for-operation")
  }

  public getListProduits():Observable<Product[]>
  {
    return this._http.get<Product[]>(this.API+"easy-station/products")
  }

  public getListProduitsForService():Observable<Product[]>
  {
    return this._http.get<Product[]>(this.API+"easy-station/products/operation")
  }

  public getAllProductByDepot(depotId:number)
  {
    return this._http.get<Stock[]>(this.API+"easy-station/product/depot/"+depotId)
  }

  public deletePiece(id:number)
  {
    return this._http.delete(this.API+"easy-station/pieceDeRechange/"+id);
  }

  public deleteHuile(id:number)
  {
    return this._http.delete(this.API+"easy-station/huile/"+id)
  }

  public saveHuile(request:saveProductRequest)
  {
    return this._http.post(this.API+"easy-station/huile",request)
  }

  public savePiece(request:saveProductRequest)
  {
    return this._http.post(this.API+"easy-station/pieceDeRechange",request)
  }

  public updateHuile(request:Product)
  {
    return this._http.put(this.API+"easy-station/huile/"+request.idProduit,request)
  }


  public updatePiece(request:Product)
  {
    return this._http.put(this.API+"easy-station/pieceDeRechange/"+request.idProduit,request)
  }

  public saveLavage(req:Product)
  {
    return this._http.post<Product>(this.API+"easy-station/lavageService",req)
  }

  public updateLavage(lavage:Product)
  {
    return this._http.put(this.API+"easy-station/lavageService/"+lavage.idProduit,lavage)
  }

  getAllService() {
    return this._http.get<Product[]>(this.API+"easy-station/service")
  }

  depoterLigneCmdCarburant(request: DepotageCarburantRequest) {
    return this._http.post(this.API+'easy-station/commande/details/depotageCarburant',request)
  }

  depoterLigneCmdHuilePiece(req: DepotageRequest) {
    return this._http.post(this.API+'easy-station/commande/details/depotage',req)  }

  public updateProduct(req:Product)
  {
    return this._http.put(this.API+"easy-station/product/"+req.idProduit,req)
  }


}
