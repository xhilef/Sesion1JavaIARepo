package elementosjava;

public class Venta {//Inicia clase-programa
    public static void main(String[] args) {//inicia main
        //declaracion de variables inicializadas. LLevan valor, valor asiganado en memoria
        int codigo=111;
        String nombreProducto="Doritos";
        double precio=15.5;
        int cantidad=20;
        //proceso operacion venta
        double venta=precio*cantidad;
        //salida de datos. Concatenación es unir
        System.err.println("***___***PUNTO DE VENTA***---***\n"
                + "\nCodigo producto:"+codigo
                + "\nNombre producto:"+nombreProducto
                + "\nPrecio producto:"+precio
                + "\nCantidad producto:"+cantidad
                + "\nVenta TOTAL:"+venta);
        
        
    }//termina main
}//termina clase-programa
