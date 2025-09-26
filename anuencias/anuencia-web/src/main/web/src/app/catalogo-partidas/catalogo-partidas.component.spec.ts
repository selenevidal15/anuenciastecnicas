import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CatalogoPartidasComponent } from './catalogo-partidas.component';

describe('CatalogoPartidasComponent', () => {
  let component: CatalogoPartidasComponent;
  let fixture: ComponentFixture<CatalogoPartidasComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CatalogoPartidasComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CatalogoPartidasComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
