import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
       Quadrado quadrado = new Quadrado();
       Circulo circulo = new Circulo();


        ArrayList<Forma> listadeformas = new ArrayList<>();
listadeformas.add(circulo);
listadeformas.add(quadrado);

for (Forma elemento:listadeformas){
    System.out.println("Area do : " +elemento.getNome()+": " +elemento.calcularArea(2,2));
}
    }
}
