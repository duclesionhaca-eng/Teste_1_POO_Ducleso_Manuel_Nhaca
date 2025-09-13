/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import java.util.ArrayList;
import model.Professor;

/**
 *
 * @author Admin
 */
public class ControlProfessor {
   ArrayList<Professor> professores = new ArrayList<>();
   
   
    public void cadatrarGato(Professor professor) {
        professores.add(professor);
    }

    public boolean excluirgato(String nome) {
        for (Professor professor :professores){
            if(professor.getNome().equalsIgnoreCase(nome)){
            professores.remove(professor);
            return true;
            }
        }
        return false;
    }  
}
