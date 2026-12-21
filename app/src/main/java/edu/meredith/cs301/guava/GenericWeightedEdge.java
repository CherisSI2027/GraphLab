package edu.meredith.cs301.guava;

/**
 * Edge object containing only a weight.
 */
public class GenericWeightedEdge implements EdgeWeight {
    private static int edgeNumber = 0;
    public int num;
    public double weight;

    public GenericWeightedEdge(double weight) {
        this.num = edgeNumber++;
        this.weight = weight;
    }

    @Override
    public double getWeight() {
        return this.weight;
    }
         
}