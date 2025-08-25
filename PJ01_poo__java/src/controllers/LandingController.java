
package controllers;
//Está en el paquete controllers.
import views.landing.LandingView;
//mporta la clase LandingView, que corresponde a la interfaz de inicio (landing).
public class LandingController { 
    
    private LandingView landingView;
    //significa que un codigo privado que  puede controlar 
  // el controlador 
    public LandingController(){
      landingView = new LandingView();
      //sirve para controlar e inicializar la vista de inicio (LandingView) dentro del proyecto.

    }
}

