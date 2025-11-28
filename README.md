# Sistema de Gestión de Empleados - Principios SOLID

Este proyecto implementa un **Sistema de Gestión de Empleados** en Java aplicando estrictamente los **cinco principios SOLID**.

## 📁 Estructura del Proyecto

```
princiosSolid/
├── src/
│   ├── empleados/
│   │   ├── Empleado.java (clase abstracta)
│   │   ├── EmpleadoTiempoCompleto.java
│   │   ├── EmpleadoMedioTiempo.java
│   │   └── EmpleadoFreelance.java
│   ├── calculadoras/
│   │   ├── CalculadoraSalario.java (interfaz)
│   │   ├── CalculadoraTiempoCompleto.java
│   │   ├── CalculadoraMedioTiempo.java
│   │   └── CalculadoraFreelance.java
│   ├── gestor/
│   │   └── GestorEmpleados.java
│   └── interfacesOpcionales/
│       └── GestionaProyectos.java
└── Main.java
```

## 🟦 Principios SOLID Implementados

### 1. **SRP (Single Responsibility Principle)**
Cada clase tiene una única responsabilidad:
- `Empleado`: Representa un empleado genérico
- `EmpleadoTiempoCompleto/MedioTiempo/Freelance`: Representan tipos específicos de empleados
- `CalculadoraSalario` (implementaciones): Calculan salarios según estrategia específica
- `GestorEmpleados`: Gestiona la colección de empleados

### 2. **OCP (Open/Closed Principle)**
El sistema está abierto para extensión pero cerrado para modificación:
- ✅ Puedes agregar nuevos tipos de empleados (ej: `EmpleadoPasante`, `EmpleadoContratista`) extendiendo `Empleado`
- ✅ Puedes agregar nuevas calculadoras implementando `CalculadoraSalario`
- ❌ No necesitas modificar código existente

**Ejemplo de extensión sin modificar código existente:**
```java
// Nuevo tipo de empleado - NO requiere modificar código existente
public class EmpleadoPasante extends Empleado {
    // implementación...
}

// Nueva calculadora - NO requiere modificar código existente
public class CalculadoraPasante implements CalculadoraSalario {
    // implementación...
}
```

### 3. **LSP (Liskov Substitution Principle)**
Todas las subclases son sustituibles por la clase padre:
- `EmpleadoTiempoCompleto`, `EmpleadoMedioTiempo`, `EmpleadoFreelance` pueden usarse donde se espera `Empleado`
- Mantienen el contrato establecido por `Empleado`
- No alteran el comportamiento esperado

### 4. **ISP (Interface Segregation Principle)**
Interfaces segregadas y opcionales:
- `GestionaProyectos` es una interfaz opcional que solo implementan empleados que gestionan proyectos
- No se fuerza a todos los empleados a implementar métodos que no necesitan
- Evita interfaces "gordas" con métodos innecesarios

### 5. **DIP (Dependency Inversion Principle)**
Dependencia de abstracciones, no de implementaciones:
- `Empleado` depende de la interfaz `CalculadoraSalario`, no de implementaciones concretas
- Permite inyección de dependencias y facilita el testing
- Desacopla las clases de implementaciones específicas

## 🟩 Funcionalidades

### Cálculo de Salarios
- **Tiempo Completo**: Retorna `salarioBase` fijo
- **Medio Tiempo**: Retorna `horasTrabajadas * valorHora`
- **Freelance**: Retorna `proyectosCompletados * valorPorProyecto`

### Gestor de Empleados
- `registrarEmpleado(Empleado)`: Registra un nuevo empleado
- `listar()`: Lista todos los empleados con su información y salario calculado
- `obtenerCantidadEmpleados()`: Retorna el número total de empleados

## 🚀 Compilación y Ejecución

### Compilar
```bash
javac -d bin -sourcepath src src/empleados/*.java src/calculadoras/*.java src/gestor/*.java src/interfacesOpcionales/*.java Main.java
```

### Ejecutar
```bash
java -cp bin Main
```

### Alternativa (desde la raíz del proyecto)
```bash
# Compilar todos los archivos
javac -d bin src/**/*.java Main.java

# Ejecutar
java -cp bin Main
```

## 📝 Ejemplo de Uso

El archivo `Main.java` contiene un ejemplo completo que:
1. Crea instancias de los 3 tipos de empleados
2. Inyecta las calculadoras apropiadas
3. Registra los empleados en el gestor
4. Lista todos los empleados con sus salarios calculados

## 🔧 Extensibilidad

Para agregar un nuevo tipo de empleado (ej: Pasante):

1. **Crear la clase del empleado:**
```java
public class EmpleadoPasante extends Empleado {
    // atributos y métodos específicos
}
```

2. **Crear la calculadora correspondiente:**
```java
public class CalculadoraPasante implements CalculadoraSalario {
    @Override
    public double calcular(Empleado empleado) {
        // lógica de cálculo específica
    }
}
```

3. **Usar en Main:**
```java
CalculadoraSalario calcPasante = new CalculadoraPasante();
Empleado pasante = new EmpleadoPasante("Nombre", "ID", calcPasante);
gestor.registrarEmpleado(pasante);
```

**¡No necesitas modificar ninguna clase existente!**

## 📚 Documentación

Cada clase incluye JavaDoc completo explicando:
- El propósito de la clase
- Los principios SOLID aplicados
- Parámetros y valores de retorno
- Ejemplos de uso cuando es relevante

## ✅ Características del Código

- ✅ Uso de paquetes organizados
- ✅ Interfaces bien definidas
- ✅ Eliminación de lógica duplicada
- ✅ Comentarios claros y JavaDoc completo
- ✅ Nombres de clases y métodos significativos
- ✅ Cumplimiento estricto de los principios SOLID
- ✅ Código listo para producción

## 🎯 Resultado

El proyecto está completamente implementado y listo para compilar y ejecutar. Todos los archivos Java están completos con la estructura indicada, aplicando fielmente los cinco principios SOLID.

