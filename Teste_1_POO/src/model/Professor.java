package model;

/**
 *
 * @author Admin
 */
public class Professor extends Pessoa {
   private String disciplina;
   private String nivelAcaemico;
   private String salario;
   private String regime;

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public String getNivelAcaemico() {
        return nivelAcaemico;
    }

    public void setNivelAcaemico(String nivelAcaemico) {
        this.nivelAcaemico = nivelAcaemico;
    }

    public String getSalario() {
        return salario;
    }

    public void setSalario(String salario) {
        this.salario = salario;
    }

    public String getRegime() {
        return regime;
    }

    public void setRegime(String regime) {
        this.regime = regime;
    }
   
}
