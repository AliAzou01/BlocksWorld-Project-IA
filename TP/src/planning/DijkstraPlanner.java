package planning;

import java.util.*;
import modelling.Variable;


public class DijkstraPlanner implements Planner{

    private Map<Variable, Object> initialState;
    private Set<Action> actions;
    private Goal goal;
    private boolean activateCounter = false;
    private int countNode;

    public DijkstraPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal ){
        this.initialState = initialState;
        this.goal = goal;
        this.actions = actions;
    }

    @Override
    public List<Action> plan() {
        Map<Map<Variable, Object>, Action> plan = new HashMap<>();
        Map<Map<Variable,Object>, Double> distance = new HashMap<>();
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();

        if (activateCounter) {
            countNode = 0;
        }

        Set<Map<Variable, Object>> goals=new HashSet<>();

        Map<Variable, Object> state=getInitialState();

        father.put(state,null);
        distance.put(state,0.0);

        Set<Map<Variable, Object>> open = new HashSet<>();
        open.add(state);

        while(!open.isEmpty()){
            if (activateCounter) {
                countNode++;
            }
            Map<Variable, Object> instantiation= argmin(distance,open);
            open.remove(instantiation);

            if(getGoal().isSatisfiedBy(instantiation)){
                goals.add(instantiation);
            }
            for(Action action : getActions()){
                if (action.isApplicable(instantiation)) {
                    Map<Variable, Object> nextState = action.successor(instantiation);
                    if(!distance.containsKey(nextState)){
                        distance.put(nextState,(double)Integer.MAX_VALUE);

                    }
                    if(distance.get(nextState)>distance.get(instantiation) + action.getCost()){
                        distance.put(nextState,(distance.get(instantiation)+action.getCost()));
                        father.put(nextState,instantiation);
                        plan.put(nextState,action);
                        open.add(nextState);
                    }
                }
            }

        }
        if(goals.isEmpty()){
            return null;
        }else{
           return getDijkstraPlan(goals,father,plan,distance);
        }

    }

    // public List<Action> getDijkstraPlan(Set<Map<Variable, Object>> goals, Map<Map<Variable, Object>, Map<Variable, Object>> father, Map<Map<Variable, Object>, Action> plan, Map<Map<Variable, Object>, Double> distance) {
    //     List<Action> dijkstraPlan = new ArrayList<>();
        

    //     Map<Variable, Object> bestGoal = null;
    //     double bestGoalDistance = Double.POSITIVE_INFINITY;
        
    //     for (Map<Variable, Object> goal : goals) {
    //         if (distance.containsKey(goal) && distance.get(goal) < bestGoalDistance) {
    //             bestGoal = goal;
    //             bestGoalDistance = distance.get(goal);
    //         }
    //     }
        

    //     if (bestGoal == null) {
    //         return null;
    //     }

    //     Map<Variable, Object> currentState = bestGoal;
        
    //     while (currentState != null) {
    //         Action action = plan.get(currentState);
    //         if (action != null) {
    //             dijkstraPlan.add(action);
    //         }
    //         currentState = father.get(currentState);
    //     }
        

    //     Collections.reverse(dijkstraPlan);
        
    //     return dijkstraPlan;
    // }


    public List<Action> getDijkstraPlan(Set<Map<Variable, Object>> goals, Map<Map<Variable, Object>, Map<Variable, Object>> father, Map<Map<Variable, Object>, Action> plan, Map<Map<Variable, Object>, Double> distance) {
        Queue<Action> DIJ_plan = new LinkedList<>();
        Map<Variable, Object> bestGoal = argmin(distance,goals);
        while (father.get(bestGoal) != null) {
            DIJ_plan.add(plan.get(bestGoal));
            bestGoal = father.get(bestGoal);

        };
        List<Action> list = new ArrayList<>(DIJ_plan);
        Collections.reverse(list);
        return list;

    }




    public Map<Variable, Object> argmin(Map<Map<Variable, Object>, Double> listDistance,Set<Map<Variable, Object>> open){
        Map<Variable, Object> nearState=getInitialState();//juste pour l initialisation!!!!
        Double distance= (double) Integer.MAX_VALUE;

        for (Map.Entry<Map<Variable, Object>, Double> liste: listDistance.entrySet()) {
            if(liste.getValue()<distance && open.contains(liste.getKey())){
                distance=liste.getValue();
                nearState=liste.getKey();
            }
        }
        return nearState;
    }

    
    @Override
    public Map<Variable, Object> getInitialState() {
        return this.initialState;
    }

    @Override
    public Set<Action> getActions() {
        return this.actions;
    }

    @Override
    public Goal getGoal() {
        return this.goal;
    }

    public void activateNodeCount(boolean activate) {
        this.activateCounter = activate;
    }

    public int getCountNode(){
        return this.countNode;
    }
}