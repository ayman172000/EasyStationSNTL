import { Injectable } from '@angular/core';
import {BehaviorSubject, filter, Observable} from "rxjs";
import {User} from "../models/user.model";
import {KeycloakService} from "keycloak-angular";

@Injectable({
  providedIn: 'root'
})
export class UserService {

  private authenticatedUserSubject: BehaviorSubject<User> = new BehaviorSubject<User>({});
  private authenticatedUserObservable: Observable<User> = this.authenticatedUserSubject

    .asObservable()
    .pipe(filter((u) => u != null && u.username != null));

  // constructor(private userApiService: UserApiService, private readonly keycloakService: KeycloakService) {
  //   keycloakService.isLoggedIn().then((isAuthenticated) => {
  //     if (isAuthenticated) {
  //       this.fetchAuthenticatedUserInfo();
  //     }
  //   });
  // }

  // private fetchAuthenticatedUserInfo(): void {
  //   this.userApiService
  //     .getUserInfos()
  //     .pipe(tap((user) => this.authenticatedUserSubject.next(user)))
  //     .subscribe();
  // }

  getAuthenticatedUser(): Observable<User> {
    return this.authenticatedUserObservable;
  }

  // logout(): void {
  //   // this.localStorageService.removeAllItems();
  //   this.keycloakService.logout();
  // }
}
