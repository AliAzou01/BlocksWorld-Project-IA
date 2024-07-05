package blocksworldCode;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;


import modelling.*;
import planning.*;



public class MainPlanner {
    public static void main(String[] args) {
        // BlocksWorldConstraints bConstraints=new BlocksWorldConstraints(5, 3);
        System.out.println("----------`Planner ---------------");
        BlocksWorld blocksWorld=new BlocksWorld(5, 3);
        Set<Variable> variables=blocksWorld.getVariables();
        // for (Variable variable : variables) {
        //     //System.out.println(variable);
        // }


        //**Monde Initial
        Map<Variable,Object> mondeInitial= new HashMap<>();
        for (Variable variable : variables) {
            //on_b
            if (variable.getName().equals("on_0")) {
                mondeInitial.put(variable,-2);
            }
            if (variable.getName().equals("on_1")) {
                mondeInitial.put(variable,2);
            }
            if (variable.getName().equals("on_2")) {
                 mondeInitial.put(variable,-3);
            }
            if (variable.getName().equals("on_3")) {
                mondeInitial.put(variable,0);
            }
            if (variable.getName().equals("on_4")) {
                mondeInitial.put(variable,1);
            }

            //free_p
            if (variable.getName().equals("free_-1")) {
                mondeInitial.put(variable,true);
            }
            if (variable.getName().equals("free_-2")) {
                mondeInitial.put(variable,false);
            }
            if (variable.getName().equals("free_-3")) {
                mondeInitial.put(variable,false);
            }

            //fixed_b
            if (variable.getName().equals("fixed_0")) {
                mondeInitial.put(variable,true);
            }
            if (variable.getName().equals("fixed_1")) {
                mondeInitial.put(variable,true);
            }
            if (variable.getName().equals("fixed_2")) {
                mondeInitial.put(variable,true);
            }
            if (variable.getName().equals("fixed_3")) {
                mondeInitial.put(variable,false);
            }
            if (variable.getName().equals("fixed_4")) {
                mondeInitial.put(variable,false);
            }
        }



        //**Monde Finale
        Map<Variable,Object> mondeFinale= new HashMap<>();

        for (Variable variable : variables) {
            //on_b
            if (variable.getName().equals("on_0")) {
                mondeFinale.put(variable,4);
            }
            if (variable.getName().equals("on_1")) {
                mondeFinale.put(variable,-1);
            }
            if (variable.getName().equals("on_2")) {
                mondeFinale.put(variable,3);
            }
            if (variable.getName().equals("on_3")) {
                mondeFinale.put(variable,1);
            }
            if (variable.getName().equals("on_4")) {
                mondeFinale.put(variable,-2);
            }

            //free_p
            if (variable.getName().equals("free_-1")) {
                mondeFinale.put(variable,false);
            }
            if (variable.getName().equals("free_-2")) {
                mondeFinale.put(variable,false);
            }
            if (variable.getName().equals("free_-3")) {
                mondeFinale.put(variable,true);
            }

            //fixed_b
            if (variable.getName().equals("fixed_0")) {
                mondeFinale.put(variable,false);
            }
            if (variable.getName().equals("fixed_1")) {
                mondeFinale.put(variable,true);
            }
            if (variable.getName().equals("fixed_2")) {
                mondeFinale.put(variable,false);
            }
            if (variable.getName().equals("fixed_3")) {
                mondeFinale.put(variable,true);
            }
            if (variable.getName().equals("fixed_4")) {
                mondeFinale.put(variable,true);
            }
        }
    
        
        System.out.println("la taille de notre monde (nbr variables)"+mondeFinale.size());
        
        BlocksWorldAction blocksWorldAction=new BlocksWorldAction(5, 3);
        Set<Action> actions=blocksWorldAction.getBActions();
        // for (Action action : actions) {
        //     System.out.println(action);
        // }

        System.out.println("nombre d'action "+actions.size());
        BasicGoal basicGoal=new BasicGoal(mondeFinale);

        //Avec  BFS planer
        long beginBfs = System.nanoTime();
        BFSPlanner bfsPlanner=new BFSPlanner(mondeInitial, actions, basicGoal);
        bfsPlanner.activateNodeCount(true);
        List<Action> planBfs=bfsPlanner.plan();
        long endBfs = System.nanoTime();
        
        System.out.println("le nombre de noeud explorer par BFS est:"+bfsPlanner.getCountNode());
        System.out.println("le nombre d'action planBfs : "+planBfs.size());
        System.out.println("lla method BFS prend : "+(endBfs - beginBfs)/ 1_000_000.0+"ms\n");
        // int i=0;
        // for (Action actionBFS : planBfs) {
        //     i++;
        //     System.out.println("action numuro "+i);
        //     System.out.println(actionBFS);
        // }

        //Avec  DFS planer
        long beginDfs = System.nanoTime();
        DFSPlanner dfsPlanner=new DFSPlanner(mondeInitial, actions, basicGoal);
        dfsPlanner.activateNodeCount(true);
        List<Action> planDfs=dfsPlanner.plan();
        long endDfs = System.nanoTime();
        
        System.out.println("le nombre de noeud explorer par DFS est:"+dfsPlanner.getCountNode());
        System.out.println("le nombre d'action planDfs  : "+planDfs.size());
        System.out.println("lla method Dfs prend : "+(endDfs - beginDfs)/ 1_000_000.0+"ms\n");
        // for (Action actionDfs : planDfs) {
        //     System.out.println(actionDfs);
        // }

        //Avec Djiksra
        long beginDjiksra = System.nanoTime();
        DijkstraPlanner dijkstraPlanner=new DijkstraPlanner(mondeInitial, actions, basicGoal);
        dijkstraPlanner.activateNodeCount(true);
        List<Action> plandijkstra=dijkstraPlanner.plan();
        long endDjiksra = System.nanoTime();
        
        System.out.println("le nombre de noeud explorer par Dijkstra est:"+dijkstraPlanner.getCountNode());
        System.out.println("le nombre d'action plandijkstra : "+plandijkstra.size());
        System.out.println("lla method Djikstra prend : "+(endDjiksra - beginDjiksra)/ 1_000_000.0+"ms\n");
        // for (Action actiondijkstra : plandijkstra) {
        //     System.out.println(actiondijkstra);
        // }

        //Avec Astar
        long beginAstar = System.nanoTime();
        Heuristic1 heuristic1=new Heuristic1(mondeFinale);
        

        AStarPlanner aStarPlanner=new AStarPlanner(mondeInitial, actions, basicGoal,heuristic1);
        aStarPlanner.activateNodeCount(true);
        List<Action> planaStar=aStarPlanner.plan();
        long endAstar = System.nanoTime();
        
        System.out.println("le nombre de noeud explorer par aStarPlanner avec l'heuristique 1 est:"+aStarPlanner.getCountNode());
        System.out.println("le nombre d'action planaStar  : "+planaStar.size());
        System.out.println("lla method Astar avec l'heuristique 1 prend : "+(endAstar - beginAstar)/ 1_000_000.0+"ms\n");

        
        //Avec Astar
        long beginAstar2 = System.nanoTime();
        Heuristic1 heuristic2=new Heuristic1(mondeFinale);

        AStarPlanner aStarPlanner2=new AStarPlanner(mondeInitial, actions, basicGoal,heuristic2);
        aStarPlanner2.activateNodeCount(true);
        List<Action> planaStar2=aStarPlanner2.plan();
        long endAstar2 = System.nanoTime();
        
        System.out.println("le nombre de noeud explorer par aStarPlanner avec l'heuristique 2 est:"+aStarPlanner2.getCountNode());
        System.out.println("le nombre d'action planaStar  : "+planaStar2.size());
        System.out.println("la method Astar avec l'heuristique 2 prend : "+(endAstar2 - beginAstar2)/ 1_000_000.0+"ms\n");


        // for (Action actionaStar : planaStar) {
        //     System.out.println(actionaStar);
        // }
    }
}