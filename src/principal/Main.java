package principal;

import empleados.Empleado;
import empleados.EmpleadoTiempoCompleto;
import empleados.EmpleadoMedioTiempo;
import empleados.EmpleadoFreelance;
import calculadoras.CalculadoraSalario;
import calculadoras.CalculadoraTiempoCompleto;
import calculadoras.CalculadoraMedioTiempo;
import calculadoras.CalculadoraFreelance;
import gestor.GestorEmpleados;
import util.ConsolaLogger;
import util.Constantes;
import java.util.Scanner;

/**
 * Clase principal que demuestra el uso del Sistema de Gestión de Empleados.
 * 
 * <p>Este programa permite al usuario ingresar datos de diferentes tipos de empleados,
 * inyecta las calculadoras de salario apropiadas, los registra en el gestor
 * y muestra la lista completa con sus salarios calculados.</p>
 * 
 * <p><b>Demostración de principios SOLID:</b></p>
 * <ul>
 *   <li><b>SRP:</b> Cada clase tiene una única responsabilidad</li>
 *   <li><b>OCP:</b> Se pueden agregar nuevos tipos sin modificar código existente</li>
 *   <li><b>LSP:</b> Todos los empleados son sustituibles por la clase padre</li>
 *   <li><b>ISP:</b> Interfaces opcionales para funcionalidades adicionales</li>
 *   <li><b>DIP:</b> Dependencia de abstracciones (CalculadoraSalario) no de implementaciones</li>
 * </ul>
 * 
 * @author Sistema de Gestión de Empleados
 * @version 1.0
 */
public class Main {
    
    private static Scanner scanner = new Scanner(System.in);
    private static GestorEmpleados gestor = new GestorEmpleados();
    
