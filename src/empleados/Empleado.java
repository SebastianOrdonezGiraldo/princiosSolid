package empleados;

import calculadoras.CalculadoraSalario;

/**
 * Clase abstracta que representa un empleado en el sistema.
 * 
 * <p><b>Principio SOLID aplicado: DIP (Dependency Inversion Principle)</b></p>
 * <p>Esta clase depende de la abstracción CalculadoraSalario (interfaz) 
 * en lugar de depender de implementaciones concretas. Esto permite que 
 * diferentes tipos de empleados utilicen diferentes estrategias de cálculo 
 * sin acoplar la clase Empleado a implementaciones específicas.</p>
 * 
 * <p><b>Principio SOLID aplicado: OCP (Open/Closed Principle)</b></p>
 * <p>La clase está diseñada para ser extendida (abierta para extensión) 
 * pero cerrada para modificación. Nuevos tipos de empleados pueden crearse 
 * extendiendo esta clase sin necesidad de modificar el código existente.</p>
 * 
 * @author Sistema de Gestión de Empleados
 * @version 1.0
 */
public abstract class Empleado {
    
    protected String nombre;
    protected String id;
    protected CalculadoraSalario calculadoraSalario;
    
    /**
     * Constructor de la clase Empleado.
     * 
     * @param nombre Nombre del empleado
     * @param id Identificador único del empleado
     * @param calculadoraSalario Calculadora de salario (inyección de dependencia)
     */
    public Empleado(String nombre, String id, CalculadoraSalario calculadoraSalario) {
        this.nombre = nombre;
        this.id = id;
        this.calculadoraSalario = calculadoraSalario;
    }
    
    /**
     * Calcula el salario del empleado utilizando la calculadora inyectada.
     * 
     * @return El salario calculado según la estrategia específica
     */
    public double calcularSalario() {
        return calculadoraSalario.calcular(this);
    }
    
    /**
     * Obtiene el nombre del empleado.
     * 
     * @return Nombre del empleado
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Obtiene el ID del empleado.
     * 
     * @return ID del empleado
     */
    public String getId() {
        return id;
    }
    
    /**
     * Obtiene información básica del empleado.
     * 
     * @return String con información del empleado
     */
    public abstract String obtenerInformacion();
}

