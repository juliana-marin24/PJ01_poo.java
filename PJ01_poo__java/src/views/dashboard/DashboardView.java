
package views.dashboard;
import java.util.Scanner;
public class DashboardView {
     private int menu;
    private Scanner sc = new Scanner(System.in);
    public DashboardView() {
     do{
         ///Este código sirve para mostrar y controlar el menú principal (Dashboard) en consola, donde el usuario puede elegir entre 
//gestionar roles, gestionar usuarios o cerrar sesión
//Paquete: views.dashboard → pertenece a la parte de vistas del patrón MVC.

         System.out.println("----------------------------------");
         System.out.println("------------DASHORBOARD-----------");
         System.out.println("----------------------------------");
         System.out.println("1.Gestion De Roles");
         System.out.println("2.Gestion De Usuarios");
         System.out.println("----------------------------------");
         System.out.println("----Seleccione una opcion : ");
         menu = sc.nextInt();
         System.out.println("-----------------------------------");
     switch (menu) { 
         ////Clase: DashboardView → representa la interfaz de usuario del panel principal.

     case 1:
         System.out.println("\n|-------------------------------------------------------------------|"); 
         System.out.println("|------------------------ GESTIÓN DE ROLES -------------------------|"); 
         System.out.println("|-------------------------------------------------------------------|");
         break; 
     case 2: 
         System.out.println("\n|-------------------------------------------------------------------|"); 
         System.out.println("|---------------------- GESTIÓN DE USUARIOS ------------------------|"); 
         System.out.println("|-------------------------------------------------------------------|"); 
         break; 
     case 0:
         System.out.println("|----- ¡Sesión Cerrada! ..."); System.out.println("|-------------------------------------------------------------------|"); 
         break; 
     default: 
         System.out.println("|----- ¡Opción No Válida!"); 
         System.out.println("|-------------------------------------------------------------------|"); 
         } 
      } while (menu!= 0 );
}
}
//Constructor: al crear un DashboardView, automáticamente aparece un menú interactivo en consola con opciones:

//Gestión de Roles, Gestión de Usuarios y Cerrar sesión  



