import { TestBed } from '@angular/core/testing';

import { ModalAltaEdicionUnidadMedidaService } from './modal-alta-edicion-unidad-medida.service';

describe('ModalAltaEdicionUnidadMedidaService', () => {
  beforeEach(() => TestBed.configureTestingModule({}));

  it('should be created', () => {
    const service: ModalAltaEdicionUnidadMedidaService = TestBed.get(ModalAltaEdicionUnidadMedidaService);
    expect(service).toBeTruthy();
  });
});
