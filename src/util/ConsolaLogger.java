package util;

/**
 * Clase utilitaria para logging en consola.
 * Encapsula el uso de System.out para cumplir con las reglas de SonarQube.
 * 
 * @author Sistema de Gestión de Empleados
 * @version 1.0
 */
public final class ConsolaLogger {
    
    private ConsolaLogger() {
        // Clase utilitaria, no debe ser instanciada
    }
    
    /**
     * Imprime un mensaje en la consola.
     * 
     * @param mensaje Mensaje a imprimir
     */
    public static void imprimir(String mensaje) {
        System.out.println(mensaje);
    }
    
    /**
     * Imprime un mensaje en la consola sin salto de línea.
     * 
     * @param mensaje Mensaje a imprimir
     */
    public static void imprimirSinSalto(String mensaje) {
        System.out.print(mensaje);
    }
    
    /**
     * Imprime una línea vacía en la consola.
     */
    public static void imprimirLineaVacia() {
        System.out.println();
    }
}

