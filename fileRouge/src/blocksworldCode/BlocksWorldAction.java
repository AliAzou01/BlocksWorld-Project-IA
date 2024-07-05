package blocksworldCode;

import java.util.*;
import planning.*;
import modelling.BooleanVariable;
import modelling.Variable;

public class BlocksWorldAction {
    private int nbBlocks, nbPiles;
    public Set<Action> actions;
    private BlocksWorld blocksWorld;

    public BlocksWorldAction(int nbBlocks, int nbPiles) {
        if(nbBlocks>0){
            if(nbPiles<=0){
                throw new IllegalArgumentException("nombre de pile invalid");
            }
        }
        blocksWorld = new BlocksWorld(nbBlocks, nbPiles);
        this.nbBlocks = nbBlocks;
        this.nbPiles = nbPiles;
        actions = new HashSet<>();
    }

    public Set<Action> getActions() {
        return actions;
    }

    public void setActions(Set<Action> actions) {
        this.actions = actions;
    }

    public Set<Action> getBActions() {
        int cout = 1;

        Map<Integer, Variable> on_bMap = blocksWorld.getOn_bMap();
        Map<Integer, BooleanVariable> fixed_bMap = blocksWorld.getFixed_bMap();
        Map<Integer, BooleanVariable> free_pMap = blocksWorld.getFree_pMap();

        // ***Type-1
        for (int a = 0; a < nbBlocks; a++) {
            for (int b = 0; b < nbBlocks; b++) {
                for (int c = 0; c < nbBlocks; c++) {
                    if (a != b && b != c && c != a) {
                        Map<Variable, Object> prec1 = new HashMap<>();
                        Map<Variable, Object> effet1 = new HashMap<>();
                        Variable fixed_a = fixed_bMap.get(a);
                        Variable fixed_c = fixed_bMap.get(c);
                        prec1.put(fixed_a, false);
                        prec1.put(fixed_c, false);
                        prec1.put(on_bMap.get(a), b);

                        Variable on_a = on_bMap.get(a);
                        Variable fixed_b = fixed_bMap.get(b);

                        effet1.put(on_a, c);
                        effet1.put(fixed_b, false);
                        effet1.put(fixed_c, true);

                        BasicAction basicAction1 = new BasicAction(prec1, effet1, cout);
                        actions.add(basicAction1);
                    }
                }
            }
        }

        // ***Type-2
        for (int a = 0; a < nbBlocks; a++) {
            for (int b = 0; b < nbBlocks; b++) {
                for (int p = (-nbPiles); p < 0; p++) {
                    if (a != b) {
                        Map<Variable, Object> prec2 = new HashMap<>();
                        Map<Variable, Object> effet2 = new HashMap<>();
                        Variable free_P = free_pMap.get(p);
                        prec2.put(fixed_bMap.get(a), false);
                        prec2.put(free_P, true);
                        prec2.put(on_bMap.get(a), b);

                        effet2.put(on_bMap.get(a), p);
                        effet2.put(fixed_bMap.get(b), false);
                        effet2.put(free_pMap.get(p), false);

                        BasicAction basicAction2 = new BasicAction(prec2, effet2, cout);
                        actions.add(basicAction2);

                    }
                }
            }
        }
        
        // ***Type-3
        for (int a = 0; a < nbBlocks; a++) {
            for (int b = 0; b < nbBlocks; b++) {
                for (int p = (-nbPiles); p < 0; p++) {
                    if (a != b) {
                        Map<Variable, Object> prec3 = new HashMap<>();
                        Map<Variable, Object> effet3 = new HashMap<>();

                        prec3.put(fixed_bMap.get(a), false);
                        prec3.put(fixed_bMap.get(b), false);
                        prec3.put(on_bMap.get(a), p);

                        effet3.put(on_bMap.get(a), b);
                        effet3.put(fixed_bMap.get(b), true);
                        effet3.put(free_pMap.get(p), true);

                        BasicAction basicAction3 = new BasicAction(prec3, effet3, cout);
                        actions.add(basicAction3);

                    }
                }
            }
        }

        // ***Type-4
        for (int a = 0; a < nbBlocks; a++) {
            for (int p = (-nbPiles); p < 0; p++) {
                for (int pPrime = (-nbPiles); pPrime < 0; pPrime++) {
                    if (p != pPrime) {
                        Map<Variable, Object> prec4 = new HashMap<>();
                        Map<Variable, Object> effet4 = new HashMap<>();
                        prec4.put(fixed_bMap.get(a), false);
                        prec4.put(free_pMap.get(pPrime), true);
                        prec4.put(on_bMap.get(a), p);

                        effet4.put(on_bMap.get(a), pPrime);
                        effet4.put(free_pMap.get(pPrime), false);
                        effet4.put(free_pMap.get(p), true);

                        BasicAction basicAction4 = new BasicAction(prec4, effet4, cout);
                        actions.add(basicAction4);
                    }
                }
            }
        }
        return actions;
    }
}