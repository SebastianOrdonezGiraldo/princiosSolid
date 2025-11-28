package empleados;

import calculadoras.CalculadoraSalario;

/**
 * Clase que representa un empleado freelance.
 * 
 * <p><b>Principio SOLID aplicado: LSP (Liskov Substitution Principle)</b></p>
 * <p>Esta clase puede ser sustituida por su clase padre (Empleado) en cualquier 
 * contexto sin alterar el comportamiento del programa. Mantiene el contrato 
 * establecido por la clase abstracta Empleado.</p>
 * 
 * <p><b>Principio SOLID aplicado: SRP (Single Responsibility Principle)</b></p>
 * <p>Esta clase tiene una única responsabilidad: representar un empleado 
 * freelance con sus proyectos completados y valor por proyecto.</p>
 * 
 * @author Sistema de Gestión de Empleados
 * @version 1.0
 */
public class EmpleadoFreelance extends Empleado {
    
    private int proyectosCompletados;
    private double valorPorProyecto;
    
    /**
     * Constructor de EmpleadoFreelance.
     * 
     * @param nombre Nombre del empleado
     * @param id Identificador único del empleado
     * @param proyectosCompletados Número de proyectos completados
     * @param valorPorProyecto Valor por cada proyecto completado
     * @param calculadoraSalario Calculadora específica para freelance
     */
    public EmpleadoFreelance(String nombre, String id, int proyectosCompletados, 
                             double valorPorProyecto, CalculadoraSalario calculadoraSalario) {
        super(nombre, id, calculadoraSalario);
        this.proyectosCompletados = proyectosCompletados;
        this.valorPorProyecto = valorPorProyecto;
    }
    
    /**
     * Obtiene el número de proyectos completados.
     * 
     * @return Número de proyectos completados
     */
    public int getProyectosCompletados() {
        return proyectosCompletados;
    }
    
    /**
     * Obtiene el valor por proyecto.
     * 
     * @return Valor por cada proyecto completado
     */
    public double getValorPorProyecto() {
        return valorPorProyecto;
    }
    
    /**
     * Obtiene información detallada del empleado freelance.
     * 
     * @return String con información del empleado
     */
    @Override
    public String obtenerInformacion() {
        return String.format("Empleado Freelance - ID: %s, Nombre: %s, Proyectos: %d, Valor/Proyecto: $%.2f", 
                           id, nombre, proyectosCompletados, valorPorProyecto);
    }
}

