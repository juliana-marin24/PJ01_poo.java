
package controllers;
//esta clase pertenece al paquete controllers
import views.modules.users.users.UsersView;
//esta importando el paqute de la vista del modelo del usuario
public class UserController {
    private UsersView userView;
    //el usuario es el  unico que puede ver el mensaje privado o datos 
    public UserController(){
        userView = new UsersView();
    }
    //sirve para controlar e inicializar la vista de usuarios (UsersView)<
}
