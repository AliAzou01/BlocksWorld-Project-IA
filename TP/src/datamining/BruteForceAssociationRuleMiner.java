package datamining;

import java.util.Set;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import modelling.BooleanVariable;

public class BruteForceAssociationRuleMiner extends AbstractAssociationRuleMiner {

    public BruteForceAssociationRuleMiner(BooleanDatabase database) {
        super(database);
    }

    public static Set<Set<BooleanVariable>> allCandidatePremises(Set<BooleanVariable> items) {
        Set<Set<BooleanVariable>> candidates = new HashSet<>();
        int n = items.size();

        // generer tous les sous ensembles de taille 1 à n-1
        for (int i = 1; i < n; i++) {
            Set<Set<BooleanVariable>> subsetsI = generateSubsetsWithSize(new ArrayList<>(items), i);
            candidates.addAll(subsetsI);
        }

        return candidates;
    }

    // cette methode nous permet générer des sous-ensembles d'une taille donnée en utilisant
    // un apple a une autre methode auxiliaire
    private static Set<Set<BooleanVariable>> generateSubsetsWithSize(List<BooleanVariable> items, int size) {
        Set<Set<BooleanVariable>> subsets = new HashSet<>();
        generateSubsets(items, 0, size, new HashSet<>(), subsets);
        return subsets;
    }

    
    private static void generateSubsets(List<BooleanVariable> items, int start, int size, Set<BooleanVariable> current, Set<Set<BooleanVariable>> subsets) {
        // si current atteint la taille de l'ensemble désirer, une copie de current est ajouter a subsets
        // et la methode se termine 
        if (current.size() == size) {
            subsets.add(new HashSet<>(current));
            return;
        }

        for (int i = start; i < items.size(); i++) {
            current.add(items.get(i));
            generateSubsets(items, i + 1, size, current, subsets);
            //apres l'appel a la fonction recursive l'element est retirer de l'ensemble current
            //(c'est un retour en arriere ou un callback)
            current.remove(items.get(i)); 
        }
    }

    @Override
    public Set<AssociationRule> extract(float minFrequency, float minConfidence) {
        Set<AssociationRule> associationRules = new HashSet<>();
        
        Apriori apriori = new Apriori(getDatabase());
        //cette methode nous revois un itemSets frequant dans la base de donnée 
        //avec frequence >= minFrequency 
        Set<Itemset> frequentItemsets = apriori.extract(minFrequency);
        

        for (Itemset itemset : frequentItemsets) {

            Set<BooleanVariable> allSet = itemset.getItems();

            //on genere toute les combinaisons possible des premise(en d'autre terme tous sous ensemble)
            Set<Set<BooleanVariable>> candidatePremises = allCandidatePremises(allSet);
            for (Set<BooleanVariable> premise : candidatePremises) {
                Set<BooleanVariable> conclusion = new HashSet<>(allSet);
                conclusion.removeAll(premise);
                //si tous les items sont dans la premise 
                if (conclusion.isEmpty()) {
                    continue;
                }

                float confidence = confidence(premise, conclusion, frequentItemsets);
                
                if (confidence >= minConfidence) {
                    AssociationRule rule = new AssociationRule(premise, conclusion, itemset.getFrequency(), confidence);
                    associationRules.add(rule);
                }
            }
        }
        return associationRules;
    }

    public String toString() {
        String  st = "BruteForceAssociationRuleMiner{\n";
                    st += "database=" + database + "\n";
                st += "}";
        return st;
    }

}
