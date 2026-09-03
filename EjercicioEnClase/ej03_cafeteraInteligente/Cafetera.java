public class Cafetera {
    private String marca;
    private String modelo;
    private int capacidadMaxima;
    private int contenidoActual;
    private boolean encendida;
    private int cafesServidos;
    private int temperatura;
    public Cafetera(String marca, String modelo, int capacidadMaxima) {
        this.marca = marca;
        this.modelo = modelo;
        this.capacidadMaxima = capacidadMaxima;
        this.contenidoActual = 0;
        this.encendida = false;
        this.cafesServidos = 0;
        this.temperatura = Math.max(20, Math.min(100, temperatura));
    }
    public void encender() {
        if (!encendida) {
            encendida = true;
            temperatura = 20; 
            contenidoActual = 0;
            System.out.println("La cafetera está encendida.");
        } else {
            System.out.println("La cafetera ya está encendida.");
        }
    }
    public void apagar() {
        if (encendida) {
            encendida = false;
            temperatura = 0;
            cafesServidos = 0;
            System.out.println("La cafetera está apagada.");
        } else {
            System.out.println("La cafetera ya está apagada.");
        }
    }
    public void cargarAgua(int ml) {
        if (encendida) {
            if (ml > 0) {
                int nuevaCantidad = contenidoActual + ml;
                if (nuevaCantidad > capacidadMaxima) {
                    contenidoActual = capacidadMaxima;
                    System.out.println("Se ha llenado la cafetera hasta el máximo.");
                } else {
                    contenidoActual = nuevaCantidad;
                    System.out.println("Se han cargado " + ml + " ml de agua en la cafetera.");
                }
            } else {
                System.out.println("La cantidad de agua a cargar debe ser mayor a 0.");
            }
        } else {
            System.out.println("La cafetera está apagada. No se puede cargar agua.");
        }
    }
    public void calentar() {
        if (encendida) {
            if (contenidoActual > 0) {
                temperatura += 40;
                if (temperatura > 100) {
                    temperatura = 100;
                }
                System.out.println("La cafetera se ha calentado. Temperatura actual: " + temperatura + "°C");
            } else {
                System.out.println("No hay agua en la cafetera para calentar.");
            }
        } else {
            System.out.println("La cafetera está apagada. No se puede calentar.");
        }
    }
    public boolean servirCafe() {
        if (encendida) {
            if (contenidoActual >= 100) {
                if (temperatura >= 90) {
                    contenidoActual -= 100;
                    cafesServidos++;
                    System.out.println("Se ha servido un café. Cafés servidos: " + cafesServidos);
                    return true;
                } else {
                    System.out.println("El agua no está lo suficientemente caliente para servir café.");
                    return false;
                }
            } else {
                System.out.println("No hay suficiente agua en la cafetera para servir café.");
                return false;
            }
        } else {
            System.out.println("La cafetera está apagada. No se puede servir café.");
            return false;
        }
    }
    @Override
    public String toString() {
        return "Cafetera " + marca + " " + modelo + " - Agua: " + contenidoActual + "ml, Temperatura: " + temperatura + "°C, Servidos: " + cafesServidos + ", Estado: " + (encendida ? "encendida" : "apagada");
    }
}

