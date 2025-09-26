import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { TipoObservacionComponent } from './tipo-observacion.component';

describe('TipoObservacionComponent', () => {
  let component: TipoObservacionComponent;
  let fixture: ComponentFixture<TipoObservacionComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ TipoObservacionComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(TipoObservacionComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
