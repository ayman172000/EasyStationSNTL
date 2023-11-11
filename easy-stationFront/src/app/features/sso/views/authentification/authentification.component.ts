import { Component, OnInit } from '@angular/core';
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {loginRequest} from "../../../../core/models/user";
import {AuthenticationService} from "../../../../core/services/authentication.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {Router} from "@angular/router";

@Component({
  selector: 'app-authentification',
  templateUrl: './authentification.component.html',
  styleUrls: ['./authentification.component.css']
})
export class AuthentificationComponent implements OnInit {

  loginForm!:FormGroup;
  findRefreshToken!: boolean;
  constructor(private formBuilder:FormBuilder,
              private service:AuthenticationService,
              private utilsService:UtilsService,
              private router:Router) { }

  ngOnInit(): void {
    this.findRefreshToken = true
    if (this.service.isAuthenticated()) {
      this.router.navigateByUrl("easy-station/home")
    } else if(this.findRefreshToken==true){
      this.service.getTokenByRefreshToken()
      this.findRefreshToken = false
    }
    this.loginForm = this.formBuilder.group({
      username: ['', Validators.required],
      password: ['', [Validators.required, Validators.min(4)]]
    })
  }

  login() {
    let username = this.loginForm.controls['username'].value;
    let password = this.loginForm.controls['password'].value;
    let request=new loginRequest(username,password)
    this.service.login(request).subscribe({
      next:data=>{
        this.service.authenticate(data)
      },
      error:err=>{
        this.utilsService.displayError("compte, username ou mot de passe invalid !!!","Ereur")
      }
    })
  }
}
