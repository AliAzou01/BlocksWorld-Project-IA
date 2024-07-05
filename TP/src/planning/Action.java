package planning;


import modelling.Variable;
import java.util.Map;

public interface Action{
    public boolean isApplicable(Map<Variable,Object> etat);
    public Map<Variable,Object> successor(Map<Variable,Object> etat1);
    public int getCost();   
}



