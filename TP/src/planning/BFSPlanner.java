package planning;

import java.util.*;
import modelling.Variable;

public class BFSPlanner implements Planner {

    private Map<Variable, Object> initialState;
    private Set<Action> actions;
    private Goal goal;
    private boolean activateCounter = false;
    private int countNode;


    public BFSPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal ){
        this.initialState = initialState;
        this.goal = goal;
        this.actions = actions;
    }

    @Override
    public List<Action> plan() {
        if (activateCounter) {
            countNode = 0;
        }
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();

        Map<Variable, Object> state=getInitialState();

        Map<Map<Variable, Object>, Action> plan = new HashMap<>();
        

        Set<Map<Variable, Object>> closed = new HashSet<>();
        closed.add(state);

        Queue<Map<Variable, Object>> open = new LinkedList<>();
        open.add(state);

        father.put(state,null);

        if(getGoal().isSatisfiedBy(state)){
            return new ArrayList<>();
        }
        
        while(!open.isEmpty()){
            //System.out.println("Open est  non vide");
            Map<Variable, Object> instantiation = open.poll();
            if (activateCounter) {
                countNode++;
            }
            closed.add(instantiation);
            int i=0;
            for(Action action : getActions()){
                //System.out.println("---------------------je suis la-----------------");
                //System.out.println("---------------------je passe une action -----------------");
                //System.out.println("laction passé "+action);
                if (action.isApplicable(instantiation)) {
                    //System.out.println("---------------------action passé est applicable-----------------");
                    Map<Variable, Object> nextState = action.successor(instantiation);
                    if (!closed.contains(nextState) && !open.contains(nextState)) {
                        //System.out.println("chanjement le fils devin  père");
                        father.put(nextState,instantiation);
                        plan.put(nextState,action);
                        if(getGoal().isSatisfiedBy(nextState)){
                            //System.out.println("je suis arrivé au but "+nextState);
                            return getBFSPlan(nextState,father, plan);
                        }else{
                            open.add(nextState);
                            //System.out.println("les variable de open sont :"+open);
                        }
                    }
                }
                i++;
                //System.out.println("itiration sur les action numiro"+i);
            }
        }
        return null;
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