export interface EmployeeDTO {
  id: number
  nom: string
  prenom: string
  salary: number
}
export interface PompisteDTO {
  id: number
  nom: string
  prenom: string
  salary: number
}
export interface OperateurDTO
{
  id: number
  nom: string
  prenom: string
  salary: number
}

export interface SearchEmployee {
  nom: string
  prenom: string
  salary: number
}


export interface EmployeePagination{
  content:[EmployeeDTO],
  totalPages:number,
  totalElements:number,
  size:number,
  number:number,
  first:boolean,
  last:boolean
}

export interface OperationEmployeAccount{

}


export interface DebitCreditEmployeReq {
  montant:number;
  description:string;
  compteId:number;
}
