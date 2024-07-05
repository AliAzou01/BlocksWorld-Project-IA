package cp;

import java.util.Map;
import java.util.Set;

import modelling.Variable;
import modelling.Constraint;

public class NbConstraintsVariableHeuristic implements VariableHeuristic {

    public Set<Constraint> constraints;
    public boolean most;
    

    public NbConstraintsVariableHeuristic(Set<Constraint> constraints, boolean most) {
        this.constraints = constraints;
        this.most = most;
    }


    @Override
    public Variable best(Set<Variable> variables, Map<Variable, Set<Object>> domains) {
        Variable bestVariable = null;
        
            if(most){//si on veut routurne la variable la plus répité dans les contrainte
                int bestCount = 0;
                for (Variable variable : variables) {
                    if(constraints==null){//si on a pas de contrainte on return la première variable de la liste des variables 
                        return variable;
                    }
                    int count = countConstraintsContainingVariable(variable);
                    if(count >= bestCount){//on met ajoure la bonnne variable avec sa frécance de répition 
                        bestVariable = variable;
                        bestCount = count;
                    }
                }
            }else{//si on veut routurne la variable la moin répité dans les contrainte
                int bestCount = Integer.MAX_VALUE ;
                for (Variable variable : variables) {
                    if(constraints==null){
                        return variable;
                    }
                    int count = countConstraintsContainingVariable(variable);
                    if (count < bestCount) {
                        bestVariable = variable;
                        bestCount = count;
                    }
                }
                

            }
        return bestVariable;
    }
    //méthode pour compté nombre de contrainte ou il exicte cette variable 
    private int countConstraintsContainingVariable(Variable variable) {
        int count = 0;
        for (Constraint constraint : constraints) {
            if (constraint.getScope().contains(variable)) {
                count++;
            }
        }
        return count;
    }

    public String toString() {
        String st="";
        st+="NbConstraintsVariableHeuristic{\n";
            st+="constraints={";
            for (Constraint constraint : constraints) {
                st+=" "+constraint+" ";
            }
            st+="}\n";
            st+="most={"+most+"}\n";
        st+="}";
        return st;
    }
}
    

