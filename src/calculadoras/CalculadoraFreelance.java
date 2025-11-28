package calculadoras;

import empleados.Empleado;
import empleados.EmpleadoFreelance;

/**
 * Implementación de CalculadoraSalario para empleados freelance.
 * 
 * <p><b>Principio SOLID aplicado: SRP (Single Responsibility Principle)</b></p>
 * <p>Esta clase tiene una única responsabilidad: calcular el salario de un 
 * empleado freelance basándose en los proyectos completados y el valor por proyecto.</p>
 * 
 * <p><b>Principio SOLID aplicado: OCP (Open/Closed Principle)</b></p>
 * <p>Esta es una implementación concreta que puede ser agregada al sistema 
 * sin modificar código existente. Nuevas calculadoras pueden ser agregadas 
 * implementando la interfaz CalculadoraSalario.</p>
 * 
 * @author Sistema de Gestión de Empleados
 * @version 1.0
 */
public class CalculadoraFreelance implements CalculadoraSalario {
    
    /**
     * Calcula el salario de un empleado freelance.
     * Retorna el resultado de multiplicar proyectos completados por valor por proyecto.
     * 
     * @param empleado El empleado cuyo salario se va a calcular
     * @return El salario calculado (proyectosCompletados * valorPorProyecto)
     * @throws IllegalArgumentException Si el empleado no es de tipo EmpleadoFreelance
     */
    @Override
    public double calcular(Empleado empleado) {
        if (empleado instanceof EmpleadoFreelance) {
            EmpleadoFreelance emp = (EmpleadoFreelance) empleado;
            return emp.getProyectosCompletados() * emp.getValorPorProyecto();
        }
        throw new IllegalArgumentException("El empleado debe ser de tipo EmpleadoFreelance");
    }
}

