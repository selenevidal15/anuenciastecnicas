import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { AltaEdicionTipoObservacionComponent } from './alta-edicion-tipo-observacion.component';

describe('AltaEdicionTipoObservacionComponent', () => {
  let component: AltaEdicionTipoObservacionComponent;
  let fixture: ComponentFixture<AltaEdicionTipoObservacionComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ AltaEdicionTipoObservacionComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(AltaEdicionTipoObservacionComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
