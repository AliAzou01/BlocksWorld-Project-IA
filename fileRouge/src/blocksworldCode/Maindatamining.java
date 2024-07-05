package blocksworldCode;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import bwgeneratordemo.Demo;
import datamining.Apriori;
import datamining.AssociationRule;
import datamining.BooleanDatabase;
import datamining.BruteForceAssociationRuleMiner;
import datamining.Itemset;
import modelling.BooleanVariable;

public class Maindatamining {
    public static void main(String[] args) {
        // création de la base de donné
        BlocksWorldExtractionInformations blocksWorldExtractionInformations = new BlocksWorldExtractionInformations(5,3);
        System.out.println(blocksWorldExtractionInformations.getBooleanVariables().size());
        BooleanDatabase db = new BooleanDatabase(blocksWorldExtractionInformations.getBooleanVariables());

        List<List<Integer>> list=new ArrayList<>();
        List<Integer> l1=new ArrayList<>();
        List<Integer> l2=new ArrayList<>();
        List<Integer> l3=new ArrayList<>();
        list.add(l1);
        list.add(l2);
        list.add(l3);
        list.get(0).add(0);
        list.get(0).add(1);
        list.get(0).add(2);
        list.get(2).add(3);list.get(2).add(4);list.get(2).add(5);
        //Set<BooleanVariable> instance = blocksWorldExtractionInformations.listeOfListToSetBV(list);

       // System.out.println(instance);
        Random random = new Random();
        for (int i = 0; i < 10000; i++) {
            // Drawing a state at random
            List<List<Integer>> state = Demo.getState(random);
            // Converting state to instance
            Set<BooleanVariable> instance = blocksWorldExtractionInformations.listeOfListToSetBV(state);
            // Adding state to database
            db.add(instance);
        }
        System.out.println("j'ai créé la BD");
        System.out.println("la taille de la BD est : " + db.getItems().size());
        System.out.println("nombre de tronsaction  : " + db.getTransactions().size());

        System.out.println("----------------execution de Appriory ---------------------");
        Apriori apriori = new Apriori(db);
        float frecence = (float) 2/3;
        Set<Itemset> extractionApreiorie = apriori.extract(frecence);
        System.out.println("le nombre des item que satisfait la fréquence  " + extractionApreiorie.size());

        System.out.println(" ------------- les Itemset qui ont une fréquence supirieur ou égale à: " + frecence+ " -------------");
        for (Itemset itemset : extractionApreiorie) {
            System.out.println(itemset);
        }

        System.out.println("----------------execution de BruteForceAssociationRuleMiner ---------------------");
        BruteForceAssociationRuleMiner bruteForceAssociationRuleMiner=new BruteForceAssociationRuleMiner(db);
        float frecence2=(float)2/3;
        float confiance=(float)95/100;
        Set<AssociationRule>extractionBf=bruteForceAssociationRuleMiner.extract(frecence,confiance);
        System.out.println("le nombre des association règle qui satisfait lafréquence et la confiance "+extractionBf.size());

        System.out.println(" ------------- les règle d'association qui ont une féquece plus que: "+frecence2+" et la confiance donné: "+confiance+" -------------");
        for (AssociationRule associationRule : extractionBf) {
            System.out.println(associationRule);
        }
    }
}
