public class Matricula {

    private String nomeAluno;
    private String nomeDisciplina;
    private double primeiraNota;
    private double segundaNota;
    private double terceiraNota;

    // Construtor obrigatório com nome e disciplina
    public Matricula(String nomeAluno, String nomeDisciplina) {
        this.nomeAluno = nomeAluno;
        this.nomeDisciplina = nomeDisciplina;
    }

    // Getters e Setters
    public String getNomeAluno() {
        return nomeAluno;
    }

    public void setNomeAluno(String nomeAluno) {
        this.nomeAluno = nomeAluno;
    }

    public String getNomeDisciplina() {
        return nomeDisciplina;
    }

    public void setNomeDisciplina(String nomeDisciplina) {
        this.nomeDisciplina = nomeDisciplina;
    }

    public double getPrimeiraNota() {
        return primeiraNota;
    }

    public void setPrimeiraNota(double primeiraNota) {
        this.primeiraNota = validarNota(primeiraNota);
    }

    public double getSegundaNota() {
        return segundaNota;
    }

    public void setSegundaNota(double segundaNota) {
        this.segundaNota = validarNota(segundaNota);
    }

    public double getTerceiraNota() {
        return terceiraNota;
    }

    public void setTerceiraNota(double terceiraNota) {
        this.terceiraNota = validarNota(terceiraNota);
    }

    // 🔹 Método auxiliar para garantir que a nota esteja entre 0 e 10
    private double validarNota(double nota) {
        if (nota < 0) return 0;
        if (nota > 10) return 10;
        return nota;
    }

    // Calcular média simples (mesmo peso)
    public double calcularMedia() {
        return (primeiraNota + segundaNota + terceiraNota) / 3;
    }

    // Calcular média ponderada (recebe pesos por parâmetro)
    public double calcularMedia(double peso1, double peso2, double peso3) {
        double somaNotas = (primeiraNota * peso1) + (segundaNota * peso2) + (terceiraNota * peso3);
        double somaPesos = peso1 + peso2 + peso3;
        return somaNotas / somaPesos;
    }

    //Imprimir informações da matrícula (formato exigido)
    public void imprimirDadosMatricula() {
        System.out.println("Nome do Aluno: " + nomeAluno);
        System.out.println("Nome da Disciplina: " + nomeDisciplina);
        System.out.printf("Média Final: %.2f%n", calcularMedia());
    }

    //  Método opcional: verificar aprovação
    public void verificarAprovacao() {
        double media = calcularMedia();
        String status = (media >= 7) ? "Aprovado" : "Reprovado";
        System.out.println("Situação: " + status);
    }
}
