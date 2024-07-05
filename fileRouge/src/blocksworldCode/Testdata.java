package blocksworldCode;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import modelling.BooleanVariable;


public class Testdata {
    private Set<BooleanVariable> booleanVariables;
    private int nbBlocks,nbPiles;

    public Testdata(int nbBlocks, int nbPiles){
        this.nbBlocks=nbBlocks;
        this.nbPiles=nbPiles;
        booleanVariables =new HashSet<>();

        for (int i = 0; i < nbBlocks; i++) {
            for (int j = 0; j < nbBlocks; j++) { 
                BooleanVariable var=new BooleanVariable("on_"+i+","+j);
                booleanVariables.add(var);
            }
        }

        for (int i = 0; i < nbBlocks; i++) {
            for (int p = (-nbPiles); p < 0; p++) { 
                BooleanVariable var=new BooleanVariable("on_table"+i+","+p);
                booleanVariables.add(var);
            }
        }

        for (int i = 0; i < nbBlocks; i++) {
            BooleanVariable var=new BooleanVariable("fixed_"+i);
            booleanVariables.add(var);
        }
         
        for (int i = (-nbPiles); i < 0; i++) {
            BooleanVariable var=new BooleanVariable("free_"+i);
            booleanVariables.add(var);
        }
    }

    public Set<BooleanVariable> getBooleanVariables() {
        return booleanVariables;
    }

    public void setBooleanVariables(Set<BooleanVariable> booleanVariables) {
        this.booleanVariables = booleanVariables;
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

    public Set<BooleanVariable> getlist(List<List<Integer>> state){
        Set<BooleanVariable> booleanVariables=new HashSet<>();
        int blockCurrent=0;
            for (int p = 0; p < state.size(); p++) {
                int tmp_p=-p;
                if(state.get(p).isEmpty()){
                    BooleanVariable var1=new BooleanVariable("free_"+tmp_p);
                    booleanVariables.add(var1);//lui  donner true
                }else{

                    for (int b = blockCurrent; b < state.get(p).size(); b++){
                        if(b==blockCurrent+state.get(p).size()-1){
                            BooleanVariable var2=new BooleanVariable("fixed_"+(state.get(p).size()-1));
                            booleanVariables.add(var2);//lui donner falss
                        }else{
                            BooleanVariable var2=new BooleanVariable("fixed_"+(b));
                            booleanVariables.add(var2);//lui donner true
                        }

                        if(b==blockCurrent){
                            BooleanVariable var=new BooleanVariable("on_table"+b+","+tmp_p);
                            booleanVariables.add(var);//si le bolock est le premir dans la liste donc il est sur la table donc on le donne true 
                        }else{
                            BooleanVariable var=new BooleanVariable("on_table"+b+","+tmp_p);
                            booleanVariables.add(var);//si le bolock n'est le premir dans la liste donc il est pas sur la table donc on le donne false

                            BooleanVariable var2=new BooleanVariable("on_"+(b)+","+(b-1));
                            booleanVariables.add(var2);//chaque bolck est psé sur le block d'avant dans une pile 
                        }
 

                    }
                    blockCurrent+=state.get(p).size();
                }
            }
        return booleanVariables;
    }

    @Override
    public String toString() {
        System.out.println("--le monde--");
        String st="";
        int tmp=0;
        for (BooleanVariable booleanVariable : booleanVariables) {
           st+="le nome "+tmp+":"+booleanVariable.getName();
           st+="est son domaine :"+booleanVariable.getDomain();
           st+="\n";
           tmp++;
        }
        return st;
    }

}
