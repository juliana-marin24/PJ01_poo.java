
package views.modules.roles;
import java.util.Scanner;
public class RolesView {
    private int menu;
    private Scanner sc = new Scanner(System.in);
    public RolesView(){
        do{
            //Paquete: views.modules.roles Indica que esta clase pertenece al módulo de vistas encargado de la gestión de roles.Clase RolesView:
//Representa la interfaz de usuario en consola para trabajar con roles dentro de la aplicación.Menú interactivo:
//Muestra opciones que el usuario puede elegir:Registrar un nuevo rol. Listar los roles existentes. Actualizar un rol. Eliminar un rol.

         
         System.out.println("----------------------------------");
         System.out.println("------------Gestion De Roles-----------");
         System.out.println("----------------------------------");
         System.out.println("1.Registrar Rol");
         System.out.println("2.Listar Roles");
         System.out.println("3. Actualizr Rol");
         System.out.println("4. Eliminar Rol");
         System.out.println("0. Cerrar Sesion");
         System.out.println("----------------------------------");
         System.out.println("----Seleccione una opcion : ");
         System.out.println("-----------------------------------");
         menu = sc.nextInt();
         System.out.println("----------------------------------------");
         
         switch (menu) { 
     case 1:
         System.out.println("\n|-------------------------------------------------------------------|"); 
         System.out.println("|------------------------ Registrar Rol -------------------------|"); 
         System.out.println("|-------------------------------------------------------------------|");
         break; 
     case 2: 
         System.out.println("\n|-------------------------------------------------------------------|"); 
         System.out.println("|---------------------- Listar Roles ------------------------|"); 
         System.out.println("|-------------------------------------------------------------------|"); 
         break; 
    case 3: 
         System.out.println("\n|-------------------------------------------------------------------|"); 
         System.out.println("|---------------------- Actualizar Rol ------------------------|"); 
         System.out.println("|-------------------------------------------------------------------|"); 
         break; 
    case 4: 
         System.out.println("\n|-------------------------------------------------------------------|"); 
         System.out.println("|---------------------- Eliminar Rol ------------------------|"); 
         System.out.println("|-------------------------------------------------------------------|"); 
         break; 
         ///Cerrar sesión / salir. Entrada de datos:Usa Scanner para leer lo que el usuario selecciona desde el teclado.

     case 0:
         System.out.println("|----- ¡Sesión Cerrada! ..."); 
         System.out.println("|-------------------------------------------------------------------|"); 
         break; 
     default: 
         System.out.println("|----- ¡Opción No Válida!"); 
         System.out.println("|-------------------------------------------------------------------|"); 
         } 
      } while (menu!= 0 );   
          
        }
//Ejecución continua:El do...while mantiene el menú activo hasta que el usuario ingrese 0.Respuestas del sistema:Dependiendo de la opción elegida, imprime un mensaje en consola simulando la acción correspondiente.
   //Este código sirve para mostrar y gestionar el menú de Roles en consola, permitiendo al usuario elegir entre registrar, listar, actualizar o eliminar roles. Se mantiene en ejecución hasta que el usuario decida salir.
}
