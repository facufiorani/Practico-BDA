public class App {
    public static void main(String[] args) {
        Cafetera cafetera = new Cafetera("Philips", "HD7461", 1000);
        System.out.println(cafetera);

        System.out.println("\n--- 1) Intentar usarla apagada ---");
        cafetera.cargarAgua(500);
        cafetera.calentar();
        System.out.println("¿Sirvió café? " + cafetera.servirCafe());
        System.out.println(cafetera);

        System.out.println("\n--- 2) Encenderla ---");
        cafetera.encender();
        cafetera.encender();
        System.out.println(cafetera);

        System.out.println("\n--- 3) Cargar agua (más que la capacidad máxima) ---");
        cafetera.cargarAgua(800);
        System.out.println(cafetera);
        cafetera.cargarAgua(500);
        System.out.println(cafetera);
        cafetera.cargarAgua(-100);

        System.out.println("\n--- 4) Servir con agua fría (20°C) ---");
        System.out.println("¿Sirvió café? " + cafetera.servirCafe());

        System.out.println("\n--- 5) Calentar hasta 90°C o más ---");
        cafetera.calentar();
        System.out.println("¿Sirvió café? " + cafetera.servirCafe() + " (a 60°C todavía no)");
        cafetera.calentar();
        System.out.println(cafetera);
        cafetera.calentar();
        System.out.println("Tope de temperatura: " + cafetera);

        System.out.println("\n--- 6) Servir varios cafés ---");
        System.out.println("¿Sirvió café? " + cafetera.servirCafe());
        System.out.println("¿Sirvió café? " + cafetera.servirCafe());
        System.out.println(cafetera);

        System.out.println("\n--- 7) Vaciar la cafetera hasta quedarse sin agua ---");
        while (cafetera.servirCafe()) {
            // sigue sirviendo hasta que queden menos de 100 ml
        }
        System.out.println(cafetera);

        System.out.println("\n--- 8) Apagar (reinicia los cafés servidos) ---");
        cafetera.apagar();
        System.out.println(cafetera);
        cafetera.apagar();
    }
}
