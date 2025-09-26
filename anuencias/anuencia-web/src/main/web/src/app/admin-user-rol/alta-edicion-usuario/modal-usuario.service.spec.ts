import { TestBed } from '@angular/core/testing';

import { ModalUsuarioService } from './modal-usuario.service';

describe('ModalUsuarioService', () => {
  beforeEach(() => TestBed.configureTestingModule({}));

  it('should be created', () => {
    const service: ModalUsuarioService = TestBed.get(ModalUsuarioService);
    expect(service).toBeTruthy();
  });
});
