import { NgModule } from "@angular/core"
import { RouterModule, type Routes } from "@angular/router"
import { DashboardComponent } from "./components/dashboard/dashboard.component"
import { LibroListComponent } from "./components/libro-list/libro-list.component"
import { PrestamoListComponent } from "./components/prestamo-list/prestamo-list.component"

const routes: Routes = [
  { path: "", redirectTo: "/dashboard", pathMatch: "full" },
  { path: "dashboard", component: DashboardComponent },
  { path: "libros", component: LibroListComponent },
  { path: "prestamos", component: PrestamoListComponent },
  { path: "**", redirectTo: "/dashboard" },
]

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule],
})
export class AppRoutingModule {}
