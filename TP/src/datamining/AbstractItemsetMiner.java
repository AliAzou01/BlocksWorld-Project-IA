package datamining;

import java.util.Comparator;
import java.util.Set;
import modelling.BooleanVariable;

public abstract class AbstractItemsetMiner implements ItemsetMiner{
    
    public BooleanDatabase database;
    public static final Comparator<BooleanVariable> COMPARATOR =(var1, var2) -> var1.getName().compareTo(var2.getName());

    public AbstractItemsetMiner(BooleanDatabase database) {
        this.database = database;
    } 

    public BooleanDatabase getDatabase() {
        return database;
    }

    public  float frequency(Set<BooleanVariable> items) {
        int nombreTransaction = database.getTransactions().size();
        //pour evité la division de 0 (si le nombre de transaction egale à 0 il nous retourne 0)
        if (nombreTransaction == 0) {
            return 0.0f;
        }

        int nbrOccurence = 0;
        //pour obtenier combien de fois l'element specifier apparait dans l'ensmble total de la
        //base de donnee
        for (Set<BooleanVariable> transaction : database.getTransactions()) {
            if (transaction.containsAll(items)) {
                nbrOccurence++;
            }
        }

        float resultat=(((float) nbrOccurence) / nombreTransaction);
        
        return resultat;
    }

    public String toString() {
        String st = "AbstractItemsetMiner{\n";
            st += "database=" + database + "\n";
            st += "}\n";
        return st;
    }
}