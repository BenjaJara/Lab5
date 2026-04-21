import java.util.ArrayList;

public class Campeonato {
    public static void main(String[] args) {
        ArrayList<CocheDeCarreras> parrilla = new ArrayList<>();

        parrilla.add(new PrototipoLM("Toyota", "GR010 Hybrid", 340, true));
        parrilla.add(new PrototipoLM("Peugeot", "9X8", 335, false));

        parrilla.add(new GranTurismo("Ferrari", "296 GT3", 290, 40));
        parrilla.add(new GranTurismo("Porsche", "911 GT3 R", 285, 30));

        System.out.println("  INICIO DEL CAMPEONATO WEC ");
        for (CocheDeCarreras coche : parrilla) {
            coche.mostrarDatos();
            coche.competir();
            System.out.println("---------------------------------");
        }
    }
}