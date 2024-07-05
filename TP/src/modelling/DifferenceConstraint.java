package modelling;


import java.util.*;

public class DifferenceConstraint implements Constraint{
    public static final Object SOME_SPECIFIC_VALUE = 3; 
    public Variable v1,v2;
    
    public DifferenceConstraint(Variable v1, Variable v2){
        this.v1 = v1;
        this.v2 = v2;
    }

    public Set<Variable> getScope(){
        Set<Variable> v = new HashSet<>();
        v.add(v1);
        if (v2 != null) {
            v.add(v2);
        }
        
        return v;
    }
    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> var) {
        if(this.getScope().size() == 0){
            return true;
        }else if (this.getScope().size() == 1) {
            //Variable v1 = getScope().iterator().next();
            if (!var.containsKey(v1)) {
                throw new IllegalArgumentException("Pas d'instance pour " + v1);
            }
            Object value = var.get(v1);
            
            return value.equals(SOME_SPECIFIC_VALUE); 
        } 
        else if (this.getScope().size() == 2) {
            
            if (!var.containsKey(v1) || !var.containsKey(v2)) {
                throw new IllegalArgumentException("Pas d'instance pour " + v1 + " ou " + v2);
            }
            Object valeur1 = var.get(v1);
            Object valeur2 = var.get(v2);
            return !valeur1.equals(valeur2);
        } 
        else {
            throw new IllegalArgumentException("Taille de contrainte non supportée");
        }
    }
    @Override
    public String toString() {
        String st="";
        st+="DifferenceConstraint{";
        st+="V1: "+v1;
        st+="\n";
        st+="V2: "+v2;
        st+="}";
        return st;

    }

}