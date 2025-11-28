package gestor;

import empleados.Empleado;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase responsable de gestionar la colección de empleados.
 * 
 * <p><b>Principio SOLID aplicado: SRP (Single Responsibility Principle)</b></p>
 * <p>Esta clase tiene una única responsabilidad: gestionar (registrar y listar) 
 * los empleados del sistema. No se encarga de calcular salarios, ni de crear 
 * empleados, ni de ninguna otra funcionalidad.</p>
 * 
 * <p><b>Principio SOLID aplicado: OCP (Open/Closed Principle)</b></p>
 * <p>Esta clase trabaja con la abstracción Empleado, por lo que puede manejar 
 * cualquier tipo de empleado (actual o futuro) sin necesidad de modificación. 
 * Nuevos tipos de empleados pueden ser agregados sin cambiar esta clase.</p>
 * 
 * @author Sistema de Gestión de Empleados
 * @version 1.0
 */
public class GestorEmpleados {
    
    private List<Empleado> empleados;
    
    /**
     * Constructor del GestorEmpleados.
     * Inicializa la lista de empleados.
     */
    public GestorEmpleados() {
        this.empleados = new ArrayList<>();
    }
    
    /**
     * Registra un nuevo empleado en el sistema.
     * 
     * @param empleado El empleado a registrar
     * @throws IllegalArgumentException Si el empleado es null
     */
    public void registrarEmpleado(Empleado empleado) {
        if (empleado == null) {
            throw new IllegalArgumentException("El empleado no puede ser null");
        }
        empleados.add(empleado);
    }
    
    /**
     * Lista todos los empleados registrados con su información y salario calculado.
     * Muestra la información de cada empleado y su salario calculado.
     */
    public void listar() {
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados en el sistema.");
            return;
        }
        
        System.out.println("==========================================");
        System.out.println("     LISTADO DE EMPLEADOS");
        System.out.println("==========================================");
        System.out.println();
        
        for (int i = 0; i < empleados.size(); i++) {
            Empleado emp = empleados.get(i);
            System.out.println("Empleado #" + (i + 1));
            System.out.println(emp.obtenerInformacion());
            System.out.println("Salario Calculado: $" + String.format("%.2f", emp.calcularSalario()));
            System.out.println("------------------------------------------");
        }
        
        System.out.println("Total de empleados: " + empleados.size());
        System.out.println("==========================================");
    }
    
    /**
     * Obtiene la lista de empleados registrados.
     * 
     * @return Lista de empleados
     */
    public List<Empleado> getEmpleados() {
        return new ArrayList<>(empleados); // Retorna una copia para proteger la lista interna
    }
    
    /**
     * Obtiene el número total de empleados registrados.
     * 
     * @return Cantidad de empleados
     */
    public int obtenerCantidadEmpleados() {
        return empleados.size();
    }
}

