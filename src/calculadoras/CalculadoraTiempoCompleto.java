package calculadoras;

import empleados.Empleado;
import empleados.EmpleadoTiempoCompleto;

/**
 * Implementación de CalculadoraSalario para empleados de tiempo completo.
 * 
 * <p><b>Principio SOLID aplicado: SRP (Single Responsibility Principle)</b></p>
 * <p>Esta clase tiene una única responsabilidad: calcular el salario de un 
 * empleado de tiempo completo basándose en su salario base fijo.</p>
 * 
 * <p><b>Principio SOLID aplicado: OCP (Open/Closed Principle)</b></p>
 * <p>Esta es una implementación concreta que puede ser agregada al sistema 
 * sin modificar código existente. Nuevas calculadoras pueden ser agregadas 
 * implementando la interfaz CalculadoraSalario.</p>
 * 
 * @author Sistema de Gestión de Empleados
 * @version 1.0
 */
public class CalculadoraTiempoCompleto implements CalculadoraSalario {
    
    /**
     * Calcula el salario de un empleado de tiempo completo.
     * Retorna el salario base fijo del empleado.
     * 
     * @param empleado El empleado cuyo salario se va a calcular
     * @return El salario base del empleado
     * @throws ClassCastException Si el empleado no es de tipo EmpleadoTiempoCompleto
     */
    @Override
    public double calcular(Empleado empleado) {
        if (empleado instanceof EmpleadoTiempoCompleto) {
            EmpleadoTiempoCompleto emp = (EmpleadoTiempoCompleto) empleado;
            return emp.getSalarioBase();
        }
        throw new IllegalArgumentException("El empleado debe ser de tipo EmpleadoTiempoCompleto");
    }
}

