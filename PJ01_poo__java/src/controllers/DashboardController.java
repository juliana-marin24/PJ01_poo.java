
package controllers;
//esta clase pertenece al paquete controllers.
import views.dashboard.DashboardView;
//Importa la clase DashboardView, que está en el paquete views.dashboard.
//Esa clase representa la vista de un “dashboard”
public class DashboardController {
    
    private DashboardView dashboardView;
    public DashboardController(){
    dashboardView = new DashboardView();
    //El private es un atributo privado llamado dashboard
//Cuando se crea un objeto DashboardController, automáticamente:Se inicializa (new) la vista DashboardView.
//Es decir, el controlador crea y gestiona la vista del dashboard
    }
}