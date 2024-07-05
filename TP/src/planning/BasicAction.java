package planning;

import java.util.Map;
import java.util.HashMap;
import modelling.Variable;

public class BasicAction implements Action {

  public Map<Variable, Object> prec, effet;
  public int cout;

  public BasicAction(Map<Variable, Object> prec, Map<Variable, Object> effet, int cout) {
    this.cout = cout;
    this.prec = prec;
    this.effet = effet;
  }

  @Override
  public boolean isApplicable(Map<Variable, Object> etat) {
    return etat.entrySet().containsAll(prec.entrySet());
  }

  @Override
  public Map<Variable, Object> successor(Map<Variable, Object> etat) {
    if (!isApplicable(etat)) {
      throw new IllegalArgumentException("la valeur n'est pas applicable");
    } else {
      Map<Variable, Object> newMap = new HashMap<>(etat);
      newMap.putAll(effet);

      return newMap;
    }
  }

  @Override
  public int getCost() {
    return this.cout;
  }

  public String toString() {
    String result = "BasicAction {";

  
    result += "prec=";
    for (Map.Entry<Variable, Object> entry : prec.entrySet()) {
      result += entry.getKey() + "=" + entry.getValue() + ", \n";
    }
    result+="\n\n";

   
    result += "effet=";
    for (Map.Entry<Variable, Object> entry : effet.entrySet()) {
      result += entry.getKey() + "=" + entry.getValue() + ", \n";
    }
    result+="\n\n";

    result += "cout=" + cout + "}";

    return result;
  }
}