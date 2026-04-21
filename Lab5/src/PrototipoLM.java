public class PrototipoLM extends CocheDeCarreras {
    private boolean sistemaHibrido;
    public PrototipoLM(String marca, String modelo, int velocidadMaxima, boolean sistemaHibrido) {
        super(marca, modelo, velocidadMaxima);
        this.sistemaHibrido = sistemaHibrido;
    }
    @Override
    public void competir() {
        if (sistemaHibrido) {
            System.out.println("El PrototipoLM compite a máxima eficiencia utilizando su motor híbrido.");
        } else {
            System.out.println("El PrototipoLM compite usando exclusivamente su motor de combustión.");
        }
    }
}