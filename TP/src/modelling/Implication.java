
package modelling;



import java.util.*;


public class Implication implements Constraint {
    private final Variable v1;
    private final Set<Object> S1;
    private final Variable v2;
    private final Set<Object> S2;

    public Implication(Variable v1, Set<Object> S1, Variable v2, Set<Object> S2) {
        this.v1 = v1;
        this.S1 = S1;
        this.v2 = v2;
        this.S2 = S2;
    }

    @Override
    public Set<Variable> getScope() {
        Set<Variable> scope = new HashSet<>();
        scope.add(v1);
        scope.add(v2);
        return scope;
    }

    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> instantiation) {
        if (!instantiation.containsKey(v1) || !instantiation.containsKey(v2)) {
            throw new IllegalArgumentException("L'instanciation ne donne pas une valeur à chaque variable du scope de la contrainte.");
        }

        Object value1 = instantiation.get(v1);
        Object value2 = instantiation.get(v2);

        // Si v1 prend une valeur dans S1
        if (S1.contains(value1)) {
            // Alors v2 doit prendre une valeur dans S2
            return S2.contains(value2);
        }

        // Si v1 ne prend pas une valeur dans S1, alors la contrainte est automatiquement satisfaite
        return true;
    }

    @Override
    public String toString() {
        String st="";
        st+="Implication :{";
        st+="V1:"+v1;
        st+="  S1:{";
        for (Object object : S1) {
            st+=object+",";
        }
        st+="}  \n=>  ";
        st+="V2:"+v2;
        st+="  \nS2:{";
        for (Object object : S1) {
            st+=object+",";
        }
        st+="}\n}";

        return st;
    }
}




