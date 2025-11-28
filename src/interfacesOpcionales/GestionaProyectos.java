package interfacesOpcionales;

/**
 * Interfaz opcional para empleados que gestionan proyectos.
 * 
 * <p><b>Principio SOLID aplicado: ISP (Interface Segregation Principle)</b></p>
 * <p>Esta interfaz está segregada y es opcional. Solo los empleados que realmente 
 * necesitan gestionar proyectos implementarán esta interfaz. No se fuerza a todos 
 * los empleados a implementar métodos que no necesitan, evitando así interfaces 
 * "gordas" o "contaminadas" con métodos innecesarios.</p>
 * 
 * <p>Esta interfaz permite que solo los empleados que gestionan proyectos 
 * implementen estos métodos, manteniendo la separación de responsabilidades 
 * y evitando que las clases implementen métodos que no utilizan.</p>
 * 
 * @author Sistema de Gestión de Empleados
 * @version 1.0
 */
public interface GestionaProyectos {
    
    /**
     * Asigna un proyecto al empleado.
     * 
     * @param nombreProyecto Nombre del proyecto a asignar
     */
    void asignarProyecto(String nombreProyecto);
    
    /**
     * Obtiene la lista de proyectos gestionados por el empleado.
     * 
     * @return Array de nombres de proyectos gestionados
     */
    String[] obtenerProyectosGestionados();
    
    /**
     * Obtiene el número de proyectos gestionados.
     * 
     * @return Cantidad de proyectos gestionados
     */
    int obtenerCantidadProyectos();
}

