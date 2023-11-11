import { Component, OnInit } from '@angular/core';
import {NbSidebarService} from "@nebular/theme";
import {User} from "../../core/models/user.model";
import {UserService} from "../../core/services/user.service";
import {AuthenticationService} from "../../core/services/authentication.service";
import {KeycloakService} from "keycloak-angular";

@Component({
  selector: 'easy-station-header',
  templateUrl: './header.component.html',
  styleUrls: ['./header.component.scss']
})
export class HeaderComponent implements OnInit {
  user!: User;
  userName: string = 'ayman';
  jobTitle: string = '';

  userMenu = [
    {
      title: 'Se déconnecter',
      icon: 'box-arrow-right',
    },
  ];

  constructor(private keycloak:KeycloakService,
              private sidebarService: NbSidebarService) {
    this.keycloak.isLoggedIn().then((authenticated) => {
      if (authenticated) {
        this.keycloak.getKeycloakInstance().loadUserProfile().then((data)=>{
          if(data.username)
          this.userName=data.username
        })
      }
    });
  }


  ngOnInit(): void {
    /*if(this.authService.authenticatedUser)
    {
      this.userName = this.authService.authenticatedUser.username;
      this.jobTitle = this.authService.authenticatedUser?.roles.includes("ADMIN")? 'Manager':'OPERATEUR';
    }*/
  }
  toggleSidebar(): boolean {
    this.sidebarService.toggle(true, 'menu-sidebar');

    return false;
  }

}
