import { Component, OnInit } from '@angular/core';
import {StockDepotService} from "../../services/stock-depot.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {ActivatedRoute} from "@angular/router";
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {Product, Stock} from "../../../../core/models/inventaire.model";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {CrudProduitsServicesComponent} from "../../components/crud-produits-services/crud-produits-services.component";
import {ObjectPagination} from "../../../../_shared/shared/models";
const pdfMake = require('pdfmake/build/pdfmake.js');
import * as pdfFonts from 'pdfmake/build/vfs_fonts';
import {ApplicationServiceService} from "../../../Parametre/services/application-service.service";
import {applicationConst} from "../../../../core/models/parametre";
import {Alignment} from "pdfmake/interfaces";
(<any>pdfMake).vfs = pdfFonts.pdfMake.vfs;

@Component({
  selector: 'easy-station-stock',
  templateUrl: './stock.component.html',
  styleUrls: ['./stock.component.scss']
})
export class StockComponent implements OnInit {
  data$!: Observable<AppDataState<ObjectPagination<Stock>>>
  readonly DataStateEnum = DataStateEnum;
  readonly view=ViewMode
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = false;
  sortValue: string = "nom";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  keyword:string=""
  const!: applicationConst;
  stock!: Stock[];
  constructor(private service:StockDepotService,private utilsService:UtilsService,
              private route:ActivatedRoute,private fb:FormBuilder,private windowService: NbWindowService,
              private serviceApplication:ApplicationServiceService) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.searchPompe()
  }

  searchPompe() {
    this.data$ = this.service.getStockByDepot(Number(this.route.snapshot.params['id'])
      ,this.pageNumber
      ,this.elementPerPage
      ,this.keyword,
      this.sortDirection ? "ASC":"DESC"
      ,this.sortValue,
      ).pipe(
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

  sortBy(value: string) {
    if (this.sortValue == value.toString()) {
      this.sortDirection = !this.sortDirection;
    } else {
      this.sortDirection = true;
      this.sortValue = value;
    }
    this.searchPompe();
  }

  toTotalPages(i: number) {
    return new Array(i);
  }

  onElementPerPageChange(event: string) {
    this.elementPerPage = +event;
    this.pageNumber = 0;
    this.searchPompe();

  }

  onPageNumberChange(event: number) {
    this.pageNumber = event;
    this.searchPompe()
  }

  onSearch() {
    this.searchFormGroup.valueChanges.pipe(
      debounceTime(1000)).subscribe(() => {
        this.searchPompe();
      }
    );  }

  initSearchForm() {
    this.searchFormGroup = this.fb.group({
      nom: this.fb.control(""),
      ref: this.fb.control(""),
      cout: this.fb.control(""),
      prix: this.fb.control(""),
    });
    this.onSearch();
  }

  add(event: Event) {
    event.stopPropagation()
    this.openWindows(ViewMode.ADD)
  }

  getDetails(product: Product) {
    this.openWindows(ViewMode.DETAILS,product)
  }

  edit(product: Product) {
    this.openWindows(ViewMode.UPDATE,product)
  }

  delete(produit: Product) {
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(ConfirmDeleteComponent, {
      hasBackdrop:false,
      closeOnEsc:false,
      buttons:buttonsConfig,
      closeOnBackdropClick:false,
    },);
  }

  openWindows(mode:ViewMode,produit?:Product){
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(CrudProduitsServicesComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      context: {
        viewMode: mode,
        produit:produit
      },
    },);
  }

  genererPDF() {
    const doc=this.getDocument();
    pdfMake.createPdf(doc).open();
  }

  private getDocument() {
    this.service.getStockByDepot(Number(this.route.snapshot.params['id'])
      ,this.pageNumber
      ,1000
      ,this.keyword,
      this.sortDirection ? "ASC":"DESC"
      ,this.sortValue,
    ).subscribe(data=>{
      this.stock=data.content
    })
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
          {
            columns:
              [
                {
                  text: 'Fiche de Stock',
                  alignment: 'center',
                  fontSize: 15,
                  bold: true,

                },
              ]
          },
        ],
      footer:
        [
          {
            fontSize: 8,
            margin:[0,-12,0,0],
            columns:
              [
                {text: 'Siege Social:'+this.const.siege, alignment: 'center'},
              ],
          },
          {
            fontSize: 8,
            columns:
              [
                {
                  text: 'RC N°:'+this.const.rc+' - PATENTE N°:'+this.const.patente+' - CNSS N°:'+this.const.cnss+' IF N°:'+this.const.identifinatFiscal+' ICE N°:'+this.const.ice,
                  alignment: 'center'
                },
              ],
          },
          {
            fontSize: 8,
            columns:
              [
                {
                  text: 'COMPTE BANCAIRE N°:'+this.const.compteBancaire,
                  alignment: 'center'
                },
              ],
          },
          {
            fontSize: 8,
            columns:
              [
                {text: 'TEL/FAX '+this.const.fixe+' MOBILE '+this.const.telephone, alignment: 'center'},
              ],
          },
        ],
      content: [
        {
          text: '-Etat du stock',
          bold: true,
          fontSize: 12,
          alignement: 'justify' as Alignment,
        },
        this.getProduct(this.stock),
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

  private getProduct(data: Stock[]) {
    return {
      style: 'tableExample',
      table:
        {
          widths: ['*', '*', '*'],
          body: [
            [
              {text: 'Designation', style: 'tableHeader'},
              {text: 'Cout', style: 'tableHeader'},
              {text: 'Quantite', style: 'tableHeader'},
            ],
            ...data.map(p => {
              return [p.product.nom,p.product.cout,p.quantite]
            })
          ]
        }
    };

  }
}
