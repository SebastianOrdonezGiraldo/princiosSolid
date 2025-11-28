package empleados;

import calculadoras.CalculadoraSalario;

/**
 * Clase que representa un empleado de tiempo completo.
 * 
 * <p><b>Principio SOLID aplicado: LSP (Liskov Substitution Principle)</b></p>
 * <p>Esta clase puede ser sustituida por su clase padre (Empleado) en cualquier 
 * contexto sin alterar el comportamiento del programa. Mantiene el contrato 
 * establecido por la clase abstracta Empleado.</p>
 * 
 * <p><b>Principio SOLID aplicado: SRP (Single Responsibility Principle)</b></p>
 * <p>Esta clase tiene una única responsabilidad: representar un empleado de 
 * tiempo completo con su salario base específico.</p>
 * 
 * @author Sistema de Gestión de Empleados
 * @version 1.0
 */
public class EmpleadoTiempoCompleto extends Empleado {
    
    private double salarioBase;
    
    /**
     * Constructor de EmpleadoTiempoCompleto.
     * 
     * @param nombre Nombre del empleado
     * @param id Identificador único del empleado
     * @param salarioBase Salario base mensual del empleado
     * @param calculadoraSalario Calculadora específica para tiempo completo
     */
    public EmpleadoTiempoCompleto(String nombre, String id, double salarioBase, 
                                   CalculadoraSalario calculadoraSalario) {
        super(nombre, id, calculadoraSalario);
        this.salarioBase = salarioBase;
    }
    
    /**
     * Obtiene el salario base del empleado.
     * 
     * @return Salario base mensual
     */
    public double getSalarioBase() {
        return salarioBase;
    }
    
    /**
     * Obtiene información detallada del empleado de tiempo completo.
     * 
     * @return String con información del empleado
     */
    @Override
    public String obtenerInformacion() {
        return String.format("Empleado Tiempo Completo - ID: %s, Nombre: %s, Salario Base: $%.2f", 
                           id, nombre, salarioBase);
    }
}

