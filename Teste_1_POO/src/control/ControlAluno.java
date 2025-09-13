package control;

import java.util.ArrayList;
import model.Aluno;

public class ControlAluno {
   ArrayList<Aluno> alunos = new ArrayList<>();
   
   
    public void cadastroAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    public boolean excluirAluno(String nome) {
        for (Aluno aluno :alunos){
            if(aluno.getNome().equalsIgnoreCase(nome)){
            alunos.remove(aluno);
            return true;
            }
        }
        return false;
    }
}
