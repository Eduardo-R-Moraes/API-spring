package application.record;

import application.model.Aluno;

// Construtor padrão
public record AlunoDTO(long id, String nome, int idade) {

    // Segundo construtor, pode-se ter quantos construtores forem necessários.
    public AlunoDTO(Aluno dados) {
        this(dados.getId(), dados.getNome(), dados.getIdade());
    }
}
