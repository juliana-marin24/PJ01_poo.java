
package routes;
//la clase esta en el paquete de routes
import controllers.RolesController;
//esta importando  la clase roles 
public class RouterController {
    private RolesController rolesController;
    // esto indica que nadie puede ver el codigo de la carpeta
    public RouterController(){
        rolesController = new RolesController();
        
    }
}//El RouterController sirve para conectar 
//y gestionar controladores, facilitando la organización de la navegación de la aplicación.

