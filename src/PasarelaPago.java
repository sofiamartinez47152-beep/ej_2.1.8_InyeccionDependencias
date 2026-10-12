public class PasarelaPago {
    //Atributo estático privado que almacena la única instancia
    private static PasarelaPago instanciaUnica;
    //Constructor privado para evitar que usen 'new PasarelaPago()' afuera
    private PasarelaPago(){
        System.out.println("\nPasarela de Pago conectada de forma segura.");
    }
    //Metodo estático de acceso público
    public static PasarelaPago getInstance(){
        //Si la instancia es nula nadie la creó todavía
        if(instanciaUnica == null){
            //Se crea por primera vez
            instanciaUnica = new PasarelaPago();
        }
        //Devolvemos la instancia que se creo recientemente o que ya estaba creada antes.
        return instanciaUnica;
    }
    //Metodo para cobrar
    public void cobrar(double monto){
        System.out.println("Procesando cobro de: $" +monto);
    }
}
