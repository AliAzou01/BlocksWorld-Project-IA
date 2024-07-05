package blocksworldCode;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import modelling.BooleanVariable;
import modelling.Variable;
public class BlocksWorld {
     
    private int nbBlocks,nbPiles;
    private Set<Object> basique_domain;

    private Map<Integer,Variable> on_bMap;
    private Map<Integer,BooleanVariable> fixed_bMap;
    private Map<Integer,BooleanVariable> free_pMap;

    private Set<Variable> variables;
    public BlocksWorld(int nbBlocks, int nbPiles) {
        if(nbBlocks>0){
            if(nbPiles<=0){
                throw new IllegalArgumentException("nombre de pile invalid");
            }
        }
        this.nbBlocks=nbBlocks;
        this.nbPiles=nbPiles;
        on_bMap=new HashMap<>();
        fixed_bMap=new HashMap<>();
        free_pMap=new HashMap<>();
        variables=new HashSet<>();

        basique_domain=new HashSet<>();
        for(int i=(-nbPiles);i<nbBlocks;i++){
            basique_domain.add(i);
        }

        for (int i = 0; i < nbBlocks; i++) {
            Set<Object> domain=new HashSet<>(basique_domain);
            domain.remove(i);
            Variable var=new Variable(("on_"+i),domain);
            on_bMap.put(i,var);
            variables.add(var);
        }
        

        for (int i = 0; i < nbBlocks; i++) {
            BooleanVariable var=new BooleanVariable("fixed_"+i);
            fixed_bMap.put(i,var);
            variables.add(var);
        }
        

        for (int i = (-nbPiles); i < 0; i++) {
            BooleanVariable var=new BooleanVariable("free_"+i);
            free_pMap.put(i,var);
            variables.add(var);
        }
        
    }

    public int getNbBlocks() {
        return nbBlocks;
    }

    public int getNbPiles() {
        return nbPiles;
    }

    public void setNbBlocks(int nbBlocks) {
        this.nbBlocks = nbBlocks;
    }

    public void setNbPiles(int nbPiles) {
        this.nbPiles = nbPiles;
    }

    public Map<Integer, Variable> getOn_bMap() {
        return on_bMap;
    }

    public void setOn_bMap(Map<Integer, Variable> on_bMap) {
        this.on_bMap = on_bMap;
    }

    public Map<Integer, BooleanVariable> getFixed_bMap() {
        return fixed_bMap;
    }

    public void setFixed_bMap(Map<Integer, BooleanVariable> fixed_bMap) {
        this.fixed_bMap = fixed_bMap;
    }

    public Map<Integer, BooleanVariable> getFree_pMap() {
        return free_pMap;
    }

    public void setFree_pMap(Map<Integer, BooleanVariable> free_pMap) {
        this.free_pMap = free_pMap;
    }

    public Set<Variable> getVariables() {
        return variables;
    }

    public void setVariables(Set<Variable> variables) {
        this.variables = variables;
    }

    @Override
    public String toString() {
        System.out.println("--le monde--");

        String st="les variable{";
        for (Variable variable : variables) {
            st+=variable+"\n";
        }
        st+="}";
        return st;
    }
}