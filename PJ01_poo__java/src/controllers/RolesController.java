
package controllers;
//Indica que esta clase pertenece al paquete routes.
import views.modules.roles.RolesView;
//Importa la clase RolesController, que es un controlador encargado de manejar la vista de roles.

public class RolesController {
    private RolesView rolesView;
    public RolesController(){
        rolesView = new RolesView();
    }    
    //sirve para gestionar e inicializar la vista de roles (RolesView) dentro de la aplicación.
}
    

