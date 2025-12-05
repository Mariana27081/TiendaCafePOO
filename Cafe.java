/**
 * Clase que representa un producto de café colombiano
 * Actividad: Programación Orientada a Objetos en Java
 * Estudiante: Mariana Bastidas Quintero
 * Grupo: datos-2
 */
public class Cafe {
    // Atributos de la clase
    private String nombre;
    private String region;
    private double precioPorKilo;
    private float cantidadEnKilos;
    
    /**
     * Constructor de la clase Cafe
     * @param nombre Nombre del café
     * @param region Región de origen
     * @param precioPorKilo Precio por kilo en COP
     * @param cantidadEnKilos Cantidad disponible en kilos
     */
    public Cafe(String nombre, String region, double precioPorKilo, float cantidadEnKilos) {
        this.nombre = nombre;
        this.region = region;
        this.precioPorKilo = precioPorKilo;
        this.cantidadEnKilos = cantidadEnKilos;
    }
    
    /**
     * Método para mostrar la información del café
     */
    public void mostrarInformacion() {
        System.out.println("\n=== INFORMACIÓN DEL CAFÉ ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Región: " + region);
        System.out.printf("Precio por kilo: $%,.0f COP\n", precioPorKilo);
        System.out.println("Cantidad disponible: " + cantidadEnKilos + " kg");
        System.out.printf("Valor total: $%,.0f COP\n", calcularPrecioTotal());
    }
    
    /**
     * Método para calcular el precio total del café
     * @return Precio total en COP
     */
    public double calcularPrecioTotal() {
        return precioPorKilo * cantidadEnKilos;
    }
    
    /**
     * Método para actualizar la cantidad disponible
     * @param nuevaCantidad Nueva cantidad en kilos
     */
    public void actualizarCantidad(float nuevaCantidad) {
        if (nuevaCantidad >= 0) {
            this.cantidadEnKilos = nuevaCantidad;
            System.out.println("Cantidad actualizada a: " + nuevaCantidad + " kg");
        } else {
            System.out.println("Error: La cantidad no puede ser negativa");
        }
    }
    
    /**
     * Método para aplicar un descuento al precio
     * @param porcentaje Porcentaje de descuento (ej: 10 para 10%)
     */
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            double descuento = precioPorKilo * (porcentaje / 100);
            precioPorKilo -= descuento;
            System.out.printf("Descuento del %.1f%% aplicado. Nuevo precio: $%,.0f COP\n", 
                            porcentaje, precioPorKilo);
        } else {
            System.out.println("Error: Porcentaje de descuento inválido");
        }
    }
    
    // Métodos getters y setters
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getRegion() {
        return region;
    }
    
    public void setRegion(String region) {
        this.region = region;
    }
    
    public double getPrecioPorKilo() {
        return precioPorKilo;
    }
    
    public void setPrecioPorKilo(double precioPorKilo) {
        this.precioPorKilo = precioPorKilo;
    }
    
    public float getCantidadEnKilos() {
        return cantidadEnKilos;
    }
    
    public void setCantidadEnKilos(float cantidadEnKilos) {
        this.cantidadEnKilos = cantidadEnKilos;
    }
}