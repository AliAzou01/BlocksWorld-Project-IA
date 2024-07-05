package datamining;

import java.util.Set;
import modelling.BooleanVariable;

public class AssociationRule {
    private Set<BooleanVariable> premise;
    private Set<BooleanVariable> conclusion;
    private float frequency;
    private float confidence;

    public AssociationRule(Set<BooleanVariable> premise, Set<BooleanVariable> conclusion,
                            float frequency,float confidence) {

        this.premise = premise;
        this.confidence = confidence;
        this.conclusion = conclusion;
        this.frequency = frequency;
    }

    public void setPremise(Set<BooleanVariable> premise) {
        this.premise = premise;
    }

    public Set<BooleanVariable> getPremise() {
        return this.premise;
    }

    public void setConclusion(Set<BooleanVariable> conclusion) {
        this.conclusion = conclusion;
    }

    public void setfrequency(float frequency) {
        this.frequency = frequency;
    }

    public void setConfidence (float confidence) {
        this.confidence = confidence;
    }

    public Set<BooleanVariable> getConclusion() {
        return conclusion;
    }

    public float getFrequency() {
        return frequency;
    }

    public float getConfidence() {
        return confidence;
    }

    public String toString() {
        String st = "AssociationRule{\n";
    
        st += "premise={";
            for (BooleanVariable variable : premise) {
                st += variable + ", ";
            }
        st += "}\n";
    
        st += "conclusion={";
            for (BooleanVariable variable : conclusion) {
                st += variable + ", ";
            }
        st += "}\n";
    
        st += "frequency=" + frequency + "\n";
        st += "confidence=" + confidence + "\n";
        st += "}";
    
        return st;
    }
}
