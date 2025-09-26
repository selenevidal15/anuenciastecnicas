import {Injectable} from '@angular/core';

@Injectable({
    providedIn: 'root'
})
export class PrintReportService {
    PDF_WINDOW_OPTS = 'location=0,menubar=0,toolbar=0,status=0,titlebar=0,height=650,width=650,resizable=0';

    constructor() {
    }

    browser(base64: any): void {
        const byteCharacters = atob(base64);
        const byteNumbers = new Array(byteCharacters.length);
        for (var i = 0; i < byteCharacters.length; i++) {
            byteNumbers[i] = byteCharacters.charCodeAt(i);
        }
        // tslint:disable-next-line:prefer-const
        var byteArray = new Uint8Array(byteNumbers);
        // tslint:disable-next-line:prefer-const
        var file = new Blob([byteArray], {type: 'application/pdf;base64'});
        // tslint:disable-next-line:prefer-const
        var fileURL = URL.createObjectURL(file);

        window.open(fileURL, undefined, this.PDF_WINDOW_OPTS);
		    window.onclose = this.cerrarModal;
    }

	cerrarModal() {
      console.log('cerrando modal...');
    }
}
