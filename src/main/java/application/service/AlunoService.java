package application.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import application.model.Aluno;
import application.record.AlunoDTO;
import application.record.AlunoInsertDTO;
import application.repository.AlunoRepository;

@Service
public class AlunoService {
    @Autowired
    private AlunoRepository alunoRepo;

    public Iterable<AlunoDTO> getAll() {
        // .stream() é uma característica presente apenas no JPARepository
        return alunoRepo.findAll().stream().map(AlunoDTO::new).toList();
    }

    public AlunoDTO getOne(long id) {
       Optional<Aluno> resultado = alunoRepo.findById(id);

        if(resultado.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Aluno não encontrado."
            );
        }

        return new AlunoDTO(resultado.get());
    }

    public AlunoDTO insert(AlunoInsertDTO dados) {
        return new AlunoDTO(alunoRepo.save(new Aluno(dados)));
    }

    public AlunoDTO update(long id, AlunoInsertDTO update) {
        Optional<Aluno> aluno = alunoRepo.findById(id);

        if (aluno.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Aluno não encontrado."
            );
        }

        aluno.get().setIdade(update.idade());
        aluno.get().setNome(update.nome());
        return new AlunoDTO(alunoRepo.save(aluno.get()));
    }

    public void remove(long id) {
        if (!alunoRepo.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Aluno não encontrado"
            );
        }

        alunoRepo.deleteById(id);
    }
}
