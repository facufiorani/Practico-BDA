package objects;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class RegistroDeViajes implements Iterable<Viaje>{
    private Viaje[] viajes = new Viaje[100];
    private int cantidadRealCargada = 0;
    public void agregar(Viaje viaje) {
        viajes[cantidadRealCargada] = viaje;
        cantidadRealCargada ++;
    }
    public Iterator<Viaje> iterator() {
        return new IteradorViajes();
    } 
    private class IteradorViajes implements Iterator<Viaje> {
        private int posActual = 0;
        public boolean hasNext() {
            return posActual < cantidadRealCargada;
        }
        public Viaje next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int pos = posActual;
            posActual++;
            return viajes[pos];
        }
    }
    
    public Iterable<Maritimo> soloMaritimosConContenedoresDesde(int minimo) {
        return new MaritimosFiltrados(minimo);
    }
    private class MaritimosFiltrados implements Iterable<Maritimo> {
        private int minimo;
        MaritimosFiltrados(int minimo) {
            this.minimo = minimo;
        }
        public Iterator<Maritimo> iterator() {
            return new IteradorMaritimo(minimo);
        }
    }
    private class IteradorMaritimo implements Iterator<Maritimo> {
        private int posActual = 0;
        private int minimo;
        IteradorMaritimo(int minimo) {
            this.minimo = minimo;
        }
        private boolean cumple(Viaje v) {
            return v instanceof Maritimo m && m.getCantidadContenedores() >= minimo;
        }
        public boolean hasNext() {
            while (posActual < cantidadRealCargada && !(cumple(viajes[posActual]))) {
                posActual++;
            }
            return posActual < cantidadRealCargada;
        }
        public Maritimo next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int pos = posActual;
            posActual++;
            return (Maritimo) viajes[pos];
        }
    }
}
