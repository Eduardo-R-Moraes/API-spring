package application.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import application.model.Aluno;
import application.record.AlunoDTO;
import application.record.AlunoInsertDTO;
import application.repository.AlunoRepository;

@RestController
@RequestMapping("/alunos")
public class AlunoController {
    @Autowired
    private AlunoRepository alunoRepo;

    @GetMapping
    public Iterable<AlunoDTO> getAll() {
        // .stream() é uma característica presente apenas no JPARepository
        return alunoRepo.findAll().stream().map(AlunoDTO::new).toList();
    }

    @GetMapping("/{id}")
    public AlunoDTO getbyid(@PathVariable long id) {
        Optional<Aluno> resultado = alunoRepo.findById(id);

        if(resultado.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Aluno não encontrado."
            );
        }

        return new AlunoDTO(resultado.get());
    }

    @PostMapping
    public AlunoDTO create(@RequestBody AlunoInsertDTO novoAluno) {
        return new AlunoDTO(alunoRepo.save(new Aluno(novoAluno)));
    }

    @PutMapping("/{id}")
    public AlunoDTO update(@PathVariable long id, @RequestBody AlunoInsertDTO update) {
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

    @DeleteMapping("/{id}")
    public void remove(@PathVariable long id) {
        if (!alunoRepo.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Aluno não encontrado"
            );
        }

        alunoRepo.deleteById(id);
    }

}
