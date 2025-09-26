import { TestBed } from '@angular/core/testing';

import { ModalAltaEdicionTipoObservacionService } from './modal-alta-edicion-tipo-observacion.service';

describe('ModalAltaEdicionTipoObservacionService', () => {
  beforeEach(() => TestBed.configureTestingModule({}));

  it('should be created', () => {
    const service: ModalAltaEdicionTipoObservacionService = TestBed.get(ModalAltaEdicionTipoObservacionService);
    expect(service).toBeTruthy();
  });
});
