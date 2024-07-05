package blocksworldCode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import modelling.*;

public class MainTestContaintes {
    public static void main(String[] args) {
        System.out.println("----------Affichage des contraintes ---------------");

        BlocksWorld blocksWorld_1=new BlocksWorld(3, 2);
        Set<Variable> variables_1 =blocksWorld_1.getVariables();
        for (Variable variable : variables_1) {
            System.out.println(variable);
        }

        Set<Constraint> constraint_1;

        System.out.println("------------------ Affichage de basiqueConstraints ------------------");
        BlocksWorldConstraints basiqueConstraints_1=new BlocksWorldConstraints(3, 2);
        constraint_1=basiqueConstraints_1.getConstraints();
        for (Constraint constraint : constraint_1) {
            System.out.println(constraint+"\n");
        }

        System.out.println("------------------Affichage de IncreasingConstraints---------------");
        GenerateIncreasingConstraints generateIncreasingConstraints_1=new GenerateIncreasingConstraints(3, 2);
        constraint_1=generateIncreasingConstraints_1.getIncreasingConstraints();
        for (Constraint constraint : constraint_1) {
            System.out.println(constraint+"\n");
        }

        System.out.println("------------------ Affichage RegularConstraints---------------");
        GenerateRegularConstraints generateRegularConstraints_1 =new GenerateRegularConstraints(3, 2);
        constraint_1=generateRegularConstraints_1.getRegularConstraints();
        for (Constraint constraint : constraint_1) {
            System.out.println(constraint+"\n");
        }
       

        System.out.println("----------Test des contraintes ---------------");
        Map<Variable,Object> monde= new HashMap<>();
        BlocksWorld blocksWorld=new BlocksWorld(5, 3);
        Set<Variable> variables =blocksWorld.getVariables();
        for (Variable variable : variables) {
            //on_b
            if (variable.getName().equals("on_0")) {
                monde.put(variable,-2);
            }
            if (variable.getName().equals("on_1")) {
                monde.put(variable,0);
            }
            if (variable.getName().equals("on_2")) {
                monde.put(variable,1);
            }
            if (variable.getName().equals("on_3")) {
                monde.put(variable,2);
            }
            if (variable.getName().equals("on_4")) {
                monde.put(variable,-3);
            }

            //free_p
            if (variable.getName().equals("free_-1")) {
                monde.put(variable,true);
            }
            if (variable.getName().equals("free_-2")) {
                monde.put(variable,false);
            }
            if (variable.getName().equals("free_-3")) {
                monde.put(variable,false);
            }

            //fixed_b
            if (variable.getName().equals("fixed_0")) {
                monde.put(variable,true);
            }
            if (variable.getName().equals("fixed_1")) {
                monde.put(variable,true);
            }
            if (variable.getName().equals("fixed_2")) {
                monde.put(variable,true);
            }
            if (variable.getName().equals("fixed_3")) {
                monde.put(variable,false);
            }
            if (variable.getName().equals("fixed_4")) {
                monde.put(variable,false);
            }
        }
        System.out.println("la taille de notre monde (nbr variables): "+monde.size());
        List<Map<Variable, Object>> univaire=new ArrayList<>();
        univaire.add(monde);
        Set<Constraint> constraints;

        //------------------basiqueConstraints------------------
        BlocksWorldConstraints basiqueConstraints=new BlocksWorldConstraints(5, 3);
        constraints=basiqueConstraints.getConstraints();
        if(testContrainte(univaire, constraints)){
            System.out.println("les contrainte basique sont satisfaitte");
        }else{
            System.out.println("les contrainte basique ne sont pas satisfaitte");
        }


        //------------------IncreasingConstraints---------------
        GenerateIncreasingConstraints generateIncreasingConstraints=new GenerateIncreasingConstraints(2, 2);
        constraints=generateIncreasingConstraints.getIncreasingConstraints();
        if(testContrainte(univaire, constraints)){
            System.out.println("les contrainte croissant sont satisfaitte");
        }else{
            System.out.println("les contrainte croissant ne sont pas satisfaitte");
        }


        //"------------------RegularConstraints---------------
        GenerateRegularConstraints generateRegularConstraints =new GenerateRegularConstraints(2, 2);
        constraints=generateRegularConstraints.getRegularConstraints();
        if(testContrainte(univaire, constraints)){
            System.out.println("les contrainte réguliaire sont satisfaitte");
        }else{
            System.out.println("les contrainte réguliaire ne sont pas satisfaitte");
        }


    }
    
    public static boolean testContrainte(List<Map<Variable,Object>>univaire,Set<Constraint> constraints){
        for (int i = 0; i < univaire.size(); i++) {
            Map<Variable,Object> mond=univaire.get(i);
            for (Constraint c : constraints) {
                if(!c.isSatisfiedBy(mond)){
                    return false;
                }
            }
        }
        return true;
    }
}