package Actividad_1;

import java.lang.reflect.Field;

public class Persona {
   private String nombre;
   private int edad;

   public Persona(int edad, String nombre) {
      this.edad = edad;
      this.nombre = nombre;
   }

   public Persona() {
   }

   public String saludar() {
      return "Hola";
   }
   public void mostrarInformacion() {
      System.out.println("nombre: " + this.nombre + ", edad: " + this.edad);
   }
}
