package cp;

import java.util.Map;
import java.util.Set;

import modelling.Variable;

public class DomainSizeVariableHeuristic implements VariableHeuristic {
    private boolean most;

    public DomainSizeVariableHeuristic(boolean most) {
        this.most = most;
    }


    @Override
    public Variable best(Set<Variable> variables, Map<Variable, Set<Object>> domains) {
        Variable bestVariable = null;
        if(!variables.isEmpty()){
            if(most){//on charche la variable qui a le plus grand domaine
                int bestSize = 0;
                for (Variable variable : variables) {
                    int size = domains.get(variable).size();
                    if(size > bestSize){
                        bestVariable = variable;
                        bestSize = size;
                    }
                }
            }else{//on charche la variable qui a le plus petit domaine
                int bestSize = Integer.MAX_VALUE ;
                for (Variable variable : variables) {
                    int size = domains.get(variable).size();
                    if (size < bestSize) {
                        bestVariable = variable;
                        bestSize = size;
                    }
                }
                

            }

        }
        
        return bestVariable;
    }

    public String toString() {
        return "DomainSizeVariableHeuristic{" +"most= " + most +"}\n";
    }
}

