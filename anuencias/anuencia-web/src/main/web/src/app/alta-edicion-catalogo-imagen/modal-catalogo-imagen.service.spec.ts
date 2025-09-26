import { TestBed } from '@angular/core/testing';

import { ModalCatalogoImagenService } from './modal-catalogo-imagen.service';

describe('ModalCatalogoImagenService', () => {
  beforeEach(() => TestBed.configureTestingModule({}));

  it('should be created', () => {
    const service: ModalCatalogoImagenService = TestBed.get(ModalCatalogoImagenService);
    expect(service).toBeTruthy();
  });
});
