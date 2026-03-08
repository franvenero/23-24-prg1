public class GeneradorDeNumeros {
    public static void main(String[] args) {
        
        int fuenteCentenas = 238;
        int fuenteDecenas = 606;
        int fuenteUnidades = 154;
        
        int digitoCentena = fuenteCentenas / 100;  
        int digitoDecena = (fuenteDecenas / 10) % 10;  
        int digitoUnidad = fuenteUnidades % 10;  
        
        int numeroGenerado = (digitoCentena * 100) + (digitoDecena * 10) + digitoUnidad;  
        
        System.out.println("Número fuente para centenas: " + fuenteCentenas);
        System.out.println("Número fuente para decenas: " + fuenteDecenas);
        System.out.println("Número fuente para unidades: " + fuenteUnidades);
        System.out.println("El número generado es: " + numeroGenerado);
    }
}