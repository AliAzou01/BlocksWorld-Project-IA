package cp;

import modelling.Variable;
import modelling.Constraint;

import java.util.*;

public class MACSolver extends AbstractSolver {

    private Map<Variable, Set<Object>> domainEvolution;

    public MACSolver(Set<Variable> variables, Set<Constraint> constraints) {
        super(variables, constraints);
        domainEvolution = initialisationDomain(variables);
    }

    private Map<Variable, Set<Object>> initialisationDomain(Set<Variable> variables) {
        Map<Variable, Set<Object>> domaineInitial = new HashMap<>();
        for (Variable var : variables) {
            domaineInitial.put(var, new HashSet<>(var.getDomain()));
        }
        return domaineInitial;
    }

    @Override
    public Map<Variable, Object> solve() {
        System.out.println(this.toString());
        LinkedList<Variable> unsignighedVar = new LinkedList<>(variables);
        return MAC(new HashMap<>(), unsignighedVar, domainEvolution);
    }

    // ici on préféré d'utiliser une "LinkedList" au lieu de"ArrayList"
    // comme type d'ensemble des variable instancier car elle est plus rapide pour
    // l'ajout et avec moi de cout compléxité
    public Map<Variable, Object> MAC(Map<Variable, Object> assignementPartiel, LinkedList<Variable> unsignighedVar,Map<Variable, Set<Object>> domainEvolution) {
        if (unsignighedVar.isEmpty()) {
            return assignementPartiel;

        } else {

            ArcConsistency arcCons = new ArcConsistency(constraints);
            if (!arcCons.ac1(domainEvolution)) {
                return null;
            }
            //l'extraction du premier element de la liste
            Variable xi = unsignighedVar.poll();
            for (Object vi : domainEvolution.get(xi)) {
                Map<Variable, Object> nouvelAssignement = new HashMap<>(assignementPartiel);
                nouvelAssignement.put(xi, vi);

                if (isConsistent(nouvelAssignement)) {
                    Map<Variable, Object> result = MAC(nouvelAssignement, unsignighedVar, domainEvolution);
                    if (result != null) {
                        return result;
                    }
                }
            }
            unsignighedVar.add(xi);
            return null;
        }

    }



    public String toString() {
        String st="";
        st+="MACSolver{\n";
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

            domainEvolution = initialisationDomain(variables);
            st+="domainEvolution={";
            for (Variable variable : variables) {
                st+=" "+variable+" ";
            }
            st+="}\n";


        st+="}";
        return st;
    }

}