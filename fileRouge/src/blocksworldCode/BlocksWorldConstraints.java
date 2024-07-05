package blocksworldCode;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import modelling.*;

public class BlocksWorldConstraints {
    private int nbBlocks,nbPiles;
    public Set<Constraint> constraints;
    private BlocksWorld blocksWorld;

    public BlocksWorldConstraints(int nbBlocks, int nbPiles){
        if(nbBlocks>0){
            if(nbPiles<=0){
                throw new IllegalArgumentException("nombre de pile invalid");
            }
        }
        blocksWorld=new BlocksWorld(nbBlocks, nbPiles);
        this.nbBlocks=nbBlocks;
        this.nbPiles=nbPiles;
        constraints=new HashSet<>();
    }

    public int getNbBlocks() {
        return nbBlocks;
    }
    public void setNbBlocks(int nbBlocks) {
        this.nbBlocks = nbBlocks;
    }
    public int getNbPiles() {
        return nbPiles;
    }
    public void setNbPiles(int nbPiles) {
        this.nbPiles = nbPiles;
    }
    
    public Set<Constraint> getConstraints(){
        Map<Integer,Variable> on_bMap=blocksWorld.getOn_bMap();
        Map<Integer,BooleanVariable> fixed_bMap=blocksWorld.getFixed_bMap();
        Map<Integer,BooleanVariable> free_pMap=blocksWorld.getFree_pMap();

        // Contrainte 1: Pour chaque couple de blocs différents {b, b′}, les variables onb et onb′ ne peuvent pas prendre la même valeur.
        for (int i = 0; i < nbBlocks; i++) {
            for (int j = i + 1; j < nbBlocks; j++) {
                Variable on_b=on_bMap.get(i);
                Variable on_bprime = on_bMap.get(j);
                DifferenceConstraint constraint=new DifferenceConstraint(on_b,on_bprime);
                constraints.add(constraint);
            }
        }

        // Contrainte 2: Pour chaque couple de blocs {b, b′}, si la variable onb a la valeur b′, alors la variable fixedb′ doit avoir la valeur true.
        for (int i = 0; i < nbBlocks; i++) {
            for (int j = 0; j < nbBlocks; j++) {
                Variable on_b=on_bMap.get(i);
                Variable fixed_bprime=fixed_bMap.get(j);

                Set<Object> bPrime=Set.of(j);
                Set<Object> domain_bprime=Set.of(true);

                Implication implication=new Implication(on_b,bPrime, fixed_bprime,domain_bprime);
                constraints.add(implication);
            }
        }

        // Contrainte 3: Pour chaque bloc b et pour chaque pile p, si la variable onb a la valeur −(p + 1), alors la variable freep doit avoir la valeur false.
        for (int i = 0; i < nbBlocks; i++) {
            for (int j = 1; j <= nbPiles; j++) {
                Variable on_b=on_bMap.get(i);
                Set<Object> pile=Set.of(-j);
                
                Variable free_p=free_pMap.get(-j);
                Set<Object> domain_p=Set.of(false);

                Implication implication=new Implication(on_b,pile, free_p,domain_p);
                constraints.add(implication);
            }
        }
        return constraints;
    }
}
