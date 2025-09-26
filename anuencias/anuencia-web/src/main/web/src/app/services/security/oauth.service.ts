import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import {Config} from '../../config/config';

@Injectable({providedIn: 'root'})
export class OauthService {

  constructor(private http: HttpClient){}

  login(username: String, password: String) {

    //console.log(`Usuario: ${username}, Password: ${password}`);

    let authorization = 'Basic ' + btoa(username + ':' + password);

    const param = new HttpParams()
      .set('username', username.toString())
      .set('password', password.toString())
      .set('grant_type','password');

    const header: HttpHeaders = new HttpHeaders({
  			'Content-Type':'application/x-www-form-urlencoded'
  			, 'Authorization': authorization
  		});

    return this.http.post<any>(`${Config.API_ENDPOINT}/oauth/token`, param, { headers: header });
  }

  logout () {
    let authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');
    const header: HttpHeaders = new HttpHeaders({
        'Authorization': authorization
  		});
    const param = new HttpParams();
    return this.http.get<any>(`${Config.API_ENDPOINT}/api/logout`, { headers: header });
  }

  isUserValid(): Boolean {
    let authorization = sessionStorage.getItem('token_type') + ' ' + sessionStorage.getItem('access_token');
    const header: HttpHeaders = new HttpHeaders({
        'Content-Type': 'application/json'
  			, 'Authorization': authorization
  		});
    this.http.get<any>(`${Config.API_ENDPOINT}/api/home/index`, { headers: header })
      .subscribe(data => {
      }, error => {
         //console.error(error.status);
        // console.error(error.error);
        // console.error(error.error_description);
      });
    return (sessionStorage['token_type'] != undefined && sessionStorage['access_token'] != undefined);
  }
}
