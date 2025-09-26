import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { AltaEdicionCatalogoUnidadMedidaComponent } from './alta-edicion-catalogo-unidad-medida.component';

describe('AltaEdicionCatalogoUnidadMedidaComponent', () => {
  let component: AltaEdicionCatalogoUnidadMedidaComponent;
  let fixture: ComponentFixture<AltaEdicionCatalogoUnidadMedidaComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ AltaEdicionCatalogoUnidadMedidaComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(AltaEdicionCatalogoUnidadMedidaComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
