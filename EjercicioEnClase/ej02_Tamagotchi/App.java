public class App {
    public static void main(String[] args) {
        Mascota mascota = new Mascota("Tama", 3, 100);
        System.out.println(mascota);
        mascota.comer();
        System.out.println(mascota);
        mascota.saltar();
        System.out.println(mascota);
        mascota.dormir();
        System.out.println(mascota);
        mascota.comer();
        System.out.println(mascota);
    }
}