    public static void main(String[] args) {
        mostrarEncabezado();
        
        // Crear instancias de calculadoras (inyección de dependencias)
        CalculadoraSalario calcTiempoCompleto = new CalculadoraTiempoCompleto();
        CalculadoraSalario calcMedioTiempo = new CalculadoraMedioTiempo();
        CalculadoraSalario calcFreelance = new CalculadoraFreelance();
        
        boolean continuar = true;
        
        while (continuar) {
            mostrarMenu();
            int opcion = leerEntero("Seleccione una opción: ");
            
            switch (opcion) {
                case 1:
                    registrarEmpleadoTiempoCompleto(calcTiempoCompleto);
                    break;
                case 2:
                    registrarEmpleadoMedioTiempo(calcMedioTiempo);
                    break;
                case 3:
                    registrarEmpleadoFreelance(calcFreelance);
                    break;
                case 4:
                    gestor.listar();
                    break;
                case 5:
                    continuar = false;
                    ConsolaLogger.imprimir(Constantes.MENSAJE_DESPEDIDA);
                    break;
                default:
                    ConsolaLogger.imprimir(Constantes.MENSAJE_OPCION_INVALIDA);
            }
            
            if (continuar && opcion >= 1 && opcion <= 3) {
                ConsolaLogger.imprimir(Constantes.MENSAJE_PRESIONAR_ENTER);
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    /**
     * Muestra el encabezado del sistema.
     */
    private static void mostrarEncabezado() {
        ConsolaLogger.imprimir(Constantes.SEPARADOR);
        ConsolaLogger.imprimir(Constantes.TITULO_SISTEMA);
        ConsolaLogger.imprimir(Constantes.SUBTITULO_SISTEMA);
        ConsolaLogger.imprimir(Constantes.SEPARADOR);
        ConsolaLogger.imprimirLineaVacia();
    }
    
    /**
     * Muestra el menú principal del sistema.
     */
    private static void mostrarMenu() {
        ConsolaLogger.imprimir("\n" + Constantes.SEPARADOR);
        ConsolaLogger.imprimir(Constantes.TITULO_MENU);
        ConsolaLogger.imprimir(Constantes.SEPARADOR);
        ConsolaLogger.imprimir("1. Registrar Empleado Tiempo Completo");
        ConsolaLogger.imprimir("2. Registrar Empleado Medio Tiempo");
        ConsolaLogger.imprimir("3. Registrar Empleado Freelance");
        ConsolaLogger.imprimir("4. Listar Todos los Empleados");
        ConsolaLogger.imprimir("5. Salir");
        ConsolaLogger.imprimir(Constantes.SEPARADOR);
    }
    
    /**
     * Registra un empleado de tiempo completo solicitando los datos al usuario.
     * 
     * @param calculadora Calculadora de salario para tiempo completo
     */
    private static void registrarEmpleadoTiempoCompleto(CalculadoraSalario calculadora) {
        ConsolaLogger.imprimir(Constantes.ENCABEZADO_TIEMPO_COMPLETO);
        
        String nombre = leerTexto("Ingrese el nombre del empleado: ");
        String id = leerTexto("Ingrese el ID del empleado: ");
        double salarioBase = leerDouble("Ingrese el salario base: ");
        
        Empleado empleado = new EmpleadoTiempoCompleto(nombre, id, salarioBase, calculadora);
        gestor.registrarEmpleado(empleado);
        
        ConsolaLogger.imprimir(Constantes.REGISTRO_EXITOSO_TIEMPO_COMPLETO);
    }
    
    /**
     * Registra un empleado de medio tiempo solicitando los datos al usuario.
     * 
     * @param calculadora Calculadora de salario para medio tiempo
     */
    private static void registrarEmpleadoMedioTiempo(CalculadoraSalario calculadora) {
        ConsolaLogger.imprimir(Constantes.ENCABEZADO_MEDIO_TIEMPO);
        
        String nombre = leerTexto("Ingrese el nombre del empleado: ");
        String id = leerTexto("Ingrese el ID del empleado: ");
        int horasTrabajadas = leerEntero("Ingrese las horas trabajadas: ");
        double valorHora = leerDouble("Ingrese el valor por hora: ");
        
        Empleado empleado = new EmpleadoMedioTiempo(nombre, id, horasTrabajadas, valorHora, calculadora);
        gestor.registrarEmpleado(empleado);
        
        ConsolaLogger.imprimir(Constantes.REGISTRO_EXITOSO_MEDIO_TIEMPO);
    }
    
    /**
     * Registra un empleado freelance solicitando los datos al usuario.
     * 
     * @param calculadora Calculadora de salario para freelance
     */
    private static void registrarEmpleadoFreelance(CalculadoraSalario calculadora) {
        ConsolaLogger.imprimir(Constantes.ENCABEZADO_FREELANCE);
        
        String nombre = leerTexto("Ingrese el nombre del empleado: ");
        String id = leerTexto("Ingrese el ID del empleado: ");
        int proyectosCompletados = leerEntero("Ingrese el número de proyectos completados: ");
        double valorPorProyecto = leerDouble("Ingrese el valor por proyecto: ");
        
        Empleado empleado = new EmpleadoFreelance(nombre, id, proyectosCompletados, valorPorProyecto, calculadora);
        gestor.registrarEmpleado(empleado);
        
        ConsolaLogger.imprimir(Constantes.REGISTRO_EXITOSO_FREELANCE);
    }
    
    /**
     * Lee un texto desde la consola.
     * 
     * @param mensaje Mensaje a mostrar al usuario
     * @return Texto ingresado por el usuario
     */
    private static String leerTexto(String mensaje) {
        ConsolaLogger.imprimirSinSalto(mensaje);
        return scanner.nextLine().trim();
    }
    
    /**
     * Lee un número entero desde la consola con validación.
     * 
     * @param mensaje Mensaje a mostrar al usuario
     * @return Número entero ingresado por el usuario
     */
    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                ConsolaLogger.imprimirSinSalto(mensaje);
                int valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                ConsolaLogger.imprimir(Constantes.ERROR_NUMERO_ENTERO);
            }
        }
    }
    
    /**
     * Lee un número decimal desde la consola con validación.
     * 
     * @param mensaje Mensaje a mostrar al usuario
     * @return Número decimal ingresado por el usuario
     */
    private static double leerDouble(String mensaje) {
        while (true) {
            try {
                ConsolaLogger.imprimirSinSalto(mensaje);
                double valor = Double.parseDouble(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                ConsolaLogger.imprimir(Constantes.ERROR_NUMERO);
            }
        }
    }
}

