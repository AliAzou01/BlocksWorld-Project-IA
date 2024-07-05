package datamining;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

import modelling.BooleanVariable;

public class Apriori extends AbstractItemsetMiner {
    public Apriori(BooleanDatabase database) {
        super(database);
    }

    //cette fonction nous retourne un ensemble d'elements frequent dans la base de donnee
    //en utilisant un seuil de frequence minimum
    @Override
    public Set<Itemset> extract(float seuilMinimum) {
        Set<Itemset> frequentItemsets = new HashSet<>();
        List<SortedSet<BooleanVariable>> itemSetInKLevel = new ArrayList<>();

        
        Set<Itemset> itemsetsSingletons = frequentSingletons(seuilMinimum);
        //ajouter les singletons frequents aux ensembles frequents et prepares pour 
        //le prochain niveau de combinaison.
        frequentItemsets.addAll(itemsetsSingletons);

        for (Itemset itemset : itemsetsSingletons) {
            //c'est pour rien de le faire puisq singleton contien toujours un sel element 
            SortedSet<BooleanVariable> singleton = new TreeSet<>(AbstractItemsetMiner.COMPARATOR);
            //Avec les deux ligne qui ce suit on convertie(cast) le type de itemset.getItems() d'un set de BV à une aray de BV 
            //puisq on peut pas on peut pas réqupiréer un elemtn dans un set avec get(index)
            List<BooleanVariable> itemList = new ArrayList<>(itemset.getItems());
            singleton.add(itemList.get(0));
            itemSetInKLevel.add(singleton);
        }
        
        //on continue tant quu'il y'as des ensemble a examiner a un certain niveau k
        while (!itemSetInKLevel.isEmpty()) {
            //Un HashSet pour les ensembles combiné provisoirement est 
            //preparé pour stocker les nouveaux ensembles generer en combinant les ensembles de k elements
            Set<SortedSet<BooleanVariable>> tentativeSets = new HashSet<>();

            for (int i = 0; i < itemSetInKLevel.size(); i++) {
                for (int j = i + 1; j < itemSetInKLevel.size(); j++) {
                    SortedSet<BooleanVariable> combined = combine(itemSetInKLevel.get(i), itemSetInKLevel.get(j));
                    if (combined != null) {
                        tentativeSets.add(combined);
                    }
                }
            }
            tentativeSets = filterTentativeSets(tentativeSets, itemSetInKLevel);
            
            for (SortedSet<BooleanVariable> candidate : tentativeSets) {
                float frequency = frequency(new HashSet<>(candidate));
                //System.out.println("frecence"+frequency);
                if (frequency >= seuilMinimum) {
                    //System.out.println(frequency);
                    //System.out.println(seuilMinimum);
                    //System.out.println("fréquence valid");
                    frequentItemsets.add(new Itemset(new HashSet<>(candidate), frequency));
                }
            }

            itemSetInKLevel = new ArrayList<>(tentativeSets);
            
        }

        return frequentItemsets;
    }


    //ici dans cette fonction on elimine les ensemble qui ont des sous ensemble non Frequent
    private Set<SortedSet<BooleanVariable>> filterTentativeSets(Set<SortedSet<BooleanVariable>> tentativeSets, List<SortedSet<BooleanVariable>> prevLevelItemsets) {
        Set<SortedSet<BooleanVariable>> filteredtentSet = new HashSet<>();

        for (SortedSet<BooleanVariable> part : tentativeSets) {
            if (allSubsetsFrequent(part, prevLevelItemsets)) {
                filteredtentSet.add(part);
            }
        }
        return filteredtentSet;
    }
    //trouver tous les ensemble d'un seul element qui ont une frequence supérieur ou egale au seuilMin
    public Set<Itemset> frequentSingletons(float frequency) {
        Set<Itemset> singletonsItems = new HashSet<>();
        Set<BooleanVariable> items = this.getDatabase().getItems();
        for (BooleanVariable item : items) {
            Set<BooleanVariable> singletons = new HashSet<>();
            singletons.add(item);
            //determiner le nombre de fois l'item apprait dans l'enseble des interaction
            float freq = frequency(singletons);
            if (freq >= frequency) {
                singletonsItems.add(new Itemset(singletons, freq));
            }
        }
        return singletonsItems;
    }

    public static SortedSet<BooleanVariable> combine(SortedSet<BooleanVariable> itemset1, SortedSet<BooleanVariable> itemset2) {
        //la version d'avant on tests l'égalité de taille des deux itmes on a oublier que il sont déjas vérifier que sont des singleton donc de taile=1
        if (itemset1.isEmpty() || itemset2.isEmpty() || itemset1.equals(itemset2)) {
            return null;
        }
        //on convertie les deux SortedSet en list pour facilité l'accéeca un element via un index
        List<BooleanVariable> list1 = new ArrayList<>(itemset1);
        List<BooleanVariable> list2 = new ArrayList<>(itemset2);

        // pour vérifier cette condition "les deux ensembles aient les mêmes k − 1 premiers items"on fait
        for (int i = 0; i < list1.size()-1; i++) {
            if (!list1.get(i).equals(list2.get(i))) {
                return null;
            }
        }

        SortedSet<BooleanVariable> ensembleFinal = new TreeSet<>(AbstractItemsetMiner.COMPARATOR);
        ensembleFinal.addAll(itemset1);
        ensembleFinal.addAll(itemset2);

        return ensembleFinal;
    }
    //ensembleItem est ensemble pour lequel on veut vérifier si tout ses sous ensemble son frequent
    //collectionEsembleItem c'est une collection representant les ensemble frequents connus deja
    public static boolean allSubsetsFrequent(Set<BooleanVariable> ensembleItem, Collection<SortedSet<BooleanVariable>> collectionEsembleItem) {
        for (BooleanVariable item : ensembleItem) {
            SortedSet<BooleanVariable> subset = new TreeSet<>(AbstractItemsetMiner.COMPARATOR);
            subset.addAll(ensembleItem);
            subset.remove(item);

            //Si au moins un sous ensemble n'est pas trouver
            //cela signifie que ensembleItem contient au moins un sous ensemble non frequent donc false
            if (!collectionEsembleItem.contains(subset)) {
                return false;
            }
        }
        return true;
    }


    public String toString() {
        String st = "Apriori{\n";
                st += "database=" + database + "\n";
            st += "}";
        return st;
    }


  
}