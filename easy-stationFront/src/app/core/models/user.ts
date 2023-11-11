export class AppUserLogin{
  username:string;
  roles:string[];

  constructor(username: string,roles: string[]) {
    this.username = username;
    this.roles = roles;
  }
}

export class AppUser {
  id:number;
  username:string;
  password:string
  actived:string;


  constructor(id: number, username: string, password: string, actived: string) {
    this.id = id;
    this.username = username;
    this.password = password;
    this.actived = actived;
  }
}

export class AppRole {
  id:number;
  roleName:string;


  constructor(id: number, roleName: string) {
    this.id = id;
    this.roleName = roleName;
  }
}
export interface jwtAuth {
  refresh_token: string;
  acces_token: string;
}
export class loginRequest
{
  username:string;
  password:string;

  constructor(username: string, password: string) {
    this.username = username;
    this.password = password;
  }
}

export class UserForm{
  username:string;
  password:string;
  confirmedPassword:string;
  roleId:number


  constructor(username: string, password: string, confirmedPassword: string, roleId: number) {
    this.username = username;
    this.password = password;
    this.confirmedPassword = confirmedPassword;
    this.roleId = roleId;
  }
}

export class ChangementMDPReq{
  userName:string
  ancMdp:string
  nmdp:string
  cnmpd:string


  constructor(userName: string, ancMdp: string, nmdp: string, cnmpd: string) {
    this.userName = userName;
    this.ancMdp = ancMdp;
    this.nmdp = nmdp;
    this.cnmpd = cnmpd;
  }
}
