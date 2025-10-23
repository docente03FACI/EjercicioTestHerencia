import java.util.Scanner;//Importamos la clase Scanner

public class EntradaSalida {
    public static void main(String[] args) throws Exception {
        /* Comentarios de parrafos */
        // Comentarios de linea
        Scanner sc = new Scanner(System.in);// Creamos un objeto de la clase Scanner
        Vehiculo vehiculo = new Vehiculo();// Creamos un objeto de la clase Vehiculo
        //System.out.println(vehiculo.toString());// Mostramos los datos del vehiculo
        System.out.println("\n---------------- Registro de Vehiculos ----------------\n");
        System.out.println("Ingrese el id del vehiculo: ");// Pedimos al usuario que ingrese el id del vehiculo
        int id = sc.nextInt();// Leemos el id del vehiculo
        sc.nextLine();// Limpiamos el buffer
        System.out.println("Ingrese la marca del vehiculo: ");
        String marca = sc.nextLine();
        System.out.println("Ingrese el modelo del vehiculo: ");
        String modelo = sc.nextLine();
        System.out.println("Ingrese el año del vehiculo: ");
        int anio = sc.nextInt();
        sc.nextLine();// Limpiamos el buffer
        System.out.println("Ingrese el color del vehiculo: ");
        String color = sc.nextLine();
        //Agregamos los datos al objeto vehiculo, através de su constructor
        vehiculo = new Vehiculo(id, marca, modelo, anio, color);
        System.out.println("\n---------------- Datos del Vehiculo ----------------\n");
        System.out.println(vehiculo.toString());// Mostramos los datos del vehiculo
        sc.close();// Cerramos el objeto Scanner
    }
}
