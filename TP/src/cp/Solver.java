package cp;

import java.util.Map;
import modelling.Variable;


public interface Solver {
    /**
     * chereche les solutions possible d'un problème .
     * 
     * @return Map<Variable, Object> Une carte contenant les solutions aux variables du problème.
     */
    public Map<Variable, Object> solve();
}