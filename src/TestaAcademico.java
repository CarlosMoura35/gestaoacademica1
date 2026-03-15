public class TestaAcademico {

    public static void main(String[] args) {

        // Alunos independentes
        Aluno a1 = new Aluno(1, "Carlos", "12345", "ADS");
        Aluno a2 = new Aluno(2, "Maria", "67890", "ADS");

        // Criar disciplina
        Disciplina d1 = new Disciplina(1, "Programação Orientada a Objetos", "Professor João");

        // Agregação
        d1.matricularAluno(a1);
        d1.matricularAluno(a2);

        // Criar avaliação
        d1.criarAvaliacao(1, "Prova Semestral");

        // Pegar avaliação criada
        Avaliacao av = d1.getAvaliacoes().get(0);

        // Adicionar questões
        av.adicionarQuestao(1, "O que é POO?", 3);
        av.adicionarQuestao(2, "Explique herança", 3);
        av.adicionarQuestao(3, "Explique polimorfismo", 4);

        // Mostrar tudo
        System.out.println(d1);

    }
}