package modelling;

import java.util.*;

public class Main {

    public static void main(String[] args) {
   
        Variable x = new Variable("x", new HashSet<>(Arrays.asList(1, 2, 3)));
        Variable y = new Variable("y", new HashSet<>(Arrays.asList(4, 5, 6)));


        //la création des contaraints
        Constraint diffxY = new Implication(x,new HashSet<>(Arrays.asList(1, 3)),y,new HashSet<>(Arrays.asList(4, 6)));
        Constraint diffXY = new DifferenceConstraint(x, y);
        Constraint unaryX = new UnaryConstraint(x, new HashSet<>(Arrays.asList(1, 3)));
        
  
        //la création des instantiations
        Map<Variable, Object> inst1 = new HashMap<>();
        inst1.put(x, 1);
        inst1.put(y, 4);

        Map<Variable, Object> inst2 = new HashMap<>();
        inst2.put(x, 1);
        inst2.put(y, 1);

        
    
        List<Constraint> constraints = Arrays.asList(diffXY,unaryX,diffxY); 

       
        List<Map<Variable, Object>> instantiations = Arrays.asList(inst1, inst2);

        

        // on vérifie les instanciations par rapport aux contraintes
        for (int i = 0; i < instantiations.size(); i++) {
            for (Constraint c : constraints) {
                System.out.printf("L'instanciation %d satisfait la contrainte %s : %b%n",
                        i + 1,
                        c.getClass().getSimpleName(),
                        c.isSatisfiedBy(instantiations.get(i))
                );
            }
        }
    }
}
