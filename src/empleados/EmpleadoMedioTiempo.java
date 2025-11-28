package empleados;

import calculadoras.CalculadoraSalario;

/**
 * Clase que representa un empleado de medio tiempo.
 * 
 * <p><b>Principio SOLID aplicado: LSP (Liskov Substitution Principle)</b></p>
 * <p>Esta clase puede ser sustituida por su clase padre (Empleado) en cualquier 
 * contexto sin alterar el comportamiento del programa. Mantiene el contrato 
 * establecido por la clase abstracta Empleado.</p>
 * 
 * <p><b>Principio SOLID aplicado: SRP (Single Responsibility Principle)</b></p>
 * <p>Esta clase tiene una única responsabilidad: representar un empleado de 
 * medio tiempo con sus horas trabajadas y valor por hora.</p>
 * 
 * @author Sistema de Gestión de Empleados
 * @version 1.0
 */
public class EmpleadoMedioTiempo extends Empleado {
    
    private int horasTrabajadas;
    private double valorHora;
    
    /**
     * Constructor de EmpleadoMedioTiempo.
     * 
     * @param nombre Nombre del empleado
     * @param id Identificador único del empleado
     * @param horasTrabajadas Número de horas trabajadas
     * @param valorHora Valor por hora trabajada
     * @param calculadoraSalario Calculadora específica para medio tiempo
     */
    public EmpleadoMedioTiempo(String nombre, String id, int horasTrabajadas, 
                               double valorHora, CalculadoraSalario calculadoraSalario) {
        super(nombre, id, calculadoraSalario);
        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }
    
    /**
     * Obtiene las horas trabajadas.
     * 
     * @return Número de horas trabajadas
     */
    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }
    
    /**
     * Obtiene el valor por hora.
     * 
     * @return Valor por hora trabajada
     */
    public double getValorHora() {
        return valorHora;
    }
    
    /**
     * Obtiene información detallada del empleado de medio tiempo.
     * 
     * @return String con información del empleado
     */
    @Override
    public String obtenerInformacion() {
        return String.format("Empleado Medio Tiempo - ID: %s, Nombre: %s, Horas: %d, Valor/Hora: $%.2f", 
                           id, nombre, horasTrabajadas, valorHora);
    }
}

