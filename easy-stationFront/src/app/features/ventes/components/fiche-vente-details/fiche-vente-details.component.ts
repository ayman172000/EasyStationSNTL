import { Component, OnInit } from '@angular/core';
import {FicheVenteService} from "../../services/fiche-vente.service";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {ObjectPagination} from "../../../../_shared/shared/models";
const pdfMake = require('pdfmake/build/pdfmake.js');
import * as pdfFonts from 'pdfmake/build/vfs_fonts';
(<any>pdfMake).vfs = pdfFonts.pdfMake.vfs;
import {
  BilanEnMatiere, BilanEnMatiereForFicheVenteResponse, Caisse, CaissForFicheVenteResponse,
  DetailsDevis,
  FicheVenteJourDTO,
  FicheVenteResponse, OperationCompteEmployeForFicheVenteResponse,
  OperationCompteForFicheVenteResponse, OperationServiceForFicheVenteResponse,
  SortiePompe,
  SortiePompeForFicheVenteResponse, VenteCarburantDirectForFicheVenteResponse,
  VenteHuilePompisteForFicheVenteResponse
} from "../../../../core/models/ventes";
import {ActivatedRoute} from "@angular/router";
import {UtilsService} from "../../../../core/services/utils.service";
import {Alignment, Margins} from "pdfmake/interfaces";
import {OperationService} from "../../../../core/models/service-auto.model";
import {ApplicationServiceService} from "../../../Parametre/services/application-service.service";
import {applicationConst} from "../../../../core/models/parametre";

@Component({
  selector: 'easy-station-fiche-vente-details',
  templateUrl: './fiche-vente-details.component.html',
  styleUrls: ['./fiche-vente-details.component.scss']
})
export class FicheVenteDetailsComponent implements OnInit {


  data$!: Observable<AppDataState<FicheVenteResponse>>
  readonly DataStateEnum = DataStateEnum;
  const!: applicationConst;
  constructor(private service:FicheVenteService,private route:ActivatedRoute,
              private utilsService:UtilsService,private serviceApplication:ApplicationServiceService) { }

  ngOnInit(): void {
    this.data$=this.service.getFiche(this.route.snapshot.params['id']).pipe(
      map(response => {
        return ({dataState: DataStateEnum.LOADED, data: response})
      }),
      startWith({dataState: DataStateEnum.LOADING}),
      catchError(err => of({
        dataState: DataStateEnum.ERROR,
        errorMessage: err.message,
        this: this.utilsService.displayError('Une erreur technique est survenue', "Erreur")
      }))
    );
  }

