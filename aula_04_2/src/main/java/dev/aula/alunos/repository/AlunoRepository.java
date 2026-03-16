package dev.aula.alunos.repository;

import dev.aula.alunos.model.Aluno;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AlunoRepository {

    private List<Aluno> alunos = new ArrayList<>();

    private Long gerarProximoId() {
        return alunos.stream()
                .mapToLong(Aluno::getId)
                .max()
                .orElse(0) + 1;
    }

    public AlunoRepository() {
        alunos.add(new Aluno(1L,"João","joao@email.com","Engenharia"));
        alunos.add(new Aluno(2L,"Maria","maria@email.com","Direito"));
        alunos.add(new Aluno(3L,"Pedro","pedro@email.com","Medicina"));
    }

    public List<Aluno> findAll() {
        return alunos;
    }

    public void save(Aluno aluno) {

        if (aluno.getId() == null) {

            aluno.setId(gerarProximoId());
            alunos.add(aluno);

        } else {

            for (int i = 0; i < alunos.size(); i++) {

                if (alunos.get(i).getId().equals(aluno.getId())) {
                    alunos.set(i, aluno);
                    return;
                }

            }

            alunos.add(aluno);
        }

    }

    public void deleteById(Long id) {
        alunos.removeIf(a -> a.getId().equals(id));
    }

    public Aluno buscarPorId(Long id) {

        return alunos.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}