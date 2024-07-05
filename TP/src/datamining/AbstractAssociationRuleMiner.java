package datamining;
import java.util.HashSet;
import java.util.Set;
import modelling.BooleanVariable;

public abstract class AbstractAssociationRuleMiner implements AssociationRuleMiner{
    protected BooleanDatabase database;


    public AbstractAssociationRuleMiner(BooleanDatabase database) {
        this.database = database;   
    }


    @Override
    public BooleanDatabase getDatabase() {
        return this.database;
    }
    //cette fonction est utilisée pour déterminer la fréquence d'apparition d'un ensemble spécifique d'items dans une collection d'itemsets,
    public static float frequency(Set<BooleanVariable> items, Set<Itemset> itemsets) {
        for (Itemset itemset : itemsets) {
            if (itemset.getItems().equals(items)) {
                return itemset.getFrequency();
            }
        }
        throw new IllegalArgumentException("l'ensemble <items> n'appartient pas a l'ensemble <itemsets>");
    }

    // elle indique la probabilité que la conclusion soit vraie lorsque la prémisse est vraie.
    public static float confidence(Set<BooleanVariable> premise, Set<BooleanVariable> conclusion, Set<Itemset> itemsets) {
        
       Set<BooleanVariable> combine = new HashSet<>(premise);
       combine.addAll(conclusion);

        float frequencyPremise = frequency(premise, itemsets);
        float frequencyCombine = frequency(combine, itemsets);
        //pour eviter la division par 0
        if (frequencyPremise == 0) {
            return 0;
        }

        return frequencyCombine / frequencyPremise;
    }

    public String toString() {
        String st = "AbstractAssociationRuleMiner{\n";
            st += "database=" + database + "\n";
            st += "}\n";
        return st;
    }

}
