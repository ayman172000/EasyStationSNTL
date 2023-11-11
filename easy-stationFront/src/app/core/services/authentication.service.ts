import {HttpClient, HttpHeaders} from '@angular/common/http';
import { Injectable } from '@angular/core';
import {AppRole, AppUser, AppUserLogin, ChangementMDPReq, jwtAuth, loginRequest, UserForm} from "../models/user";
import {JwtHelperService} from "@auth0/angular-jwt";
import {Router} from "@angular/router";
import {Observable} from "rxjs";
import {environment} from "../../../environments/environment";
import {KeycloakEventType, KeycloakService} from "keycloak-angular";
import {KeycloakProfile} from "keycloak-js";

@Injectable({
  providedIn: 'root'
})
export class AuthenticationService {
  API = environment.api.url
  public profile? : KeycloakProfile;
  headers = new HttpHeaders()
    .set('content-type', 'application/json')
    .set('Authorization', 'Bearer ' + localStorage.getItem("authenticatedUserToken"));
  public authenticatedUser: AppUserLogin | undefined

  constructor(private http: HttpClient,
              private jwtHelper: JwtHelperService,
              private router: Router,
              private kcService:KeycloakService) {
    this.init()
  }

  init(){
    this.kcService.keycloakEvents$.subscribe({
      next: (e) => {
        if (e.type == KeycloakEventType.OnAuthSuccess) {
          this.kcService.loadUserProfile().then(profile=>{
            this.profile=profile;
          });
        }
      }
    });
  }

  public login(user: loginRequest): Observable<jwtAuth> {
    return this.http.post<jwtAuth>(this.API + "login?username=" + user.username + "&password=" + user.password, null)
  }

  public authenticate(jwt: jwtAuth) {
    if (!this.jwtHelper.isTokenExpired(jwt.acces_token) == true) {
      let decodeToken = this.jwtHelper.decodeToken(jwt.acces_token);
      this.authenticatedUser = new AppUserLogin(decodeToken.sub, decodeToken.roles)
      localStorage.setItem("authenticatedUserToken", jwt.acces_token)
      localStorage.setItem("refreshToken", jwt.refresh_token)
      this.router.navigateByUrl("easy-station")
      /*if(decodeToken.roles.includes("ADMIN"))
        this.router.navigateByUrl("")
      else if(decodeToken.roles.includes(""))
        this.router.navigateByUrl("")
      else if(decodeToken.roles.includes(""))
        this.router.navigateByUrl("")*/
    }
  }

  public isAuthenticated(): boolean {
    return !this.authenticatedUser == undefined
  }

  public logOut() {
    //localStorage.removeItem("authenticatedUserToken")
    //localStorage.removeItem("refreshToken")
    //this.authenticatedUser = undefined;
    //this.router.navigateByUrl("")
    this.kcService.logout(window.location.origin+"/easy_station");
  }





  getTokenByRefreshToken(): boolean {
    let refreshToken = 'Bearer ' + localStorage.getItem("authenticatedUserToken")
    if (localStorage.getItem("authenticatedUserToken") != null) {
      this.http.get<jwtAuth>(this.API + "refreshToken/" + refreshToken).subscribe(data => {
        this.authenticate(data)
        return true
      })
      return false
    } else {
      return false;
    }
  }

  public hasRole(role:string)
  {
    return this.authenticatedUser?.roles.includes(role)
  }

  public getAllUsers()
  {
    return this.http.get<AppUser[]>(this.API+"/users",{
      headers:this.headers
    })
  }

  public  getAllRoles()
  {
    return this.http.get<Array<AppRole>>(this.API+"/roles",{
      headers:this.headers
    })
  }

  public saveUser(req:UserForm)
  {
    return this.http.post(this.API+"/register",req,{
        headers:this.headers
      }
    )
  }

  public getListRoleByUser(id:number)
  {
    return this.http.get<Array<AppRole>>(this.API+"/users/roles/"+id,{
      headers:this.headers
    })
  }

  public invokeRole(userId:number,roleId:number)
  {
    return this.http.delete(this.API+"/users/"+userId+"/invokeroles/"+roleId,{
      headers:this.headers
    })
  }
  public grantRole(userId:number,roleId:number)
  {
    return this.http.delete(this.API+"/users/"+userId+"/grantroles/"+roleId,{
      headers:this.headers
    })
  }

  public bloquerUser(userId:number)
  {
    return this.http.delete(this.API+"/users/"+userId,{
      headers:this.headers
    })
  }

  public changeMdp(req:ChangementMDPReq)
  {
    console.log(req)
    return this.http.put(this.API+"/users",req,{
      headers:this.headers
    })
  }
}
