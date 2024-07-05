package blocksworldCode;

import java.util.Map;
import java.util.Random;
import java.util.Set;

import modelling.Constraint;
import modelling.Variable;
import cp.*;

public class MainCsp2 {

    Set<Constraint> tousConstraints;
    
    public static void main(String[] args) {
        // BlocksWorldConstraints bConstraints=new BlocksWorldConstraints(5, 3);
        System.out.println("----------Test des contraintes ---------------");
        BlocksWorld blocksWorld=new BlocksWorld(5, 3);
        Set<Variable> variables=blocksWorld.getVariables();
        
      


        Set<Constraint> constraintsBasique;
        BlocksWorldConstraints basiqueConstraints=new BlocksWorldConstraints(5, 3);
        constraintsBasique=basiqueConstraints.getConstraints();

        




        Set<Constraint> increasingBasiqueConstraint;
        GenerateIncreasingConstraints increasingConstraint = new GenerateIncreasingConstraints(5,3);
        increasingBasiqueConstraint=increasingConstraint.getIncreasingConstraints(); 
        increasingBasiqueConstraint.addAll(constraintsBasique);
        
        //**************Constrainte avec configuration croissante  */
        
        //------------BackTrackSolver-------------
        long beginBT = System.nanoTime();
        BacktrackSolver bt=new BacktrackSolver(variables, increasingBasiqueConstraint);
        Map<Variable,Object> solveBt=bt.solve();
        long endBT = System.nanoTime();
        System.out.println("-----------BackTrackSolver------------");
        System.out.println("la taille de backtrackSolver est: "+solveBt.size());
        System.out.println("la method Backtrack prend : "+(endBT - beginBT)/ 1_000_000.0+"ms");




        //----------MACSolver---------
        long beginMac = System.nanoTime();
        MACSolver mac=new MACSolver(variables, increasingBasiqueConstraint);
        Map<Variable,Object> solveMac=mac.solve();
        long endMac = System.nanoTime();
        System.out.println("-----------MACSolver------------");
        
        System.out.println("la taille de MACSolver est: "+solveMac.size());
        System.out.println("la method Mac prend : "+(endMac - beginMac)/ 1_000_000.0+"ms");





        //---------HeuristiqueSolver-------
        System.out.println("-----------HeuristicMACSolver------------");
        VariableHeuristic domainVariableHeuristic = new DomainSizeVariableHeuristic(true);
        
        Random rand = new Random();
        ValueHeuristic randomValueHeuristic = new RandomValueHeuristic(rand);

        long beginHeur = System.nanoTime();
        HeuristicMACSolver heuristicMACSolver = new HeuristicMACSolver(variables, increasingBasiqueConstraint, domainVariableHeuristic, randomValueHeuristic);
        Map<Variable, Object> heurSolv = heuristicMACSolver.solve();
        System.out.println(heurSolv);
        long endHeur= System.nanoTime();
        System.out.println("la taille de HeuristicMACSolver est: "+heurSolv.size());
        System.out.println("la method HeuristicMACSolver prend : "+(endHeur - beginHeur)/ 1_000_000.0+"ms");











        //********** contrainte avec une configuration croissante et réguliaire*********/
        Set<Constraint> IncreasinRregularBasiqueConstraint;
        
        GenerateRegularConstraints regularConstraint = new GenerateRegularConstraints(5,3);
        IncreasinRregularBasiqueConstraint = regularConstraint.getRegularConstraints();
        IncreasinRregularBasiqueConstraint.addAll(increasingBasiqueConstraint);



        //------------BackTrackSolver-------------
        long beginBT2 = System.nanoTime();
        BacktrackSolver bt2=new BacktrackSolver(variables, IncreasinRregularBasiqueConstraint);
        Map<Variable,Object> solveBt2=bt2.solve();
        long endBT2 = System.nanoTime();
        System.out.println("-----------BackTrackSolver------------");
        System.out.println("la taille de backtrackSolver est: "+solveBt2.size());
        System.out.println("la method Backtrack prend : "+(endBT2 - beginBT2)/ 1_000_000.0+"ms");




        //----------MACSolver---------
        long beginMac2 = System.nanoTime();
        MACSolver mac2=new MACSolver(variables, IncreasinRregularBasiqueConstraint);
        Map<Variable,Object> solveMac2=mac2.solve();
        long endMac2 = System.nanoTime();
        System.out.println("-----------MACSolver------------");
        
        System.out.println("la taille de MACSolver est: "+solveMac2.size());
        System.out.println("la method Mac prend : "+(endMac2- beginMac2)/ 1_000_000.0+"ms");





        //---------HeuristiqueSolver-------
        System.out.println("-----------HeuristicMACSolver------------");
        VariableHeuristic domainVariableHeuristic2 = new DomainSizeVariableHeuristic(true);
        
        Random rand2 = new Random();
        ValueHeuristic randomValueHeuristic2 = new RandomValueHeuristic(rand2);

        long beginHeur2= System.nanoTime();
        HeuristicMACSolver heuristicMACSolver2 = new HeuristicMACSolver(variables, IncreasinRregularBasiqueConstraint, domainVariableHeuristic2, randomValueHeuristic2);
        Map<Variable, Object> heurSolv2 = heuristicMACSolver2.solve();
        System.out.println(heurSolv2);
        long endHeur2= System.nanoTime();
        System.out.println("la taille de HeuristicMACSolver est: "+heurSolv2.size());
        System.out.println("la method HeuristicMACSolver prend : "+(endHeur2 - beginHeur2)/ 1_000_000.0+"ms");
    }
}
