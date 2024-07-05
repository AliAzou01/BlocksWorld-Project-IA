package cp;

import java.util.Map;
import java.util.Set;

import modelling.Variable;
import modelling.Constraint;

public abstract class  AbstractSolver implements Solver{

    protected Set<Variable> variables;
    protected Set<Constraint> constraints;

    public AbstractSolver( Set<Variable> variables, Set<Constraint> constraints){
        this.variables = variables;
        this.constraints = constraints;
    }


    //une fonction qui indique si l'affectation satisfait toutes les contraintes.
    public boolean isConsistent(Map<Variable,Object> variablePartiel){
        for(Constraint c: constraints){
            if (variablePartiel.keySet().containsAll(c.getScope())) {
                if (!c.isSatisfiedBy(variablePartiel)) {
                    return false;
                }
            }
        }
        return true;
    }


    public String toString() {
        String st="";
        st+="AbstractSolver{\n";
            st+="variables={";
            for (Variable variable : variables) {
                st+=" "+variable+" ";
            }
            st+="}\n";

            st+="constraints={";
            for (Constraint constraint : constraints) {
                st+=" "+constraint+" ";
            }
            st+="}\n";
        st+="}";
        return st;
    }
    
}
