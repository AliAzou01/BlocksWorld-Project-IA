package modelling;
import java.util.Set;

public class BooleanVariable extends Variable{

    static Set<Object> domaine = Set.of(true,false);
    
    public BooleanVariable(String nom){
        super(nom,domaine);
    }

}
