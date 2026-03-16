package dev.aula.alunos.controller;

import dev.aula.alunos.model.Aluno;
import dev.aula.alunos.service.AlunoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @GetMapping
    public String listar(Model model) {

        model.addAttribute("alunos", alunoService.listarTodos());
        model.addAttribute("aluno", new Aluno());

        return "alunos/lista";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Aluno aluno) {

        alunoService.salvar(aluno);

        return "redirect:/alunos";
    }

    @GetMapping("/novo")
    public String novoAluno(Model model) {

        model.addAttribute("aluno", new Aluno());

        return "alunos/formulario";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {

        alunoService.excluir(id);

        return "redirect:/alunos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        Aluno aluno = alunoService.buscarPorId(id);

        model.addAttribute("aluno", aluno);

        return "alunos/formulario";
    }
}
