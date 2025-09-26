import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { AnuenciaConsultaComponent } from './anuencia-consulta.component';

describe('AnuenciaConsultaComponent', () => {
  let component: AnuenciaConsultaComponent;
  let fixture: ComponentFixture<AnuenciaConsultaComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ AnuenciaConsultaComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(AnuenciaConsultaComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
