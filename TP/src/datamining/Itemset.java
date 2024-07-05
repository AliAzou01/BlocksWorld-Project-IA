package datamining;
import java.util.Set;
import modelling.BooleanVariable;

public class Itemset {
    private Set<BooleanVariable> items;
    private float frequency;

    public Itemset(Set<BooleanVariable> items, float frequency) {
        //System.out.println( frequency );
        //pour s'assurer que la fréquence est valide
        if (frequency < 0.0f || frequency > 1.0f) {
            throw new IllegalArgumentException("la frequence est hors interval [0,1]");
        }
        this.items = items;
        this.frequency = frequency;
    }

    public Set<BooleanVariable> getItems() {
        return items;
    }

    public float getFrequency() {
        return frequency;
    }

    public String toString() {
        String st = "Itemset{\n";
        st += "items={";
                for (BooleanVariable item : items) {
                    st += "  " + item+ "  ";
                }
            st += "}\n";

            st += "frequency=  " +(float)frequency+ "\n";
            
            
        st += "}";
        return st;
    }
}