  elementPerPage:number= 6;
  settingsSPTable = {
    pager: {
      display: true,
      perPage: this.elementPerPage,
    },
    actions: false,
    //hideSubHeader: true,
    columns: {
      pompisteName: {
        title: 'Pompiste',
      },
      pompeName: {
        title: 'Pompe',
      },
      lastIndex: {
        title: 'Ancien Index',
      },
      currentIndex: {
        title: 'Index courent',
      },
      totalVenduL: {
        title: 'Total en L',
      },
      totalVenduDh: {
        title: 'Total en DH',
      },
    },
    noDataMessage: 'Aucune donnée disponible',
    attr: {
      class: 'ng2-smart'
    },
  };
  settingsVCDTable= {
  class: 'table',
  pager: {
    display: true,
    perPage: this.elementPerPage,
  },
  actions: false,
  //hideSubHeader: true,
  columns: {
    date: {
      title: 'Date',
    },
    commande: {
      title: 'Commande',
    },
    customerName: {
      title: 'Client',
    },
    montant: {
      title: 'Montant',
    },
  },
    noDataMessage: 'Aucune donnée disponible',
    attr: {
      class: 'ng2-smart'
    },
};
  settingsVHTable= {
    class: 'table',
    pager: {
      display: true,
      perPage: this.elementPerPage,
    },
    actions: false,
    //hideSubHeader: true,
    columns: {
      pompisteName: {
        title: 'Pompiste',
      },
      productName: {
        title: 'Produit',
      },
      qte: {
        title: 'Quantite',
      },
      montant: {
        title: 'Montant',
      },
    },
    noDataMessage: 'Aucune donnée disponible',
    attr: {
      class: 'ng2-smart'
    },
  };
  settingsOSTable= {
    class: 'table',
    pager: {
      display: true,
      perPage: this.elementPerPage,
    },
    actions: false,
    //hideSubHeader: true,
    columns: {
      customerName: {
        title: 'Client',
      },
      operateurName: {
        title: 'Operateur',
      },
      montant: {
        title: 'Montant',
      },
    },
    noDataMessage: 'Aucune donnée disponible',
    attr: {
      class: 'ng2-smart'
    },
  };
  settingsOCCTable= {
    class: 'table',
    pager: {
      display: true,
      perPage: this.elementPerPage,
    },
    actions: false,
    //hideSubHeader: true,
    columns: {
      customerName: {
        title: 'Client',
      },
      typeOperation: {
        title: "Type d'operation",
      },
      montant: {
        title: 'Montant',
      },
      description: {
        title: 'Description',
      },
    },
    noDataMessage: 'Aucune donnée disponible',
    attr: {
      class: 'ng2-smart'
    },
  };
  settingsOCETable= {
    class: 'table',
    pager: {
      display: true,
      perPage: this.elementPerPage,
    },
    actions: false,
    //hideSubHeader: true,
    columns: {
      numeroOperation: {
        title: 'N°',
      },
      typeOperation: {
        title: "Type d'operation",
      },
      montant: {
        title: 'Montant',
      },
      description: {
        title: 'Description',
      },
    },
    noDataMessage: 'Aucune donnée disponible',
    attr: {
      class: 'ng2-smart'
    },
  };
  settingsBMTable= {
    class: 'table',
    pager: {
      display: true,
      perPage: this.elementPerPage,
    },
    actions: false,
    //hideSubHeader: true,
    columns: {
      reservoirName: {
        title: 'Reservoir',
      },
      qteReel: {
        title: "Quantite réel",
      },
      qtethr: {
        title: 'Quantite theorique',
      },
      ecart: {
        title: 'Ecart',
      },
    },
    noDataMessage: 'Aucune donnée disponible',
    attr: {
      class: 'ng2-smart'
    },
  };
  settingsCTable= {
    pager: {
      display: true,
      perPage: this.elementPerPage,
    },
    actions: false,
    //hideSubHeader: true,
    columns: {
      date: {
        title: 'Date',
        class: 'custom-column'
      },
      pompisteName: {
        title: "Pompiste",
      },
      rendu: {
        title: 'Rendu en DH',
      },
      arendu: {
        title: 'A Rendu en DH',
      },
      rest: {
        title: 'Reste',
      },
    },
    noDataMessage: 'Aucune donnée disponible',
    attr: {
      class: 'ng2-smart'
    },
  };


  generatePDF(fiche:FicheVenteResponse | undefined) {
    if(!fiche)
      return;
    const doc = this.getDocument(fiche);
    pdfMake.createPdf(doc).open();
  }

  getDocument(fiche:FicheVenteResponse | undefined) {
    if(!fiche)
      return
    this.serviceApplication.getAllData().subscribe(data=>{
      this.const=data
    })
    return {
      header:
        [
          {
            style: 'header',
            columns:
              [
                {
                  text: this.const.nom,
                  alignment: 'center',
                  fontSize: 20,
                  bold: true,

                },
              ]
          },
        ],

      content: [
        {
          text: 'Fiche de vente journalierre du:'+ fiche.date,
          alignment: 'center',
          fontSize: 10,
          bold: true,
          margin: [0,15,0,15] as Margins,

        },
        {
          text: '-Sortie pompes',
          bold: true,
          fontSize: 12,
          alignement: 'justify' as Alignment,
        },
        this.getSP(fiche.sortiePompes),
        {},
        {
          text: '-Vente carburant direct et Vente Huile et filtre direct',
          bold: true,
          fontSize: 12,
          alignement: 'justify' as Alignment,
        },
        {
          alignment: 'justify',
          columns:
            [
              {
                ul:
                  [
                    this.getVDC(fiche.venteCarburantDirects),
                  ]
              },
              {
                ul:
                  [
                    this.getVDH(fiche.venteHuilePompistes),
                  ]
              },
            ],
        },
        {
          text: '-Bilan en matiere et avance employe',
          bold: true,
          fontSize: 12,
          alignement: 'justify' as Alignment,
        },
        {
          alignment: 'justify',
          columns:
            [
              {
                ul:
                  [
                    this.getBM(fiche.bilanEnMatieres),
                  ]
              },
              {
                ul:
                  [
                    this.getAV(fiche.operationCompteEmployes),
                  ]
              },
            ],
        },
        {
          text: '-Operation service',
          bold: true,
          fontSize: 12,
          alignement: 'justify' as Alignment,
        },
        this.getOS(fiche.operationServices),
        {},
        {
          text: '-Mouvement Compte Client',
          bold: true,
          fontSize: 12,
          alignement: 'justify' as Alignment,
        },
        this.getOC(fiche.operationComptes),
        {},
        {
          text: '-Caisse pomiste',
          bold: true,
          fontSize: 12,
          alignement: 'justify' as Alignment,
        },
        this.getCP(fiche.caisses),
        {
          text:"\n\n\n\n"
        },
        {
          text: '-Les ventes en chiffres',
          bold: true,
          fontSize: 12,
          alignement: 'justify' as Alignment,
        },
        this.getdetailCarb(fiche),
        {},
      ],
      styles: {
        header: {
          fontSize: 15,
          bold: true,
          margin: [0, 10, 0, 0]
        },
        subheader: {
          fontSize: 16,
          bold: true,
          margin: [0, 10, 0, 5]
        },
        tableExample: {
          margin: [0, 15, 0, 15]
        },
        tableHeader: {
          bold: true,
          fontSize: 13,
          color: 'black'
        }
      },
      defaultStyle: {
        // alignment: 'justify'
      }
    }
  }

