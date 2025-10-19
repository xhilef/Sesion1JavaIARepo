package elementosjava;
import java.util.Scanner;//para guardar cualquier tipo de dato
public class Nomina {//inicia clase porgrama
    public static void main(String[] args) {//inicia mian
        //declaracion de variables indefinidas, esperan valor
        String nombreTrabajador;
        int dias;
        float sueldoDiario;
        //realizar un objeto para almacenar cualquier valor
        Scanner entradaDato=new Scanner(System.in);
        System.out.println("Nomina Jimenez\nCaptura nombre de empleado: ");
        nombreTrabajador=entradaDato.nextLine();//almacena un nombre en String
        System.out.println("\nCaptura dias trabajados: ");
        dias=entradaDato.nextInt();//alamcena dias en numero entero
        System.out.println("\nCaptura sueldo diario: ");
        sueldoDiario=entradaDato.nextFloat();//almacena sueldo diario en decimal
        //realizar operacion de sueldo total
        float sueldoTotal=dias*sueldoDiario;
        System.out.println("NOMINA RECIBO\n"
                + "\nNombre trabajador: "+nombreTrabajador
                + "\nDias trabajados: "+dias
                +"\nSueldo diario: "+sueldoDiario
                +"\nSUELDO TOTAL: "+sueldoTotal);
        
        
    }//termina main
    
}//termina clase programa
