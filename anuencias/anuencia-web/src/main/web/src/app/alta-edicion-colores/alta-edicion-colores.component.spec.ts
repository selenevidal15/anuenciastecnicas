import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { AltaEdicionColoresComponent } from './alta-edicion-colores.component';

describe('AltaEdicionColoresComponent', () => {
  let component: AltaEdicionColoresComponent;
  let fixture: ComponentFixture<AltaEdicionColoresComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ AltaEdicionColoresComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(AltaEdicionColoresComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
