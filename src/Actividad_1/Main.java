package Actividad_1;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Main {
    public static void main(String[] args) throws Exception {

        Class<?> clazz = Class.forName("Actividad_1.Persona");
        Constructor<?>[] constructors = clazz.getConstructors();
        System.out.println("\nConstructores:");
        for (Constructor<?> constructor : constructors) {
            System.out.println(" " + constructor.getName());
        }
        Object instance = clazz.getConstructor().newInstance();
        Field nombreF = clazz.getDeclaredField("nombre");
        nombreF.setAccessible(true);
        nombreF.set(instance, "luis");
        Method mostrarInfo = clazz.getMethod("mostrarInformacion");
        mostrarInfo.invoke(instance);

        Method SaludarM = clazz.getMethod("saludar");
        SaludarM.setAccessible(false);
    }
}

