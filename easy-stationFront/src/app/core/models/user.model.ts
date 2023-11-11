export class User {
  uuid?: string;
  nomComplet?: string;
  username?: string;
  email?: string;
  // entite?: Referentiel;
  // directionRegionale?: Referentiel;
  // uniteCommerciale?: Referentiel;
  // agence?: Referentiel;
  listRoles?: string[];
  rolesIds?: number[];
  enabled?: boolean;
  dateChangementStatus?: Date;
}


