import {Injectable} from '@angular/core';
import {Router, CanActivate, ActivatedRouteSnapshot, RouterStateSnapshot} from '@angular/router';
import {OauthService} from './oauth.service';

@Injectable()
export class OauthGuardService implements CanActivate {
  constructor(private router: Router, private oauthService: OauthService){}

  canActivate(route: ActivatedRouteSnapshot, state: RouterStateSnapshot) {
    const sessionValid = this.oauthService.isUserValid();
    if(sessionValid){
      return true;
    }

    sessionStorage.removeItem('token_type');
    sessionStorage.removeItem('access_token');
    sessionStorage.removeItem('user');

    this.router.navigate(['/login'], {queryParams: {returnUrl: state.url}});
    return false;
  }
}
