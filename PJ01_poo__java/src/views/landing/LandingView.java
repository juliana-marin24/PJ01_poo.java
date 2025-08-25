
package views.landing;
import java.util.Scanner;
public class LandingView {
   
private int menu;
private Scanner sc = new Scanner(System.in); 

public LandingView(){
    
     do{
         ////Este código sirve para mostrar la pantalla inicial (Landing) de la aplicación en consola, donde el usuario puede elegir entre iniciar sesión, registrarse o salir.
//Paquete: views.landing → pertenece a la capa de vistas en la arquitectura MVC.

         System.out.println("------------------------------------");  
         System.out.println("------------Empresa-----------------");
         System.out.println("------------------------------------");
         System.out.println(" 1. Iniciar Sesion");
         System.out.println(" 2. Registrarse");
         System.out.println(" 0. Salir");
         System.out.println("------------------------------------");
         System.out.println("--------Seleccione una opcion-------");
         menu = sc.nextInt();
         System.out.println("------------------------------------");
         //Atributos:menu → almacena la opción que el usuario selecciona.

//Scanner sc → permite leer datos desde el teclado.

//Constructor LandingView():Al instanciar esta clase, se muestra un menú interactivo en consola con 3 opciones:

//Iniciar Sesión, Registrarse,Salir
         switch (menu){
             ////Clase: LandingView → representa la pantalla de inicio o bienvenida de la aplicación.

            case 1:
                System.out.println("----------------------------------");
                System.out.println("----------INICIAR SESION----------");
                System.out.println("----------------------------------");
                break;
            case 2:
                System.out.println("----------------------------------");
                System.out.println("----------REGISTRARSE-------------");
                System.out.println("----------------------------------");
                break;
            case 0:
                System.out.println("----------HASTA PRONTO!..---------");
                System.out.println("----------------------------------");
                break;
            default:
                System.out.println("---------!Opcion No Validad1!-----");
                System.out.println("----------------------------------");
         }
         //Este opcion se usa cuando ingresa un numero que no esta en el menu//
         
    }  while (menu!=0);
  }
}

