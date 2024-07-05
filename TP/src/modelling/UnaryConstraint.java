package modelling;




import java.util.*;


public class UnaryConstraint implements Constraint {
    private final Variable v;
    private final Set<Object> S;

    public UnaryConstraint(Variable v, Set<Object> S) {
        this.v = v;
        this.S = S;
    }

    @Override
    public Set<Variable> getScope() {
        Set<Variable> scope = new HashSet<>();
        scope.add(v);
        return scope;
    }

    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> instantiation) {
        if (!instantiation.containsKey(v)) {
            throw new IllegalArgumentException("L'instanciation ne donne pas une valeur à la variable du scope de la contrainte.");
        }
        
        	// Vérifier que S est un sous-ensemble du domaine de v
        if (!v.getDomain().containsAll(S)) {
            throw new IllegalArgumentException("L'ensemble S n'est pas un sous-ensemble du domaine de la variable.");
        }

        Object value = instantiation.get(v);
        return S.contains(value);
    }
}
