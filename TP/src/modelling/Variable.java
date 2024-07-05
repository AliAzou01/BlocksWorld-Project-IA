package modelling;
import java.util.*;

public class Variable {

    private String nom;
    private Set<Object> domaine;

    public Variable (String nom, Set<Object> domaine ){
        this.nom = nom;
        this.domaine = domaine;

    }

    @Override
    public boolean equals(Object obj){
        if (obj instanceof Variable) {
            return  this.nom.equals(((Variable) obj).getName());
        }
        return false;
       
    } 

    @Override
    public int hashCode(){
        return this.nom.hashCode();
    } 

    public String getName(){
        return this.nom;
    }

    public Set<Object> getDomain(){
        return this.domaine;
    }

    public String toString() {
        return "Variable{" +
                "nom='" + nom + '\'' +
                ", domaine=" + domaine +
                '}';
    }
}