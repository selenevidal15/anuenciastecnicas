import { TestBed } from '@angular/core/testing';

import { ModalAltaEdicionColoresService } from './modal-alta-edicion-colores.service';

describe('ModalAltaEdicionColoresService', () => {
  beforeEach(() => TestBed.configureTestingModule({}));

  it('should be created', () => {
    const service: ModalAltaEdicionColoresService = TestBed.get(ModalAltaEdicionColoresService);
    expect(service).toBeTruthy();
  });
});
