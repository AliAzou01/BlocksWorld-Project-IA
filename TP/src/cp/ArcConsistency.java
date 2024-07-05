package cp;

import modelling.Constraint;
import modelling.Variable;
import java.util.*;

public class ArcConsistency {

    protected Set<Constraint> constraints;

    public ArcConsistency(Set<Constraint> constraints) {
        constraintValide(constraints);
        this.constraints = constraints;
    }

    //Elle teste la validité tous les contraintes passé en paramètre (que des contrainte unaire ou binaire)
    public void constraintValide(Set<Constraint> constraints) {
        for (Constraint c : constraints) {
            Set<Variable> scope = c.getScope();
            if (scope.size() < 1 || scope.size() > 2) {
                throw new IllegalArgumentException("Le scope n'est pas valide");
            }
        }
    }

    //cette méthode extrait les contraintes unaires de l'ensemble de contraintes fourni
    public Set<Constraint> constraintUnaire(Set<Constraint> constraints) {
        Set<Constraint> unaryConstraints = new HashSet<>();
        for (Constraint c : constraints) {
            if (c.getScope().size() == 1) {
                unaryConstraints.add(c);
            }
        }
        return unaryConstraints;
    }

    //cette méthode extrait les contraintes binaire de l'ensemble de contraintes fourni
    public Set<Constraint> constraintBinaire(Set<Constraint> constraints) {
        Set<Constraint> binaryConstraint = new HashSet<>();
        for (Constraint c : constraints) {
            if (c.getScope().size() == 2) {
                binaryConstraint.add(c);
            }
        }
        return binaryConstraint;
    }
    //
    public boolean enforceNodeConsistency(Map<Variable, Set<Object>> domains) {
        Set<Constraint> unaryConstraints = constraintUnaire(constraints);

        for (Variable x : domains.keySet()) {
            //création d'une corbelle 
            Set<Object> valuesToRemove = new HashSet<>();
            Set<Object> ensemble_domains = new HashSet<>(domains.get(x));

            for (Object val : ensemble_domains) {
                for (Constraint c : unaryConstraints) {
                    if (c.getScope().contains(x)) {
                        Map<Variable, Object> allocation = new HashMap<>();
                        allocation.put(x, val);

                        if (!c.isSatisfiedBy(allocation)) {
                            //a chaque fois une variable non satisfaite on l'ajoute à la corbelle 
                            valuesToRemove.add(val);
                            break;
                        }
                    }
                }
            }
            //Nous vidons la corbeille à chaque fois 
            domains.get(x).removeAll(valuesToRemove);
        }

        for (Variable x : domains.keySet()) {
            if (domains.get(x).isEmpty()) {
                return false;
            }
        }

        return true;
    }

    public boolean revise(Variable variable1, Set<Object> domain1, Variable variable2, Set<Object> domain2) {
        boolean Del = false;// Variable de contrôle pour indiquer si une suppression a eu lieu

        // Obtenir les contraintes binaires
        Set<Constraint> constraintBinaire = constraintBinaire(constraints);

        //Copie du domaine de variable1 pour éviter la modification directe(mesure de sécurité)
        Set<Object> domain1Copy = new HashSet<>(domain1);

        for (Object valeur1 : domain1Copy) {
            boolean variable = false;
            for (Object valeur2 : domain2) {
                boolean toutSatisfait = true;
                //  parcourire  les contraintes binaires.
                for (Constraint constraint : constraintBinaire) {
                    Set<Variable> scope = constraint.getScope();
                    // on vérifie  si la contrainte implique les deux variables 
                    if (scope.contains(variable1) && scope.contains(variable2)) {
                        Map<Variable, Object> NewMap = new HashMap<>();
                        NewMap.put(variable1, valeur1);
                        NewMap.put(variable2, valeur2);

                        // on vérifie  si la contrainte est satisfaitte par la nouvelle affectation
                        if (!constraint.isSatisfiedBy(NewMap)) {
                            toutSatisfait = false;
                            break;
                        }
                    }
                }
                // si toutes les contraintes sont satisfaites donc la valeur de variable est valide.
                if (toutSatisfait) {
                    variable = true;
                    break;
                }
            }
            // Si aucune valeur de variable2 ne satisfait les contraintes avec variable1on  supprime la valeur de variable1 du domaine
            if (!variable) {
                domain1.remove(valeur1); 
                Del = true;// on indique que on a fait une suprission
            }
        }
        return Del;
    }

    public boolean ac1(Map<Variable, Set<Object>> Domaine) {
        if (!enforceNodeConsistency(Domaine)) {
            return false;
        }
        boolean change;//variable pour suivre si des modification ont été apportées aux domaines des variables ou pas 
        do {
            change = false;
            for (Variable var1 : Domaine.keySet()) {
                for (Variable var2 : Domaine.keySet()) {
                    //on vérifie dabord que les deux variable sont pas les memes puis 
                    if (!var1.equals(var2) && revise(var1, Domaine.get(var1), var2, Domaine.get(var2))) {//onn appele revise  supprimer les valeurs incohérentes des domaines des deux variables
                        change = true;
                    }
                }
            }
        } while (change);

        for (Variable x : Domaine.keySet()) {
            if (Domaine.get(x).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        String st="";
        st+="ArcConsistency{\n";
            st+="constraints={";
            for (Constraint constraint : constraints) {
                st+=" "+constraint+" ";
            }
            st+="}\n";
        st+="}";
        return st;
    }
}

