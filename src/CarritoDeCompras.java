public class CarritoDeCompras {
    //Atributo que guarda una referencia
    private PasarelaPago pasarelaPago;
    //Constructor que recibe la pasarela desde afuera (Inyección de Dependencias)
    public CarritoDeCompras(PasarelaPago pasarelaPago){
        this.pasarelaPago = pasarelaPago;
    }
    //Metodo que utiliza esa dependencia
    public void finalizarCompra(double total){
        System.out.println("\nFinalizando compra en el carrito...");
        //Usa la instancia que le inyectaron
        pasarelaPago.cobrar(total);
    }
}
