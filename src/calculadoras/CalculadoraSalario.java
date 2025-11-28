package calculadoras;

import empleados.Empleado;

/**
 * Interfaz que define el contrato para calcular el salario de un empleado.
 * 
 * <p><b>Principio SOLID aplicado: DIP (Dependency Inversion Principle)</b></p>
 * <p>Esta interfaz es la abstracción de alto nivel que permite que las clases 
 * dependan de abstracciones en lugar de implementaciones concretas. Las clases 
 * de empleados dependen de esta interfaz, no de implementaciones específicas.</p>
 * 
 * <p><b>Principio SOLID aplicado: OCP (Open/Closed Principle)</b></p>
 * <p>Nuevas estrategias de cálculo pueden ser agregadas implementando esta 
 * interfaz sin modificar el código existente. El sistema está abierto para 
 * extensión pero cerrado para modificación.</p>
 * 
 * @author Sistema de Gestión de Empleados
 * @version 1.0
 */
public interface CalculadoraSalario {
    
    /**
     * Calcula el salario de un empleado según la estrategia específica.
     * 
     * @param empleado El empleado cuyo salario se va a calcular
     * @return El salario calculado
     */
    double calcular(Empleado empleado);
}

