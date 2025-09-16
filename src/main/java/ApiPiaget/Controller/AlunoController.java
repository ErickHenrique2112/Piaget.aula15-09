package ApiPiaget.Controller;

import ApiPiaget.Service.AlunoService;
import Model.Aluno;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aluno")
public class AlunoController {

    private final AlunoService service;

    public AlunoController(AlunoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Aluno> encontrarlistadeAluno(){
        return service.listaDeAlunos();
    }

    @PatchMapping
    public Aluno criarNovoAluno(@RequestBody Aluno novoAluno){
        return service.salvarNovoAluno(service.salvarNovoAluno(novoAluno));

    }


}
