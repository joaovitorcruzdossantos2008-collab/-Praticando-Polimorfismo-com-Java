public class Circulo implements Forma {
    private int numero;
    private int numero2;
    private String nome;

    public String getNome() {
        return "Circulo";
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNumero2() {
        return numero2;
    }

    public void setNumero2(int numero2) {
        this.numero2 = numero2;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }


    @Override
    public double calcularArea() {
        return 0;
    }

    @Override
    public double calcularArea(int numero) {
        return 0;
    }

    @Override
    public double calcularArea(int numero, int numero2) {
        return 3.14 *(numero)*(numero2);
    }




}

