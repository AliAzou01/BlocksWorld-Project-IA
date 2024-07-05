package planning;


import java.util.*;
import modelling.Variable;



public class AStarPlanner implements Planner{
    private Map<Variable, Object> initialState;
    private Set<Action> actions;
    private Goal goal;
    private Heuristic heuristic;
    private boolean activateCounter = false;
    private int countNode;
    

    public AStarPlanner(Map<Variable, Object> initialState,Set<Action> actions, Goal goal,Heuristic heuristic ){
        this.initialState = initialState;
        this.goal = goal;
        this.actions = actions;
        this.heuristic = heuristic;
    }

    @Override
    public List<Action> plan(){
        Map<Map<Variable, Object>, Action> plan = new HashMap<>();
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
        Map<Map<Variable,Object>, Float> distance = new HashMap<>();
        Map<Map<Variable,Object>, Float> value = new HashMap<>();

        if (activateCounter) {
            countNode = 0;
        }


        Map<Variable,Object> state = getInitialState();
        father.put(state,null);
        distance.put(state,0.f);

        value.put(state, heuristic.estimate(state));

        Set<Map<Variable,Object>> open = new HashSet<>();
        open.add(state);

        while (!open.isEmpty()) {
            if (activateCounter) {
                countNode++;
            }
            Map<Variable,Object> instantiation = argmin(value,open);//*** */

            if (getGoal().isSatisfiedBy(instantiation)) {
                return getBFSPlan(instantiation, father, plan);//**** */
            }else{
                open.remove(instantiation);
            }
        

            for(Action action : getActions()){
                if (action.isApplicable(instantiation)) { //vérifier si instatiation ou initalState et pour la ligne suivante aussi
                    Map<Variable,Object> next = action.successor(instantiation);
                
                    if (!distance.containsKey(next)) {
                        distance.put(next,Float.MAX_VALUE);
                    }
                    if (distance.get(next) > distance.get(instantiation) + action.getCost()) {
                        distance.put(next, (distance.get(instantiation) + action.getCost())) ;
                        value.put(next,(distance.get(next) + heuristic.estimate(next)));
                        father.put(next,instantiation);
                        plan.put(next, action);
                        open.add(next);
                    }
                }
            }
        }
            return null;

    } 

    public Map<Variable, Object> argmin(Map<Map<Variable, Object>, Float> listValue,Set<Map<Variable, Object>> open){
        Map<Variable, Object> nearState=getInitialState();
        Float distance= Float.MAX_VALUE;

        for (Map.Entry<Map<Variable, Object>, Float> liste: listValue.entrySet()) {
            if(liste.getValue()<distance && open.contains(liste.getKey())){
                distance=liste.getValue();
                nearState=liste.getKey();
            }
        }
        return nearState;
    }

    public List<Action> getBFSPlan(Map<Variable, Object> goal, Map<Map<Variable, Object>, Map<Variable, Object>> father, Map<Map<Variable, Object>, Action> plan) {
        Queue<Action> BFSPlan = new LinkedList<>();
        Map<Variable, Object> currentGoal = goal;
    
        while (father.get(currentGoal) != null) {
            BFSPlan.add(plan.get(currentGoal));
            currentGoal = father.get(currentGoal);
        }
    
        List<Action> result = new ArrayList<>(BFSPlan);
        Collections.reverse(result);
        return result;
    }


    // @Override
    // public float estimate(Map<Variable, Object> state) {
    //     float count = 0;

    //     for (Map.Entry<Variable, Object> entry : state.entrySet()) {
    //         if (!goal.containsKey(entry.getKey()) || !goal.get(entry.getKey()).equals(entry.getValue())) {
    //             count++;
    //         }
    //     }

    //     return count;
    // }

    
    public void activateNodeCount(boolean activate) {
        this.activateCounter = activate;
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

    public int getCountNode(){
        return this.countNode;
    }
    
}
