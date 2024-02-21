import { Injectable } from '@angular/core';
import {NbMenuItem, NbMenuService} from "@nebular/theme";
import {UserService} from "./user.service";
import {Router} from "@angular/router";
import {map} from "rxjs";
import {AuthenticationService} from "./authentication.service";

@Injectable({
  providedIn: 'root'
})
export class MenuService {

  constructor(
    private readonly nbMenuService: NbMenuService,
    private readonly userService: UserService,
    private authService:AuthenticationService,
    readonly router:Router
  ) { }

  init():void{
    this.nbMenuService
      .onItemClick()
      .pipe(map(({ item: { title } }) => title))
      .subscribe((title) =>{
        if (title === 'Se déconnecter'){
          //console.log('Se déconnecter');
          // this.userService.logout();
          this.authService.logOut()
        }
      });
  }
  getMenuItems(){
    let menus = [] as NbMenuItem[];
    // return this.userService.getAuthenticatedUser().pipe(
    // map((user: User) => {

    // if (user.listRoles?.includes(Role.OPERATOR)) {
    if (1) {
      menus = [
        ...menus,
        {
          title: 'Acceuil',
          icon: 'home-3-line',
          link: '/home',
        },
        {
          title: 'Statistique et KPI',
          icon: 'bar-chart-grouped-line',
          link: '/pilotage',
        },
        {
          title: 'Ventes',
          icon: 'currency-line',
          expanded: false,
          children: [
            {
              title: 'Fiche Vente Journalierre',
              link: '/fiche-vente',
              icon:'arrow-right-s-line'
            },
            /*{
              title: 'Sorties Pompes',
              link: '/sortie-pompes',
              icon:'arrow-right-s-line'
            },*/
            {
              title: 'Vente direct',
              link: '/vente-direct',
              icon:'arrow-right-s-line'
            },
            {
              title: 'Factures',
              link: '/factures',
              icon:'arrow-right-s-line'
            },
            {
              title: 'Devis',
              link: '/devis',
              icon:'arrow-right-s-line'
            },
          ],
        },
        {
          title: 'Gestion carburant',
          icon: 'gas-station-line',
          expanded: false,
          children: [
            {
              title: 'Reservoir',
              link: '/reservoirs',
              icon:'arrow-right-s-line'
            },
            {
              title: 'Gestion des ilots',
              link: '/ilots',
              icon:'arrow-right-s-line'
            },
            {
              title: 'Pompe',
              link: '/pompes',
              icon:'arrow-right-s-line'
            },
            {
              title: 'Produits',
              link: '/carburants',
              icon:'arrow-right-s-line'
            },
            {
              title: 'Historique des prix',
              link: '/changement-prix',
              icon:'arrow-right-s-line'
            },
            {
              title: 'Pompiste',
              link: '/pompistes',
              icon:'arrow-right-s-line'
            },
          ],
        },
        {
          title: 'Service Auto',
          icon: 'steering-2-fill',
          expanded: false,
          children: [
            {
              title: 'Operation service',
              link: '/operations-services',
              icon:'arrow-right-s-line'
            },
            {
              title: 'Produits et services',
              link: '/produits-services',
              icon:'arrow-right-s-line'
            },
            {
              title: 'Operateur',
              link: '/operateurs',
              icon:'arrow-right-s-line'
            }
          ],
        },
        {
          title: 'Gestion Client',
          icon: 'user-line',
          expanded: false,
          children: [
            {
              title: 'Comptes clients',
              link: '/comptes-clients',
              icon:'arrow-right-s-line'
            },
            {
              title: 'Parc auto',
              link: '/parc-auto',
              icon:'arrow-right-s-line'
            },
          ],
        },
        {
          title: 'Gestion du stock',
          icon: 'stock-line',
          expanded: false,
          children: [
            {
              title: 'Stock et depot',
              link: '/stock-depot',
              icon:'arrow-right-s-line'
            },
            {
              title: 'Commande',
              link: '/commandes',
              icon:'arrow-right-s-line'
            },
            {
              title: 'Fournisseur',
              link: '/fournisseurs',
              icon:'arrow-right-s-line'
            },
          ],
        },
        {
          title: 'Gestion utilisateurs',
          icon: 'fingerprint-fill',
          link: '/users',
        },
        {
          title: 'Vignette',
          icon: 'list-settings-line',
          link: '/vignette',
        },
        {
          title: 'Paramètre',
          icon: 'list-settings-line',
          link: '/parametre',
        },


      ];
    }

    // if (user.listRoles?.includes(Role.PILOTAGE) || user.listRoles?.includes(Role.OPERATOR)) {
    if (1) {
      menus = [
        ...menus,
        /*{
          title: 'PAGE',
          icon: 'calendar-2-line',
          link: '/historique-demande',
        },*/
      ];
    }

    // if (user.listRoles?.includes(Role.PILOTAGE)) {
    if (1) {
      menus = [
        ...menus,
        /*{
          title: 'PAGE',
          icon: 'bar-chart-grouped-line',
          link: '/pilotage',
        },*/
      ];
    }

    // if (user.listRoles?.includes(Role.ADMIN_FONCT)) {
    if (1) {
      menus = [
        ...menus,
        /*{
          title: 'PAGE',
          icon: 'settings-5-line',
          link: '/gestion-referentiels',
        },
        {
          title: 'PAGE',
          icon: 'user-settings-line',
          link: '/gestion-utilisateurs',
        },*/
      ];
    }

    return [...menus];
    //   })
    // );
  }
}
