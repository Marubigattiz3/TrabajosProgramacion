
import java.util.*;

public class celular{
    
        //Creación de atributos del celular
        String marca;
        String modelo;
        String color;
        int cap_alm;
        int precio;
        int anio;


        //Constructor del objeto celular
    public celular(String marca, String modelo,
    String color,int precio, int cap_alm,int anio){
        this.marca=marca;
        this.modelo=modelo; 
        this.color=color;
        this.anio=anio;
        this.cap_alm=cap_alm;
        this.precio=precio;

    }

    //Comportamientos

    public void llamar(){
        System.out.println("LLamando... ");
    }

    public void mostrarDatos(){
        System.out.println("La marca es: "+ marca );
        System.out.println("El modelo es: "+ modelo );
        System.out.println("El color es: "+ color );
        System.out.println("El año de lanzamiento es: "+ anio );
        System.out.println("La capacidad de almacenamiento es: "+ cap_alm );
        System.out.println("El precio es: "+ precio );
    }

    public void filmar(){
        System.out.println("Filmando... ");
    }

     public void msg(){
        System.out.println("Escribiendo mensaje.. ");
    }

    //Fin de comportamientos

    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int total=0;

        System.out.println("Ingrese cuantas copias de celular quiere crear: ");
        int num= sc.nextInt();

        do{
            total++;

        System.out.println("\n-------Copia número " + total + "-------");

        //Ingreso de datos
        System.out.println("Ingrese marca: ");
        String m= sc.next();

        System.out.println("Ingrese modelo: ");
        String mod= sc.next();

        System.out.println("Ingrese color: ");
        String col= sc.next();

        System.out.println("Ingrese precio: ");
        int pre= sc.nextInt();

        System.out.println("Ingrese capacidad de almacenamiento: ");
        int cap= sc.nextInt();

        System.out.println("Ingrese año de lanzamiento: ");
        int lanz= sc.nextInt();

        

        //Se cargan los datos dentro del objeto celular

         celular c = new celular( m,
         mod,col, 
         pre,cap,lanz);
         c.mostrarDatos();
         c.filmar();
         c.llamar();
         c.msg();

        }while (total!=num);

          sc.close();
}
}
        
 