package cp;

import java.util.*;

import modelling.Constraint;
import modelling.Variable;

public class HeuristicMACSolver extends AbstractSolver {

    public VariableHeuristic variableHeuristic;
    public ValueHeuristic valueHeuristic;
    public Set<Variable> variables;
    public Set<Constraint> constraints;
    public Map<Variable, Set<Object>> domains;

    public HeuristicMACSolver(Set<Variable> variables, Set<Constraint> constraints, VariableHeuristic variableHeuristic, ValueHeuristic valueHeuristic) {
        super(variables, constraints);
        this.variableHeuristic = variableHeuristic;
        this.valueHeuristic = valueHeuristic;
        this.variables = new HashSet<>(variables);
        this.domains = initialisationDomain(variables);
    }

    //on crée une map associant chaque variable a son domaine 
    private Map<Variable, Set<Object>> initialisationDomain(Set<Variable> variables) {
        Map<Variable, Set<Object>> domaineInitial = new HashMap<>();
        for (Variable var : variables) {
            Set<Object> DomainOfVar=new HashSet<>(var.getDomain());
            domaineInitial.put(var,DomainOfVar );
        }
        return domaineInitial;
    }

    public Map<Variable, Object> solve() {
        Map<Variable, Object> partialAssignment = new HashMap<>();
        return MAC(partialAssignment, variables,domains);
    }

    private Map<Variable, Object> MAC(Map<Variable, Object> partialAssignment, Set<Variable> unassignedVariables, Map<Variable, Set<Object>> evolutionDomains) {

        //condition d'arret de nos apelle récur
        if (unassignedVariables.isEmpty()) {
            return partialAssignment;
        }
        //sélection de la prochaine variable non assignée en utilisant l'heuristique de variable.
        Variable nextVariable = variableHeuristic.best(unassignedVariables, evolutionDomains);
        Set<Object> nextVariableDomain=new HashSet<>();
        if(nextVariable != null){
            // sii la prochaine variable est valide(non null), on récupère son domaine à partir des domaines disponibles
            nextVariableDomain = evolutionDomains.get(nextVariable);
        }
        List<Object> orderedValues=new ArrayList<>();

        // si le domaine de la prochaine variable est défini on utilise l'heuristique de valeur pour ordonner les valeurs du domaine.
        if (nextVariableDomain!=null) {
            orderedValues = valueHeuristic.ordering(nextVariable, nextVariableDomain);
        }

        if(!orderedValues.isEmpty()){
            for (Object value : orderedValues) {
                partialAssignment.put(nextVariable, value);

                if (isConsistent(partialAssignment)) {
                    unassignedVariables.remove(nextVariable);
                    evolutionDomains.remove(nextVariable);
                    // recursion pour continuer la recherche.
                    Map<Variable, Object> assignment = MAC(partialAssignment, new HashSet<>(unassignedVariables), new HashMap<>(evolutionDomains));
                    if (assignment!=null) {
                        // si une solution est trouvée on vas la renvoyer.
                        return assignment;
                    }
                    unassignedVariables.add(nextVariable);
                    evolutionDomains.put(nextVariable, new HashSet<>(orderedValues)); // réinitialisation du domaine en cas d'échec de la recherche
                }

                partialAssignment.remove(nextVariable);
            }
        }

        return null;
    }
}
