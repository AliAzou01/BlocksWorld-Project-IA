package cp;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

import modelling.Constraint;
import modelling.Variable;

public class BacktrackSolver extends AbstractSolver{
    
    public BacktrackSolver(Set<Variable> variables, Set<Constraint> constraints){
        super(variables, constraints);
    }

    @Override
    public Map<Variable,Object> solve(){
        Map<Variable,Object> initialPartiel = new HashMap<>();
        LinkedList<Variable> unssignableVariables = new LinkedList<>(variables);
        return Bt(initialPartiel,unssignableVariables);
    }

    public Map<Variable,Object> Bt(Map<Variable,Object> initialPartiel,LinkedList<Variable> unssignableVariables){

        if (unssignableVariables.isEmpty()) {
            return new HashMap<>(initialPartiel);
        }
        Variable xi = unssignableVariables.pop();

        for (Object vi  : xi.getDomain()) {
            Map<Variable,Object> newInitialPartiel = new HashMap<>(initialPartiel);
            newInitialPartiel.put(xi,vi);
            
            //vérifie si cette nouvelle affectation partielle est cohérente
            if (isConsistent(newInitialPartiel)) {
                Map<Variable,Object> R = Bt(newInitialPartiel,unssignableVariables);
                if (R != null) {
                    return R;
                }
            }
        }
        unssignableVariables.push(xi);
        return null;

    }

    public String toString() {
        String st="";
        st+="BacktrackSolver{\n";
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
