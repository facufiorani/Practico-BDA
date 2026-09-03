public class Mascota {
    private String nombre;
    private int humor;
    private int energia;
    private boolean estaViva;
    private boolean estaDormida;
    private int ingestasConsecutivas;
    private int actividadesConsecutivas;

    public Mascota() {
        this("Mascota", 3, 100);
    }

    public Mascota(String nombre, int humor, int energia) {
        this.nombre = nombre;
        this.humor = Math.max(1, Math.min(5, humor));
        this.energia = Math.max(0, Math.min(100, energia));
        this.estaViva = this.energia > 0;
        this.estaDormida = false;
        this.ingestasConsecutivas = 0;
        this.actividadesConsecutivas = 0;
    }

    private boolean puedeActuar() {
        return estaViva && !estaDormida;
    }

    private void morir() {
        estaViva = false;
        estaDormida = false;
        ingestasConsecutivas = 0;
        actividadesConsecutivas = 0;
    }

    private void ajustarEnergia(int delta) {
        energia += delta;
        if (energia > 100) {
            energia = 100;
        } else if (energia <= 0) {
            energia = 0;
            morir();
        }
    }

    private void ajustarHumor(int delta) {
        humor += delta;
        if (humor > 5) {
            humor = 5;
        } else if (humor <= 0) {
            humor = 1;
            dormir();
        }
    }

    public boolean comer() {
        if (!puedeActuar()) {
            return false;
        }
        ingestasConsecutivas++;
        actividadesConsecutivas = 0;
        ajustarEnergia((energia * 10) / 100);
        if (ingestasConsecutivas >= 5) {
            morir();
            return true;
        }
        // A partir de la 3a ingesta consecutiva el humor baja en vez de subir.
        ajustarHumor(ingestasConsecutivas >= 3 ? -1 : 1);
        return true;
    }

    public boolean beber() {
        if (!puedeActuar()) {
            return false;
        }
        ingestasConsecutivas++;
        actividadesConsecutivas = 0;
        ajustarEnergia((energia * 5) / 100);
        if (ingestasConsecutivas >= 5) {
            morir();
            return true;
        }
        ajustarHumor(ingestasConsecutivas >= 3 ? -1 : 1);
        return true;
    }

    public boolean correr() {
        if (!puedeActuar()) {
            return false;
        }
        actividadesConsecutivas++;
        ingestasConsecutivas = 0;
        ajustarEnergia(-(energia * 35) / 100);
        if (!estaViva) {
            return true;
        }
        ajustarHumor(-2);
        if (actividadesConsecutivas >= 3) {
            actividadesConsecutivas = 0;
            dormir();
        }
        return true;
    }

    public boolean saltar() {
        if (!puedeActuar()) {
            return false;
        }
        actividadesConsecutivas++;
        ingestasConsecutivas = 0;
        ajustarEnergia(-(energia * 15) / 100);
        if (!estaViva) {
            return true;
        }
        ajustarHumor(-2);
        if (actividadesConsecutivas >= 3) {
            actividadesConsecutivas = 0;
            dormir();
        }
        return true;
    }

    public boolean dormir() {
        if (!puedeActuar()) {
            return false;
        }
        estaDormida = true;
        ajustarEnergia(25);
        ajustarHumor(2);
        return true;
    }

    public boolean despertar() {
        if (!estaViva || !estaDormida) {
            return false;
        }
        estaDormida = false;
        ajustarHumor(-1);
        return true;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEnergia() {
        return energia;
    }

    public int getHumor() {
        return humor;
    }

    public boolean isEstaViva() {
        return estaViva;
    }

    public boolean isEstaDormida() {
        return estaDormida;
    }

    public String toString() {
        return "Mascota: " + nombre + ", Humor: " + humor + ", Energia: " + energia
                + ", Esta viva: " + estaViva + ", Esta durmiendo: " + estaDormida;
    }
}

