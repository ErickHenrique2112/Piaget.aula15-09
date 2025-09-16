package ApiPiaget.Service;

import ApiPiaget.Repository.AlunoRepository;
import Model.Aluno;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class AlunoService {
    private final AlunoRepository repository;

    public AlunoService(AlunoRepository repository) {
        this.repository = repository;
    }


    public List<Aluno> listaDeAlunos(){
        return repository.findAll();
    }

    public Aluno salvarNovoAluno(Aluno dadosAluno){
        return repository.save(dadosAluno);
    }

    public void excluirAluno(long id){
        repository.deleteById(id);

    }


    public Aluno buscarAlunoId(Long id){;
        return repository.findById(id).orElse(null);

    }

}
