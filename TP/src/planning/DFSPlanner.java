package planning;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.*;

import modelling.Variable;

public class DFSPlanner implements Planner{

    private Map<Variable, Object> initialState;
    private Set<Action> actions;
    private Goal goal;
    private boolean activateCounter = false;
    private int countNode;

    public DFSPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal ){
        this.initialState = initialState;
        this.goal = goal;
        this.actions = actions;
    }

    //lacer la recherche en profondeur par la méthodde récursive 
    @Override
    public List<Action> plan() {
        if (activateCounter) {
            countNode = 0;
        }
        Stack<Action> plan = new Stack<>();
        Set<Map<Variable, Object>> closed = new HashSet<>();
        closed.add(initialState);

        return dfs(initialState, plan, closed);        
    }

    public List<Action> dfs(Map<Variable, Object> state,Stack<Action> plan, Set<Map<Variable, Object>> closed ){
        if(goal.isSatisfiedBy(state)){
            return new ArrayList<>(plan);
        }
        for(Action action : actions){
            if (action.isApplicable(state)) {
                Map<Variable, Object> nextState = action.successor(state);
                if (!closed.contains(nextState)) {
                    plan.push(action);
                    if (activateCounter) {
                        countNode++;
                    }
                    closed.add(nextState);
                    List<Action> subPlan = dfs(nextState, plan, closed);
                
                    if (subPlan != null) {
                        return subPlan;
                    }else{
                        plan.pop();
                    }
                }

            }
        }
        return null;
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