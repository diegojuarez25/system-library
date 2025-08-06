import { NgModule } from "@angular/core"
import { BrowserModule } from "@angular/platform-browser"
import { HttpClientModule } from "@angular/common/http"
import { FormsModule, ReactiveFormsModule } from "@angular/forms"

import { AppRoutingModule } from "./app-routing.module"
import { AppComponent } from "./app.component"
import { LibroListComponent } from "./components/libro-list/libro-list.component"
import { PrestamoListComponent } from "./components/prestamo-list/prestamo-list.component"
import { NavbarComponent } from "./components/navbar/navbar.component"
import { DashboardComponent } from "./components/dashboard/dashboard.component"

@NgModule({
  declarations: [AppComponent, LibroListComponent, PrestamoListComponent, NavbarComponent, DashboardComponent],
  imports: [BrowserModule, AppRoutingModule, HttpClientModule, FormsModule, ReactiveFormsModule],
  providers: [],
  bootstrap: [AppComponent],
})
export class AppModule {}
