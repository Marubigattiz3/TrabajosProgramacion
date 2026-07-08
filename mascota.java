import java.util.*;

public class mascota{
    private String nombre;
    private double altura;
    private double peso;
    private int edad;
    

    public mascota(String nombre, double altura, 
    double peso, int edad ){
        this.nombre=nombre;
        this.altura=altura;
        this.peso=peso;
        this.edad=edad;
    }

    //SET........................

        public void setNombre(String nuevoNombre){
        this.nombre = nuevoNombre;

    }
    
       public void setAltura(double nuevaAltura){
        this.altura = nuevaAltura;

    }
       public void setPeso(double nuevoPeso){
        this.peso = nuevoPeso;

    }

    
       public void setEdad(int nuevaEdad){
        this.edad = nuevaEdad;

    }

    //GET............................



        public String getNombre(){
        return this.nombre; 

    }
        public double getAltura(){
        return this.altura; 

    }
        public double getPeso(){
        return this.peso; 

    }

        public int getEdad(){
        return this.edad; 

    }



    //PERRO................

     public static class Perro extends mascota {
        private String raza;
        private String pelaje;
        
        public Perro(String nombre, double altura, double peso, int edad,
         String raza, String pelaje) {
            super(nombre, altura, peso, edad);
            this.raza = raza;
            this.pelaje=pelaje;
        }
    

    public void ladrar(){
        System.out.println("ladrido..");
    }
    //SET

    public void setRaza(String nuevoRaza){
        this.raza = nuevoRaza;
}
    public void setPelaje(String nuevoPelaje){
        this.pelaje = nuevoPelaje;
    }
 
    //GET
      public String getRaza(){
        return this.raza; 

    }
        public String getPelaje(){
        return this.pelaje; 

    }
}
        
    //GATO..............

     public static class Gato extends mascota {
        public boolean vacunado;
        public boolean desparasitado;
        public Gato(String nombre, double altura, double peso, int edad,
         boolean vacunado, boolean desparasitado) {
            super(nombre, altura, peso, edad);
            this.vacunado = vacunado;
            this.desparasitado=desparasitado;
        }

    public void maullar(){
        System.out.println("maullido...");
    }
    //SET..............................

    public void setVacunado(boolean nuevoVacunado){
        this.vacunado = nuevoVacunado;
    }
    public void setDesparasitado(boolean nuevoDesparasitado){
        this.desparasitado = nuevoDesparasitado;
    }
 
    //GET..........................

      public boolean getVacunado(){
        return this.vacunado; 

    }
        public boolean  getDesparasitado(){
        return this.desparasitado; 

    }
     }


    public void mostrarDatos(){
         System.out.println("El nombre de tu perro es: " + nombre);       
           System.out.println("Tu perro mide: " + altura);
            System.out.println("La edad de tu perro es: " + edad);
             System.out.println("Tu perro pesa: " + peso);
             System.out.println("La raza de tu perro es: ");
              
            
    }

        public void mostrarDatos1(){
         System.out.println("El nombre de tu gato es: " + nombre);       
           System.out.println("Tu gato mide: " + altura);
            System.out.println("La edad de tu gato es: " + edad);
             System.out.println("Tu gato pesa: " + peso);
             System.out.println("¿Tu gato esta vacunado?: "+ 1);
             System.out.println("¿Tu gato esta desparasitado?: "+ 0);

            
    }


    
        public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int total=0;

        System.out.println("¿Desea ingresar perro o gato?");
        String respuesta1= sc.next();
        String r= respuesta1.toLowerCase();
                    if (r.equals("perro")){


                System.out.println("Ingrese cuantos perros quiere ingresar: ");
                int num= sc.nextInt();

                do { 
                    total++;

                    System.out.println("\n-------Ingreso número " + total + "-------");
                    
                    //Ingreso de datos
                    System.out.println("Ingrese nombre: ");
                    String nom= sc.next();

                    System.out.println("Ingrese la altura de su perro: ");
                    double alt= sc.nextDouble();

                    System.out.println("Ingrese el peso de su perro: ");
                    double pe= sc.nextDouble();

                    System.out.println("Ingrese la edad de su perro: ");
                    int ed= sc.nextInt();

                    System.out.println("Ingrese la raza de su perro: ");
                    String ra= sc.next();

                    System.out.println("Ingrese el pelaje de su perro: ");
                    String pel= sc.next();


                    Perro per = new Perro (nom, alt, 
                    pe, ed, ra, pel );
                    per.mostrarDatos();
                    
                    per.ladrar();
            

                    System.out.println("¿Desea aplicar cambios?: (si/no)");
                    String respuesta= sc.next();
                    String r1= respuesta.toLowerCase();
                    if (r1.equals("si")){
                        int opcion;
                        do { 
                        System.out.println("\n--- MENÚ ---");
                        System.out.println("1. Modificacion de nombre");
                        System.out.println("2. Modificacion de raza");
                        System.out.println("3. Modificacion de altura");
                        System.out.println("4. Modificacion de edad");
                        System.out.println("5. Modificacion de peso");
                        
                        System.out.println("6. Salir del menú de cambios");

                        System.out.print("Opción: ");
                        opcion = sc.nextInt();

                        switch (opcion) {

                            case 1:
                            System.out.println("Ingrese nombre: ");
                            String nom1= sc.next();
                            per.setNombre(nom1);
                            System.out.println("\nModificacion realizada: "+ per.getNombre());
                            break;

                            case 2:
                            System.out.println("Ingrese la raza de su perro: ");
                            String ra1= sc.next();
                            per.setRaza(ra1);
                            System.out.println("\nModificacion realizada: "+ per.getRaza());
                            
                            break;
                            case 3:
                            System.out.println("Ingrese la altura de su perro: ");
                            double alt1= sc.nextDouble();
                            per.setAltura(alt1);
                            System.out.println("\nModificacion realizada: "+ per.getAltura());

                            break;

                            case 4:
                            System.out.println("Ingrese el peso de su perro: ");
                            double pe1= sc.nextDouble();
                            per.setPeso(pe1);
                            System.out.println("\nModificacion realizada: "+ per.getPeso());
                            
                            break;

                            case 5:
                            System.out.println("Ingrese la edad de su perro: ");
                            int ed1= sc.nextInt();
                            per.setEdad(ed1);
                            System.out.println("\nModificacion realizada: "+ per.getEdad());

                            break;

                            case 6:
                            System.out.println("\nSaliendo...");
                            break;

                            default:
                            System.out.println("Opción inválida.");

                        }
                            
                        } while (opcion!=7);
                    }else{
                        System.out.println("\nHaz decidido no hacer cambios en la copia: "+total);
                    }
                        
                } while (total!=num);
            }else{
                

                                    System.out.println("Ingrese nombre: ");
                    String nom= sc.next();

                    System.out.println("Ingrese la altura de su perro: ");
                    double alt= sc.nextDouble();

                    System.out.println("Ingrese el peso de su perro: ");
                    double pe= sc.nextDouble();

                    System.out.println("Ingrese la edad de su perro: ");
                    int ed= sc.nextInt();

                    System.out.println("¿Su gato esta vacunado?: ");
                    boolean vac=sc.nextBoolean();

                    System.out.println("¿Su gato esta desparasitado?: ");
                    boolean des=sc.nextBoolean();

                    Gato cat= new Gato(nom,alt, pe, ed, vac, des);
                    cat.mostrarDatos1();


            }

                sc.close();

 }
}
