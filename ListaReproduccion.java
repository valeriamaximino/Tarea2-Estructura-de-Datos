
public class ListaReproduccion {
    private Nodo cabeza;
    private Nodo cola;
    private Nodo actual;

    public ListaReproduccion() {
        cabeza = null;
        cola = null;
        actual = null;
    }

    public void insertarInicio(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);

        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
        }

        System.out.println("Cancion agregada al inicio.");
    }

    public void insertarFinal(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);

        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            cola = nuevo;
        }

        System.out.println("Cancion agregada al final.");
    }

    public void insertarDespues(String titulo, Cancion cancion) {
        Nodo auxiliar = cabeza;

        while (auxiliar != null &&
            !auxiliar.cancion.getTitulo().equalsIgnoreCase(titulo)) {
            auxiliar = auxiliar.siguiente;
        }

        if (auxiliar == null) {
            System.out.println("Cancion no encontrada.");
            return;
        }

        Nodo nuevo = new Nodo(cancion);
        nuevo.siguiente = auxiliar.siguiente;
        auxiliar.siguiente = nuevo;

        if (auxiliar == cola) {
            cola = nuevo;
        }

        System.out.println("Cancion insertada correctamente.");
    }

    public void mostrarLista() {
        if (cabeza == null) {
            System.out.println("Playlist vacia.");
            return;
        }

        Nodo auxiliar = cabeza;
        int posicion = 1;

        while (auxiliar != null) {
            System.out.println("\nPosicion: " + posicion);
            auxiliar.cancion.mostrar();
            auxiliar = auxiliar.siguiente;
            posicion++;
        }
    }

    public void buscarTitulo(String titulo) {
        Nodo auxiliar = cabeza;
        int posicion = 1;
        boolean encontrado = false;

        while (auxiliar != null) {
            if (auxiliar.cancion.getTitulo().equalsIgnoreCase(titulo)) {
                System.out.println("Encontrada en posicion " + posicion);
                auxiliar.cancion.mostrar();
                encontrado = true;
            }

            auxiliar = auxiliar.siguiente;
            posicion++;
        }

        if (!encontrado) {
            System.out.println("Cancion no encontrada.");
        }
    }

    public void buscarArtista(String artista) {
        Nodo auxiliar = cabeza;
        int posicion = 1;
        boolean encontrado = false;

        while (auxiliar != null) {
            if (auxiliar.cancion.getArtista().equalsIgnoreCase(artista)) {
                System.out.println("Encontrada en posicion " + posicion);
                auxiliar.cancion.mostrar();
                encontrado = true;
            }

            auxiliar = auxiliar.siguiente;
            posicion++;
        }

        if (!encontrado) {
            System.out.println("Artista no encontrado.");
        }
    }

    public void eliminarID(int id) {
        Nodo auxiliar = cabeza;
        Nodo anterior = null;

        while (auxiliar != null && auxiliar.cancion.getId() != id) {
            anterior = auxiliar;
            auxiliar = auxiliar.siguiente;
        }

        if (auxiliar == null) {
            System.out.println("ID no encontrado.");
            return;
        }

        if (anterior == null) {
            cabeza = auxiliar.siguiente;
        } else {
            anterior.siguiente = auxiliar.siguiente;
        }

        if (auxiliar == cola) {
            cola = anterior;
        }

        if (actual == auxiliar) {
            actual = auxiliar.siguiente;
        }

        if (cabeza == null) {
            cola = null;
            actual = null;
        }

        System.out.println("Cancion eliminada.");
    }

    public void eliminarTitulo(String titulo) {
        Nodo auxiliar = cabeza;
        Nodo anterior = null;

        while (auxiliar != null &&
            !auxiliar.cancion.getTitulo().equalsIgnoreCase(titulo)) {
            anterior = auxiliar;
            auxiliar = auxiliar.siguiente;
        }

        if (auxiliar == null) {
            System.out.println("Titulo no encontrado.");
            return;
        }

        if (anterior == null) {
            cabeza = auxiliar.siguiente;
        } else {
            anterior.siguiente = auxiliar.siguiente;
        }

        if (auxiliar == cola) {
            cola = anterior;
        }

        if (actual == auxiliar) {
            actual = auxiliar.siguiente;
        }

        if (cabeza == null) {
            cola = null;
            actual = null;
        }

        System.out.println("Cancion eliminada.");
    }

    public void reproducirSiguiente() {
        if (cabeza == null) {
            System.out.println("Playlist vacia.");
            return;
        }

        if (actual == null || actual.siguiente == null) {
            actual = cabeza;
        } else {
            actual = actual.siguiente;
        }

        System.out.println("Reproduciendo:");
        actual.cancion.mostrar();
    }

    public void duracionTotal() {
        Nodo auxiliar = cabeza;
        int total = 0;

        while (auxiliar != null) {
            total += auxiliar.cancion.getDuracionSegundos();
            auxiliar = auxiliar.siguiente;
        }

        int minutos = total / 60;
        int segundos = total % 60;

        System.out.println("Duracion total: " + minutos +
            " minutos y " + segundos + " segundos.");
    }
}
