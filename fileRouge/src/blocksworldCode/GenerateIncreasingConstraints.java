package blocksworldCode;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import modelling.*;

public class GenerateIncreasingConstraints {
    public int nbBlocks;
    public  int nbPiles;
    private Set<Constraint> regularConstraints;
    private BlocksWorld blocksWorld;
    public GenerateIncreasingConstraints(int nbBlocks, int nbPiles) {
        if(nbBlocks>0){
            if(nbPiles<=0){
                throw new IllegalArgumentException("nombre de pile invalid");
            }
        }
        blocksWorld=new BlocksWorld(nbBlocks, nbPiles);
        this.nbBlocks=nbBlocks;
        this.nbPiles=nbPiles;
        regularConstraints=new HashSet<>();
    }

    public Set<Constraint> getIncreasingConstraints(){
        Map<Integer,Variable> on_bMap=blocksWorld.getOn_bMap();

        Set<Object> basic_domain=new HashSet<>();
        for(int i=(-nbPiles);i<0;i++){
            basic_domain.add(i);
        }

        for (int a = 0; a < nbBlocks; a++) {
            for (int b =0; b <nbBlocks; b++) {
                Variable on_a=on_bMap.get(a);
                Set<Object> b_block=Set.of(b);
                
                Set<Object> domain_b=new HashSet<>(basic_domain);
                //si a est sur b donc le domaine de b sera que les blocks inferieur à a 
                for (int i = 0; i < a; i++) {
                    domain_b.add(i);
                }
                
                Implication implication=new Implication(on_a, b_block, on_a, domain_b);
                regularConstraints.add(implication);
            }
        }
        return regularConstraints;
    }
}


