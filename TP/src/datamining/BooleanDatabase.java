package datamining;
import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;
import modelling.BooleanVariable;



public class BooleanDatabase{

    private List<Set<BooleanVariable>> transactions;
    public Set<BooleanVariable> items;

    public BooleanDatabase(Set<BooleanVariable> items){
        this.items=new  HashSet<>(items);
        this.transactions = new ArrayList<>();
    }

    public void add(Set<BooleanVariable> transaction) {
        transactions.add(transaction);
        //transactions.add(transaction);
    }

    public Set<BooleanVariable> getItems() {
        return items;
    }

    public List<Set<BooleanVariable>> getTransactions() {
        return transactions;
    }

    public String toString() {
        String st = "BooleanDatabase{\n";
            st += "items={";
                    for (BooleanVariable item : items) {
                        st += " " + item+ " ";
                    }
            st += "}\n";
        
            st += "transactions={\n";
                for (Set<BooleanVariable> transaction : transactions) {
                    st += "{";
                    for (BooleanVariable item : transaction) {
                    st += " " +item + " ";
                    }
                    st += "}\n";
                }
            st += "}\n";
    
        st += "}";
        return st;
    }
}