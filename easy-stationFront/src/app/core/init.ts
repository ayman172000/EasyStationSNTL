import {KeycloakEvent, KeycloakEventType, KeycloakService} from "keycloak-angular";
import {environment} from "../../environments/environment";

export function initializeKeycloak(keycloack:KeycloakService): () => Promise<any> {
  keycloack.keycloakEvents$.subscribe((event:KeycloakEvent)=>{
    if(KeycloakEventType.OnAuthLogout===event?.type) {
      console.log("Log out")
    } else if(event?.type===KeycloakEventType.OnTokenExpired){
      console.log("Token expired")
    } else if(event?.type ===KeycloakEventType.OnAuthRefreshError)
    {
      console.log("Auth refresh error, reloading location")
      location.reload()
    }
  });
  return ():Promise<any>=>{
    return keycloack.init({
      config:{
        url:environment.keycloak.url,
        realm:environment.keycloak.realm,
        clientId:environment.keycloak.clientId,
      },
      loadUserProfileAtStartUp: false,
      initOptions:{
        onLoad: 'login-required',
        checkLoginIframe: false
      },
      bearerExcludedUrls: [],
    })
  }
}
