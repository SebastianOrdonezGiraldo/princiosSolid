package calculadoras;

import empleados.Empleado;
import empleados.EmpleadoMedioTiempo;

/**
 * Implementación de CalculadoraSalario para empleados de medio tiempo.
 * 
 * <p><b>Principio SOLID aplicado: SRP (Single Responsibility Principle)</b></p>
 * <p>Esta clase tiene una única responsabilidad: calcular el salario de un 
 * empleado de medio tiempo basándose en las horas trabajadas y el valor por hora.</p>
 * 
 * <p><b>Principio SOLID aplicado: OCP (Open/Closed Principle)</b></p>
 * <p>Esta es una implementación concreta que puede ser agregada al sistema 
 * sin modificar código existente. Nuevas calculadoras pueden ser agregadas 
 * implementando la interfaz CalculadoraSalario.</p>
 * 
 * @author Sistema de Gestión de Empleados
 * @version 1.0
 */
public class CalculadoraMedioTiempo implements CalculadoraSalario {
    
    /**
     * Calcula el salario de un empleado de medio tiempo.
     * Retorna el resultado de multiplicar horas trabajadas por valor por hora.
     * 
     * @param empleado El empleado cuyo salario se va a calcular
     * @return El salario calculado (horasTrabajadas * valorHora)
     * @throws IllegalArgumentException Si el empleado no es de tipo EmpleadoMedioTiempo
     */
    @Override
    public double calcular(Empleado empleado) {
        if (empleado instanceof EmpleadoMedioTiempo) {
            EmpleadoMedioTiempo emp = (EmpleadoMedioTiempo) empleado;
            return emp.getHorasTrabajadas() * emp.getValorHora();
        }
        throw new IllegalArgumentException("El empleado debe ser de tipo EmpleadoMedioTiempo");
    }
}

