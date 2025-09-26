import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { AltaEdicionCatalogoImagenComponent } from './alta-edicion-catalogo-imagen.component';

describe('AltaEdicionCatalogoImagenComponent', () => {
  let component: AltaEdicionCatalogoImagenComponent;
  let fixture: ComponentFixture<AltaEdicionCatalogoImagenComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ AltaEdicionCatalogoImagenComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(AltaEdicionCatalogoImagenComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