  getCP(items: CaissForFicheVenteResponse[]) {
    return {
      style: 'tableExample',
      table:
        {
          widths: ['auto', 'auto', 'auto', 'auto', 'auto'],
          body: [
            [
              {text: 'Date', style: 'tableHeader'},
              {text: 'Pompiste', style: 'tableHeader'},
              {text: 'Rendu', style: 'tableHeader'},
              {text: 'A rendre', style: 'tableHeader'},
              {text: 'Reste', style: 'tableHeader'},
            ],
            ...items.map(sp => {
              return [sp.date, sp.pompisteName+" "+sp.pompisteName, sp.rendu, sp.arendu, sp.rest]
            })
          ]
        }
    };
  }

  getVDC(items: VenteCarburantDirectForFicheVenteResponse[]) {
    return {
      style: 'tableExample',
      table:
        {
          widths: ['auto', 'auto', 'auto', 'auto'],
          body: [
            [
              {text: 'Date', style: 'tableHeader'},
              {text: 'Commande', style: 'tableHeader'},
              {text: 'Client', style: 'tableHeader'},
              {text: 'Monatant', style: 'tableHeader'},
            ],
            ...items.map(VDH => {
              return [VDH.date,VDH.commande,VDH.customerName,VDH.montant]
            })
          ]
        }
    };
  }
  getVDH(items: VenteHuilePompisteForFicheVenteResponse[]) {
    return {
      style: 'tableExample',
      table:
        {
          widths: ['auto', 'auto', 'auto', 'auto'],
          body: [
            [
              {text: 'Employee', style: 'tableHeader'},
              {text: 'Produit', style: 'tableHeader'},
              {text: 'Quantite', style: 'tableHeader'},
              {text: 'Monatant', style: 'tableHeader'},
            ],
            ...items.map(VDH => {
              return [VDH.pompisteName,VDH.productName,VDH.qte,VDH.montant]
            })
          ]
        }
    };
  }

  getSP(items: SortiePompeForFicheVenteResponse[]) {
    return {
      style: 'tableExample',
      table:
        {
          widths: ['auto', 'auto', 'auto', 'auto', 'auto', 'auto'],
          body: [
            [
              {text: 'Pompiste', style: 'tableHeader'},
              {text: 'Pompe', style: 'tableHeader'},
              {text: 'Ancien Indice', style: 'tableHeader'},
              {text: 'Nouveau Indice', style: 'tableHeader'},
              {text: 'Quantire en L', style: 'tableHeader'},
              {text: 'Total en DH', style: 'tableHeader'}
            ],
            ...items.map(sp => {
              return [sp.pompisteName, sp.pompeName, sp.lastIndex, sp.currentIndex, sp.totalVenduL, sp.totalVenduDh]
            })
          ]
        }
    };
  }

