package control;

import java.util.ArrayList;
import model.Turma;

public class ControlTurma {
    ArrayList<Turma> turmas = new ArrayList<>();
   
   
    public void cadatrarGato(Turma turma) {
        turmas.add(turma);
    }

    public boolean excluirgato(String nome) {
        for (Turma aluno :turmas){
            if(aluno.getNome().equalsIgnoreCase(nome)){
            turmas.remove(aluno);
            return true;
            }
        }
        return false;
    } 
}
