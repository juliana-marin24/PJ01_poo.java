
package views.modules.users.users;
////El atributo Scanner sc es el encargado de capturar la entrada por teclado, permitiendo al usuario interactuar

import java.util.Scanner;
public class UsersView {
    private int menu;
    private Scanner sc = new Scanner(System.in);
    public UsersView(){
        do{
            
         System.out.println("----------------------------------");
         System.out.println("------------Gestion De Usuarios-----------");
         System.out.println("----------------------------------");
         System.out.println("1.Registrar Usuario");
         System.out.println("2.Listar Usuarios");
         System.out.println("3. Actualizr Usuario");
         System.out.println("4. Eliminar Usuario");
         System.out.println("0. Cerrar Sesion");
         System.out.println("----------------------------------");
         System.out.println("----Seleccione una opcion : ");
         System.out.println("-----------------------------------");
         menu = sc.nextInt();
         System.out.println("----------------------------------------");
         
         switch (menu) { 
             ////El código define la clase UsersView, que forma parte de la capa de vistas en una aplicación basada en el patrón de diseño MVC (Modelo – Vista – Controlador). Su principal función es mostrar en consola un menú interactivo para la gestión de usuarios dentro del sistema.
//Cuando se crea un objeto de esta clase, automáticamente se ejecuta su constructor, el cual contiene un ciclo do...while que mantiene activo el menú hasta que el usuario decida cerrar sesión ingresando la opción 0.
     case 1:
         System.out.println("\n|-------------------------------------------------------------------|"); 
         System.out.println("|------------------------ Registrar Usuario -------------------------|"); 
         System.out.println("|-------------------------------------------------------------------|");
         break; 
         ////Listar Usuarios → Simula la acción de mostrar en pantalla todos los usuarios registrados en el sistema.Actualizar Usuario → Representa la acción de modificar los datos de un usuario existente.

     case 2: 
         System.out.println("\n|-------------------------------------------------------------------|"); 
         System.out.println("|---------------------- Listar Usuario  ------------------------|"); 
         System.out.println("|-------------------------------------------------------------------|"); 
         break; 
    case 3: 
         System.out.println("\n|-------------------------------------------------------------------|"); 
         System.out.println("|---------------------- Actualizar Usuario ------------------------|"); 
         System.out.println("|-------------------------------------------------------------------|"); 
         break; 
         ////Eliminar Usuario → Da la opción de borrar un usuario del sistema. Cerrar Sesión → Finaliza la ejecución del menú y cierra la interacción.

    case 4: 
         System.out.println("\n|-------------------------------------------------------------------|"); 
         System.out.println("|---------------------- Eliminar Usuario ------------------------|"); 
         System.out.println("|-------------------------------------------------------------------|"); 
         break; 
     case 0:
         System.out.println("|----- ¡Sesión Cerrada! ..."); System.out.println("|-------------------------------------------------------------------|"); 
         break; 
     default: 
         System.out.println("|----- ¡Opción No Válida!"); 
         System.out.println("|-------------------------------------------------------------------|"); 
         } ////Cada opción seleccionada es evaluada mediante un switch, que imprime mensajes en consola representando la acción correspondiente. Aunque en este ejemplo no se realizan operaciones reales sobre una base de datos o archivos, el menú funciona como una interfaz de usuario en consola, simulando las funcionalidades principales de un sistema de gestión de usuarios.

      } while (menu!= 0 );
        ////El menú de opciones que despliega la clase que Permite iniciar el proceso de creación de un nuevo usuario.

}
}
          




    
    

