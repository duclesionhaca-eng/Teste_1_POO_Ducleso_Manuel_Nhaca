package model;

/**
 *
 * @author Admin
 */
public class Aluno extends Pessoa {

   
    
    private String numMatricula;
    private String curso;
    private String anoIngresso;
    private String bolsa;
    private double media;
    

    public double getMedia() {
        return media;
    }

    public void setMedia(double media) {
        this.media = media;
    }

    public String getNumMatricula() {
        return numMatricula;
    }

    public void setNumMatricula(String numMatricula) {
        this.numMatricula = numMatricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getAnoIngresso() {
        return anoIngresso;
    }

    public void setAnoIngresso(String anoIngresso) {
        this.anoIngresso = anoIngresso;
    }

    public String getBolsa() {
        return bolsa;
    }

    public void setBolsa(String bolsa) {
        this.bolsa = bolsa;
    }
    
    public static void bolseiro(double media){
    if (media >= 17){
    
    }
    
    }
    
}
