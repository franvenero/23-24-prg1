class CalculadoraCambio {
    public static void main(String[] args) {

        int dineroPagado = 1000;
        int dineroAPagar = 746;
        int cambio = dineroPagado - dineroAPagar;

        System.out.println("Cantidad a pagar: " + dineroAPagar + " euros");
        System.out.println("Cantidad entregada: " + dineroPagado + " euros");
        System.out.println("Cambio a devolver:");

        int[] denominaciones = {100, 50, 20, 10, 5, 2, 1};

        for (int valor : denominaciones) {
            int cantidad = cambio / valor;
            cambio %= valor;

            String tipo = (valor >= 5) ? "Billetes" : "Monedas";
            String pluralEuros = (valor == 1) ? "euro" : "euros";

            System.out.println(tipo + " de " + valor + " " + pluralEuros + ": " + cantidad);
        }
    }
}