  getBM(items:BilanEnMatiereForFicheVenteResponse[])
  {
    return {
      style: 'tableExample',
      table:
        {
          widths: ['auto', 'auto', 'auto', 'auto'],
          body: [
            [
              {text: 'Reservoir', style: 'tableHeader'},
              {text: 'QTE reel', style: 'tableHeader'},
              {text: 'QTE theorique', style: 'tableHeader'},
              {text: 'ecart', style: 'tableHeader'},
            ],
            ...items.map(sp => {
              return [sp.reservoirName, sp.qteReel, sp.qtethr, sp.ecart]
            })
          ]
        }
    };
  }

  getAV(items:OperationCompteEmployeForFicheVenteResponse[])
  {
    return {
      style: 'tableExample',
      table:
        {
          widths: ['auto', 'auto', 'auto','auto'],
          body: [
            [
              {text: 'employe', style: 'tableHeader'},
              {text: 'type', style: 'tableHeader'},
              {text: 'montant', style: 'tableHeader'},
              {text: 'description', style: 'tableHeader'},
            ],
            ...items.map(sp => {
              return [sp.numeroOperation, sp.typeOperation,sp.montant, sp.description]
            })
          ]
        }
    };
  }

  getOC(items:OperationCompteForFicheVenteResponse[])
  {
    return{
      style: 'tableExample',
      table:
        {
          widths: ['*', '*', '*','*'],
          body: [
            [
              {text: 'Client', style: 'tableHeader'},
              {text: 'operation', style: 'tableHeader'},
              {text: 'montant', style: 'tableHeader'},
              {text: 'description', style: 'tableHeader'},
            ],
            ...items.map(sp => {
              return [sp.customerName,sp.typeOperation,sp.montant,sp.description]
            })
          ]
        }
    }
  }
  getOS(items:OperationServiceForFicheVenteResponse[])
  {
    return{
      style: 'tableExample',
      table:
        {
          widths: ['*', '*', '*'],
          body: [
            [
              {text: 'Client', style: 'tableHeader'},
              {text: 'operateur', style: 'tableHeader'},
              {text: 'montant', style: 'tableHeader'},
            ],
            ...items.map(sp => {
              return [sp.customerName,sp.operateurName,sp.montant]
            })
          ]
        }
    }
  }
  getdetailCarb(fiche:FicheVenteResponse)
  {
    return {
      alignment: 'justify',
      margin: [5,5,5,5] as Margins,
      columns: [
        {
          ul: [
            'Especes: ' + fiche.venteCarburantDetails.totalCarburantVenduEspeces,
            'Carte_Guichet: '+fiche.venteCarburantDetails.totalCarburantVenduCarte_Guichet,
            'Carte_Fidelite: '+fiche.venteCarburantDetails.totalCarburantVenduCarte_Fidelite,
            'Vingnette: '+fiche.venteCarburantDetails.totalCarburantVenduVingnette,
            'Cheque: '+fiche.venteCarburantDetails.totalCarburantVenduVingnette,
            'Client_En_Compte: '+fiche.venteCarburantDetails.totalCarburantVenduClientEnCompte,
          ]
        },
        {
          ul: [
            'Especes: ' + fiche.venteOperationServiceDetails.totalOperationServiceVenduEspeces,
            'Carte_Guichet: '+fiche.venteOperationServiceDetails.totalOperationServiceVenduCarte_Guichet,
            'Carte_Fidelite: '+fiche.venteOperationServiceDetails.totalOperationServiceVenduCarte_Fidelite,
            'Vingnette: '+fiche.venteOperationServiceDetails.totalOperationServiceVenduVingnette,
            'Cheque: '+fiche.venteOperationServiceDetails.totalOperationServiceVenduCheque,
            'ClientEnCompte: '+fiche.venteOperationServiceDetails.totalOperationServiceVenduClientEnCompte,
          ]
        },
        {
          ul: [
            'Especes: ' + fiche.venteHuileDetails.totalHuileVenduEspeces,
            'Carte_Guichet: '+fiche.venteHuileDetails.totalHuileVenduCarte_Guichet,
            'Carte_Fidelite: '+fiche.venteHuileDetails.totalHuileVenduCarte_Fidelite,
            'Vingnette: '+fiche.venteHuileDetails.totalHuileVenduVingnette,
            'Cheque: '+fiche.venteHuileDetails.totalHuileVenduCheque,
            'ClientEnCompte: '+fiche.venteHuileDetails.totalHuileVenduClientEnCompte,
          ]
        }
      ]
    }
  }

}
