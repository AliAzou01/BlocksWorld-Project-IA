package blocksworldCode;

import java.awt.Dimension;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.JFrame;

import bwmodel.*;
import bwui.*;
import modelling.Variable;
import planning.*;


public class MainGui {
    public static void main(String[] args) {
        System.out.println("--------------- Gui ---------------");
        Map<Variable, Object> mondeInitiale = new HashMap<>();
        BlocksWorld blocksWorld = new BlocksWorld(5, 3);
        Set<Variable> variables = blocksWorld.getVariables();

        for (Variable variable : variables) {
            System.out.println(variable);
        }

        for (Variable variable : variables) {
            // on_b
            if (variable.getName().equals("on_0")) {
                mondeInitiale.put(variable, -2);
            }
            if (variable.getName().equals("on_1")) {
                mondeInitiale.put(variable, -3);
            }
            if (variable.getName().equals("on_2")) {
                mondeInitiale.put(variable, 1);
            }
            if (variable.getName().equals("on_3")) {
                mondeInitiale.put(variable, 2);
            }
            if (variable.getName().equals("on_4")) {
                mondeInitiale.put(variable, 0);
            }

            // free_p
            if (variable.getName().equals("free_-1")) {
                mondeInitiale.put(variable, true);
            }
            if (variable.getName().equals("free_-2")) {
                mondeInitiale.put(variable, false);
            }
            if (variable.getName().equals("free_-3")) {
                mondeInitiale.put(variable, false);
            }

            // fixed_b
            if (variable.getName().equals("fixed_0")) {
                mondeInitiale.put(variable, true);
            }
            if (variable.getName().equals("fixed_1")) {
                mondeInitiale.put(variable, true);
            }
            if (variable.getName().equals("fixed_2")) {
                mondeInitiale.put(variable, true);
            }
            if (variable.getName().equals("fixed_3")) {
                mondeInitiale.put(variable, false);
            }
            if (variable.getName().equals("fixed_4")) {
                mondeInitiale.put(variable, false);
            }
        }

        System.out.println("la taille de notre mondeInitiale (nbr variables)" + mondeInitiale.size());

        Map<Variable, Object> mondeFinale = new HashMap<>();
        for (Variable variable : variables) {
            // on_b
            if (variable.getName().equals("on_0")) {
                mondeFinale.put(variable, 4);
            }
            if (variable.getName().equals("on_1")) {
                mondeFinale.put(variable, 3);
            }
            if (variable.getName().equals("on_2")) {
                mondeFinale.put(variable, 1);
            }
            if (variable.getName().equals("on_3")) {
                mondeFinale.put(variable, -3);
            }
            if (variable.getName().equals("on_4")) {
                mondeFinale.put(variable, -2);
            }

            // free_p
            if (variable.getName().equals("free_-1")) {
                mondeFinale.put(variable, true);
            }
            if (variable.getName().equals("free_-2")) {
                mondeFinale.put(variable, false);
            }
            if (variable.getName().equals("free_-3")) {
                mondeFinale.put(variable, false);
            }

            // fixed_b
            if (variable.getName().equals("fixed_0")) {
                mondeFinale.put(variable, false);
            }
            if (variable.getName().equals("fixed_1")) {
                mondeFinale.put(variable, true);
            }
            if (variable.getName().equals("fixed_2")) {
                mondeFinale.put(variable, false);
            }
            if (variable.getName().equals("fixed_3")) {
                mondeFinale.put(variable, true);
            }
            if (variable.getName().equals("fixed_4")) {
                mondeFinale.put(variable, true);
            }
        }

        BlocksWorldAction blocksWorldAction = new BlocksWorldAction(5, 3);
        Set<Action> actions = blocksWorldAction.getBActions();
        // for (Action action : actions) {
        // System.out.println(action);
        // }
        System.out.println("nombre d'action " + actions.size());
        BasicGoal basicGoal = new BasicGoal(mondeFinale);

        // Avec BFS planer
        BFSPlanner bfsPlanner = new BFSPlanner(mondeInitiale, actions, basicGoal);
        List<Action> planBfs = bfsPlanner.plan();
        System.out.println("le nombre d'action planBfs : " + planBfs.size());

        // Avec DFS planer
        DFSPlanner dfsPlanner = new DFSPlanner(mondeInitiale, actions, basicGoal);
        List<Action> planDfs = dfsPlanner.plan();
        System.out.println("le nombre d'action planDfs  : " + planDfs.size());

        // Avec Djiksra
        DijkstraPlanner dijkstraPlanner = new DijkstraPlanner(mondeInitiale, actions, basicGoal);
        List<Action> plandijkstra = dijkstraPlanner.plan();
        System.out.println("le nombre d'action plandijkstra : " + plandijkstra.size());

        // Avec Astar
        Heuristic1 heuristic1 = new Heuristic1(mondeFinale);
        AStarPlanner aStarPlanner = new AStarPlanner(mondeInitiale, actions, basicGoal, heuristic1);
        List<Action> planaStar = aStarPlanner.plan();
        System.out.println("le nombre d'action planaStar  : " + planaStar.size());

        System.out.println("pour l'instant tous vas bien");





        // // Building state
        // int n=5;//nb de blocks
        // BWStateBuilder<Integer> builder = BWStateBuilder.makeBuilder(n); 
        // for (int b = 0; b < n; b++) {
        //     Variable onB = blocksWorld.getOn_bMap().get(b); // get instance of Variable for "on_b"
        //     int under = (int) mondeInitiale.get(onB);
        //     if (under >= 0) { // if the value is a block (as opposed to a stack)
        //         builder.setOn(b, under);
        //     }
        // }
        // BWState<Integer> state = builder.getState();
        // // Displaying

        // BWIntegerGUI gui = new BWIntegerGUI(n);
        // JFrame frame = new JFrame("Etat Initiale");
        // frame.setPreferredSize(new Dimension(450, 400)); 
        // frame.add(gui.getComponent(state)); 
        // frame.pack();
        // frame.setVisible(true);

        int n=5;//nombre de block
        BWIntegerGUI gui = new BWIntegerGUI(n);
        JFrame frame = new JFrame("Etat Current");
        frame.setPreferredSize(new Dimension(450, 400));
        BWState<Integer> bwState = makeBWState(mondeFinale,blocksWorld);
        BWComponent<Integer> component = gui.getComponent(bwState); frame.add(component);
        frame.pack(); frame.setVisible(true);

        // Playing plan
        Map<Variable,Object> mondeCurrent;
        for (Action a: planaStar) {
        try { Thread.sleep(2_000); }
        catch (InterruptedException e) { e.printStackTrace(); } 
        mondeCurrent=a.successor(mondeInitiale); 
        component.setState(makeBWState(mondeCurrent,blocksWorld));
        mondeInitiale=mondeCurrent;
        }
        System.out.println("Simulation of plan: done.");
    }

    public static BWState<Integer> makeBWState(Map<Variable,Object> mondeCurrent,BlocksWorld blocksWorld){
        int n =blocksWorld.getNbBlocks();
        BWStateBuilder<Integer> builder = BWStateBuilder.makeBuilder(n);
        for (int b = 0; b < n; b++) {
            Variable onB = blocksWorld.getOn_bMap().get(b); // get instance of Variable for "on_b"
            int under = (int) mondeCurrent.get(onB);
            if (under >= 0) { // if the value is a block (as opposed to a stack)
                builder.setOn(b, under);
            }
        }
        BWState<Integer> state = builder.getState();
        return state;
    }
}
