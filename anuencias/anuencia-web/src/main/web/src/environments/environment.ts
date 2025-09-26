// This file can be replaced during build by using the `fileReplacements` array.
// `ng build --prod` replaces `environment.ts` with `environment.prod.ts`.
// The list of file replacements can be found in `angular.json`.

export const environment = {
  production: false,
  username: process.env.USERNAME,
  recaptcha: {
    siteKey: '6Le9ix8kAAAAAAGor2rgaDuX08wcrCcx75kLxrkH',//10.2.5.99,anuenciastecnicas,localhost
    //siteKey: '6LeLtJ4lAAAAAB69H9MXlJ3sBKsNovW4K2-yXwkV'//localhost

    //selene
    //6LdLJpslAAAAAB0T7b7o7Q79gfmBN1nBTOQo1lmz//10.2.5.99,anuenciastecnicas
    //luis
    //6LeLtJ4lAAAAAB69H9MXlJ3sBKsNovW4K2-yXwkV//localhost
    //tabasco.dgtic
    //6Le9ix8kAAAAAAGor2rgaDuX08wcrCcx75kLxrkH//10.2.5.99,anuenciastecnicas
  },
};

/*
 * For easier debugging in development mode, you can import the following file
 * to ignore zone related error stack frames such as `zone.run`, `zoneDelegate.invokeTask`.
 *
 * This import should be commented out in production mode because it will have a negative impact
 * on performance if an error is thrown.
 */
// import 'zone.js/dist/zone-error';  // Included with Angular CLI.
