package practica3;

public class memoria {
    public static void main(String[] args) {
        int[] numeros = new int[10];
        int Indice = 0;
        boolean bandera = true;

        System.out.println("simulando memoria estatica");
        String opcion = "";
        do{
            System.out.println("1.- Agregar numero");
            System.out.println("2.- Mostrar numeros");
            System.out.println("3.- Eliminar numero");
            System.out.println("4.- Salir");
            opcion = System.console().readLine();
            switch (opcion) {
                case "1": if (Indice > 9){
                    System.out.println("Memoria llena");
                }else{
                numeros = agregar(numeros, Indice);
                Indice++;
                }    
                    break;
                    case "2": for (int i = 0; i < Indice; i++){
                        System.out.println(numeros [i]);
                    }
                    break;
                    case "3": if (Indice == 0) {
                        System.out.println("Memoria vacia");
                    }else{
                        Indice--;
                        System.out.println("Eliminado" + numeros[Indice]);
                    }
                    break;
                    case "4": bandera = false;
                    break;
            }
           
        } while (bandera);
    }

    public static int[] agregar(int[]num, int Indice){
        System.out.println("Ingresa el valor entero ");
        num[Indice]=Integer.parseInt(System.console().readLine());
        return num;
    }
}
