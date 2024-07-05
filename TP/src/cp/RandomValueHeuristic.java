package cp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Set;

import modelling.Variable;

public class RandomValueHeuristic implements ValueHeuristic {

    private Random randomGenerator;

    public RandomValueHeuristic(Random randomGenerator) {
        this.randomGenerator = randomGenerator;
    }

    @Override
    public List<Object> ordering(Variable variable, Set<Object> domain) {
        List<Object> mixedDomain = new ArrayList<>(domain);
        Collections.shuffle(mixedDomain, randomGenerator); //melanger aleatoirement les elements de la liste mixedDomain
        return mixedDomain;
    }
    
}
