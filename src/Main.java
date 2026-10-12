public class Main {
    public static void main(String[] args){
        //Obtenemos la única instancia de la pasarela
        PasarelaPago pasarelaUnica = PasarelaPago.getInstance();
        //Se la inyectamos por el contructor publico al Carrito de Compras
        CarritoDeCompras carrito = new CarritoDeCompras(pasarelaUnica);
        //Ejecutamos la acción
        carrito.finalizarCompra(15000.50);
    }
}
