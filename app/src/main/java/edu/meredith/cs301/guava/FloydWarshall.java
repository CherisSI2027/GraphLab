package edu.meredith.cs301.guava;

import java.util.Optional;

import com.google.common.graph.Graphs;
import com.google.common.graph.MutableNetwork;
import com.google.common.graph.Network;

/**
 * A class that calculates shortest paths in a weighted graph.
 */
public class FloydWarshall<V> {

    private final Network<V, GenericWeightedEdge> network;

    public FloydWarshall(Network<V, GenericWeightedEdge> network) {
        this.network = network;
    }

    /**
     * Compute the "shortest path" among all pairs of nodes in the network.
     * We can actually calculate lowest weight for any type of edge weights - not just
     * distances. This method does not return the shorest actual paths.
     * @return a network representing the transitive closure of this network with edges labelled in distances
     */
    public Network<V,GenericWeightedEdge> allShortestPaths() {
        // --Setup--
        Network<V,GenericWeightedEdge> curr = this.network;

        /* Go through all nodes. Each of these nodes (k) will be examined as a possible */
        /*   bridge between other nodes node to be reachable to from it through transitive closure. */
        for (V vk : curr.nodes()) {
            MutableNetwork<V, GenericWeightedEdge> next = Graphs.copyOf(curr);
            for (V vi : curr.nodes()) {
                if (vi.equals(vk)) continue;

                /* Look for an edge between i and k. */
                Optional<GenericWeightedEdge> eikOpt = curr.edgeConnecting(vi, vk);

                // Node i does not (yet) connect to node k. 
                if (!eikOpt.isPresent()) continue;

                // OK it does connect. Maybe K can act as a bridge from i...
                GenericWeightedEdge eik = eikOpt.get();

                for (V vj : curr.nodes()) {
                    if (vj.equals(vk) || vj.equals(vi)) continue;

                    /* Look for an edge between k and j. */
                    Optional<GenericWeightedEdge> ekjOpt = curr.edgeConnecting(vk, vj);

                    // Node k does not (yet) connect to node j. k cannot (yet) act as a bridge
                    if (!ekjOpt.isPresent()) continue;

                    // k can act as a bridge from i to j.
                    GenericWeightedEdge ekj = ekjOpt.get();

                    /* Get shortest distance known so far. If none yet - use infinity. */
                    double prevDist;
                    Optional<GenericWeightedEdge> eijOpt = curr.edgeConnecting(vi, vj);
                    if (eijOpt.isPresent()) {
                        prevDist = eijOpt.get().getWeight();
                    }
                    else {
                        prevDist = Double.POSITIVE_INFINITY;
                    }
                        
                    double newfoundDist = eik.getWeight() + ekj.getWeight();
                    if (newfoundDist < prevDist) {
                        // We found a shorter distance.
                        System.out.printf("Distance from %s to %s revised from %8.1f to %8.1f.\n", vi, vj, prevDist, newfoundDist);
                        if (eijOpt.isPresent()) {
                            next.removeEdge(eijOpt.get());
                        }
                        next.addEdge(vi, vj, new GenericWeightedEdge(newfoundDist));
                    }
                }
                curr = next;
            }
        }

        return curr;
    }

}