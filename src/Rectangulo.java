public class Rectangulo extends Forma {
    private double ancho;
    private double alto;

    public Rectangulo(double alto, double ancho) {
        this.alto = alto;
        this.ancho = ancho;
    }

    @Override
    public double calcularArea() {
        return ancho * alto;
    }

    @Override
    public void mostrarDescripcion() {
        System.out.println("El rectangulo es " + ancho + " de ancho y " + alto + " de alto");
    }
}
