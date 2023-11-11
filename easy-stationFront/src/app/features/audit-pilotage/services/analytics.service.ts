import {Injectable} from "@angular/core";
import {Observable} from "rxjs";
import {HttpClient, HttpParams} from "@angular/common/http";
import {environment} from "../../../../environments/environment";
import {
  CommandeByTypeCount,
  SortiePompeByPompe,
  VenteByEmployee,
  VenteByPaiments,
  VenteCarburantAnalytics, VenteCarburantByType,
  VenteServiceAnalytics
} from "../views/pilotage/pilotage.component";

@Injectable()
export class AnalyticsService {
  private readonly API: string = `${environment.api.url}`;

  constructor(private http: HttpClient) {
  }

  getTotalVenteCarburant(dateDemandeFrom: string, dateDemandeTo: string)
  {
    let params=new HttpParams()
    params=params.append('from',dateDemandeFrom)
    params=params.append('to',dateDemandeTo)
    return this.http.get<VenteCarburantAnalytics[]>(this.API+ 'analytics/vente/carburant',{params:params})
  }

  getTotalVenteService(dateDemandeFrom: string, dateDemandeTo: string)
  {
    let params=new HttpParams()
    params=params.append('from',dateDemandeFrom)
    params=params.append('to',dateDemandeTo)
    return this.http.get<VenteServiceAnalytics[]>(this.API+ 'analytics/vente/service',{params:params})
  }

  getVenteByTypePaiement(dateDemandeFrom: string, dateDemandeTo: string, fw: string) {
    let params=new HttpParams()
    params=params.append('from',dateDemandeFrom)
    params=params.append('to',dateDemandeTo)
    params=params.append('fw',fw)
    return this.http.get<VenteByPaiments[]>(this.API+ 'analytics/vente/type-paiement',{params:params})

  }

  getVenteByEmployee(from:string,to:string,fw:string) {
    let params=new HttpParams()
    params=params.append('from',from)
    params=params.append('to',to)
    params=params.append('fw',fw)
    return this.http.get<VenteByEmployee[]>(this.API+ 'analytics/vente/employee',{params:params})
  }

  getVenteCarburantByType(dateDemandeFrom: string, dateDemandeTo: string) {
    let params=new HttpParams()
    params=params.append('from',dateDemandeFrom)
    params=params.append('to',dateDemandeTo)
    return this.http.get<VenteCarburantByType[]>(this.API+ 'analytics/vente/carburant/type',{params:params})
  }

  getSortiePompeByPompe(from:string,to:string)
  {
    let params=new HttpParams()
    params=params.append('from',from)
    params=params.append('to',to)
    return this.http.get<SortiePompeByPompe[]>(this.API+ 'analytics/sortie-pompe/pompes',{params:params})
  }

  getCommandeByTypeCount(from:string,to:string)
  {
    let params=new HttpParams()
    params=params.append('from',from)
    params=params.append('to',to)
    return this.http.get<CommandeByTypeCount[]>(this.API+ 'analytics/commande/type',{params:params})
  }



}
