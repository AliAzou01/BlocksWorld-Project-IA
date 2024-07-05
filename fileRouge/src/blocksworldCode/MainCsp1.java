package blocksworldCode;


import java.util.Map;
import java.util.Random;
import java.util.Set;

import modelling.Constraint;
import modelling.Variable;
import cp.*;

public class MainCsp1 {

    Set<Constraint> tousConstraints;
    
    public static void main(String[] args) {
        // BlocksWorldConstraints bConstraints=new BlocksWorldConstraints(5, 3);
        System.out.println("----------Test des contraintes ---------------");
        BlocksWorld blocksWorld=new BlocksWorld(5, 3);
        Set<Variable> variables=blocksWorld.getVariables();
        
       
        


        Set<Constraint> constraintsBasique;
        BlocksWorldConstraints basiqueConstraints=new BlocksWorldConstraints(5, 3);
        constraintsBasique=basiqueConstraints.getConstraints();

        Set<Constraint> regularBasiqueConstraint;
        GenerateRegularConstraints regularConstraint = new GenerateRegularConstraints(5,3);
        regularBasiqueConstraint=regularConstraint.getRegularConstraints(); 


        regularBasiqueConstraint.addAll(constraintsBasique);

             

        
        //****BacktrackSolver */
        long beginBT = System.nanoTime();
        BacktrackSolver bt=new BacktrackSolver(variables, regularBasiqueConstraint);
        Map<Variable,Object> solveBt=bt.solve();
        long endBT = System.nanoTime();
        System.out.println("-----------BackTrackSolver------------");
        
        System.out.println("la taille de backtrackSolver est: "+solveBt.size());
        System.out.println("la method Backtrack prend : "+(endBT - beginBT)/ 1_000_000.0+"ms");





        //MACSolver
        long beginMac = System.nanoTime();
        MACSolver mac=new MACSolver(variables, regularBasiqueConstraint);
        Map<Variable,Object> solveMac=mac.solve();
        long endMac = System.nanoTime();
        System.out.println("-----------MACSolver------------");
        
        System.out.println("la taille de MACSolver est: "+solveMac.size());
        System.out.println("la method Mac prend : "+(endMac - beginMac)/ 1_000_000.0+"ms");




        
        VariableHeuristic domainVariableHeuristic = new DomainSizeVariableHeuristic(true);
        
        Random rand = new Random();
        ValueHeuristic randomValueHeuristic = new RandomValueHeuristic(rand);


        System.out.println("-----------HeuristicMACSolver------------");
        long beginHeur = System.nanoTime();
        HeuristicMACSolver heuristicMACSolver = new HeuristicMACSolver(variables, regularBasiqueConstraint, domainVariableHeuristic, randomValueHeuristic);
        Map<Variable, Object> heurSolv = heuristicMACSolver.solve();
        System.out.println(heurSolv);
        long endHeur= System.nanoTime();
        System.out.println("la taille de HeuristicMACSolver est: "+heurSolv.size());
        System.out.println("la method HeuristicMACSolver prend : "+(endHeur - beginHeur)/ 1_000_000.0+"ms");
        
    }
}