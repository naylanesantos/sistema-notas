public class Main {
    public static void main(String[] args) {
        Matricula m1 = new Matricula("Naylane Juliana Sardinha dos Santos", "Programação Orientada a Objetos");
        m1.setPrimeiraNota(8.5);
        m1.setSegundaNota(9.5);
        m1.setTerceiraNota(11.0); // será corrigida para 10 automaticamente

        m1.imprimirDadosMatricula();
        m1.verificarAprovacao(); // chamada opcional

        System.out.println("\nMédia ponderada (pesos 2, 3, 5): " + m1.calcularMedia(2, 3, 5));
    }
}


