public class pila {
    private Nodo tope;
    private int tamanio;


    public int getTamanio(){
        return tamanio;
    }

    public boolean estaVacia(){
        if (tope==null){
            return true;
        }
        else {
            return false;
        }
    }

    public void push(int valor){
        Nodo nuevo= new Nodo(valor);
        nuevo.setSiguiente(tope);
        tope = nuevo;
        tamanio++;
    }

    public int pop(){
        if (estaVacia()){
            throw new IllegalStateException("la pila esta vacia");
        }
        else {
            int valor= tope.getDato();
            tope = tope.getSiguiente();
            tamanio--;
            return valor;

        }
    }
    public int peek(){
        if (estaVacia()){
            throw new IllegalStateException("la pila esta vacia");
        }
        return tope.getDato();
    }

}