# Simulador de Paginación - Algoritmos FIFO y LRU

Sistema de simulación para analizar algoritmos de reemplazo de páginas FIFO (First In First Out) y LRU (Least Recently Used).

## 👥 Autores
**Angel Torres - Steeven Benavides - Daniel Benavides - Samuel Vargas**

- Universidad: UPTC
- Curso: Sistemas Operativos
- Fecha: Noviembre 2025

## 🚀 Características

- Simulación completa de FIFO y LRU con 20 accesos de página
- Ejecución paso a paso para análisis detallado
- Visualización en tiempo real del estado de memoria (4 marcos)
- Comparación automática de ambos algoritmos
- Exportación de resultados a Excel
- Generación de reportes en PDF
- Capturas de pantalla automatizadas

## 📋 Requisitos

- **Java JDK**: 17 o superior
- **Maven**: 3.8 o superior
- **Sistema Operativo**: Windows, Linux o macOS

## 🔧 Instalación y Ejecución
```bash
# Clonar el repositorio
git clone https://github.com/tu-usuario/Torres_Benavides_Benavides_Vargas_paginacion.git
cd Torres_Benavides_Benavides_Vargas_paginacion

# Compilar
mvn clean compile

# Ejecutar
mvn javafx:run
```

## 📦 Generar JAR Ejecutable
```bash
mvn clean package
java -jar target/simulacion-paginacion-1.0-SNAPSHOT-shaded.jar
```

## 🎯 Funcionalidades

### Simulación FIFO
- 20 accesos según secuencia obligatoria: `2,3,2,1,5,2,4,5,3,2,5,2,7,3,4,5,6,7,2,4`
- Visualización de estados de memoria
- Estadísticas: fallos de página, reemplazos, tasa de fallos

### Simulación LRU
- Misma secuencia de referencias
- Seguimiento de página menos recientemente usada
- Comparación con FIFO

### Comparación
- Tabla comparativa de métricas
- Gráfica de fallos de página
- Análisis detallado:
  - Anomalía de Belady
  - Patrón de acceso
  - Overhead computacional
  - Hiperpaginación

## 📊 Resultados Generados

Los archivos se guardan en la carpeta `resultados/`:
- `resultados_FIFO_*.xlsx` - Resultados FIFO en Excel
- `resultados_LRU_*.xlsx` - Resultados LRU en Excel
- `reporte_completo_*.pdf` - Reporte comparativo
- `screenshots/` - Capturas de pantalla

## 🏗️ Estructura del Proyecto
```
src/
├── main/
│   ├── Main.java                    # Punto de entrada
│   └── resources/css/
│       └── estilos.css              # Estilos JavaFX
└── co/edu/uptc/
    ├── controller/                  # Lógica de negocio
    ├── model/                       # Algoritmos FIFO y LRU
    ├── utilities/                   # Exportación y reportes
    └── view/                        # Interfaz gráfica
```

## 🛠️ Tecnologías

- **JavaFX 21** - Interfaz gráfica
- **Apache POI 5.2.5** - Generación de Excel
- **Apache PDFBox 2.0.30** - Generación de PDF
- **JFreeChart 1.5.4** - Gráficas
- **Maven** - Gestión de dependencias

## 📖 Uso

1. **Ejecutar FIFO**: Click en "Ejecutar Simulación Completa" en la pestaña FIFO
2. **Ejecutar LRU**: Click en "Ejecutar Simulación Completa" en la pestaña LRU
3. **Ver Comparación**: Navegar a la pestaña "Comparación"
4. **Exportar**: Usar botones de exportación para generar archivos

## 🔬 Parámetros de Simulación

- **Marcos de memoria física**: 4
- **Secuencia de páginas**: 20 referencias predefinidas
- **Páginas referenciadas**: 0-9 (10 páginas diferentes)

## 📝 Licencia

Este proyecto fue desarrollado con fines académicos como parte del Taller #2 de Sistemas Operativos.

## 📞 Contacto

Para preguntas o comentarios sobre el proyecto:

- **Repositorio**: [GitHub](https://github.com/Esteban-17/Torres_Benavides_Benavides_Vargas_mmu)
- **Email**: [daniel.benavides02@uptc.edu.co]

## 🙏 Agradecimientos

- Profesor: Alex Puertas
- Universidad: UPTC
- Curso: Sistemas Operativos - 2025

---

**Desarrollado con ❤️ para el aprendizaje de Sistemas Operativos**