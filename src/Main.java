import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        pila p = new pila();
        int opcion;

        do {
            System.out.println("\n menu de la pila ");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Tamaño");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Dato a apilar: ");
                    int dato = sc.nextInt();
                    p.push(dato);
                    break;
                case 2:
                    if (p.estaVacia()) {
                        System.out.println("La pila esta vacia");
                    } else {
                        System.out.println("Sacaste: " + p.pop());
                    }
                    break;
                case 3:
                    if (p.estaVacia()) {
                        System.out.println("La pila esta vacia");
                    } else {
                        System.out.println("Tope: " + p.peek());
                    }
                    break;
                case 4:
                    System.out.println("Tamaño: " + p.getTamanio());
                    break;
            }
        } while (opcion != 0);
    }
}