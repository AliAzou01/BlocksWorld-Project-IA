package blocksworldCode;

import java.util.Map;

import modelling.Variable;
import planning.Heuristic;

public class Heuristic1 implements Heuristic{
    Map<Variable, Object> etatFinale;
    public Heuristic1 (Map<Variable, Object> etatFinale){
        this.etatFinale=etatFinale;
    }
    
    @Override
    public float estimate(Map<Variable, Object> etat) {
        float estimation = 0;
        for (Map.Entry<Variable, Object> entry : etatFinale.entrySet()) {
            Variable currentVariable = entry.getKey();
            Object valeurFinale = entry.getValue();
            Object currentValue = etat.get(currentVariable);

            if (!valeurFinale.equals(currentValue)) {
                estimation++;
            }
        }
        return estimation;
    }
}