import { Injectable } from '@angular/core';
import { HttpEvent, HttpHandler, HttpInterceptor, HttpRequest } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable()
export class HeaderInterceptor implements HttpInterceptor {

intercept(req: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
    if (req.headers.has('accounts-tabasco')) {
      return next.handle(req);
    } else {
      const tokenType = sessionStorage.getItem('token_type');
      const accessToken = sessionStorage.getItem('access_token');
      //const token = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');

      if (accessToken != null) {
        const headers = req.clone({
          headers: req.headers.set('Authorization', `${tokenType} ${accessToken}`)
        });
        return next.handle(headers);
      }
      //else{
        return next.handle(req);
      //}
    }
  }

}
