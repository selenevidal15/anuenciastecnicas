import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import {Config} from '../config/config';

@Injectable({
  providedIn: 'root'
})
export class LoginService {
  logged: boolean;

  constructor(private http: HttpClient) { }

  validateLogin(username: String, password: String): Observable<any> {
    let authorization = 'Basic ' + btoa(username + ':' + password);

    const header: HttpHeaders = new HttpHeaders({
      'Authorization': authorization
    });

    return this.http.get<any>(Config.API_ENDPOINT + 'home/login', { headers: header })
      .pipe(
        catchError(this.handleError)
      );
  }

  handleError(error) {
    let errorMessage = '';
    if (error.error instanceof ErrorEvent) {
      // client-side error
      errorMessage = `Error: ${error.error.message}`;
    } else {
      // server-side error
      errorMessage = `Error Code: ${error.status}\nMessage: ${error.message}`;
    }
    return throwError(errorMessage);
  };

  isLogged(log: boolean): void {
    this.logged = log;
  }
}
