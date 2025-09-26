import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CatalogoColoresComponent } from './catalogo-colores.component';

describe('CatalogoColoresComponent', () => {
  let component: CatalogoColoresComponent;
  let fixture: ComponentFixture<CatalogoColoresComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CatalogoColoresComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CatalogoColoresComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
