import { Injectable } from '@angular/core';
import { HttpInterceptor, HttpRequest, HttpHandler, HttpEvent, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Router } from '@angular/router';

@Injectable({providedIn: 'root'})
export class OauthInterceptorService implements HttpInterceptor {
  constructor(private router: Router) {}

  intercept(req: HttpRequest<any>, next: HttpHandler):Observable<HttpEvent<any>>{
    return next.handle(req).pipe(
      catchError((error: HttpErrorResponse)=> {
        if(error.status === 401){
          sessionStorage.removeItem('token_type');
          sessionStorage.removeItem('access_token');
          sessionStorage.removeItem('user');
		      localStorage.removeItem('certificate');
          localStorage.removeItem('certificate_name');
          this.router.navigateByUrl('/login');
        }
        return throwError(error);
      })
    );
  }
}
