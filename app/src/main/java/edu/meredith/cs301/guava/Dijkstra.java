package edu.meredith.cs301.guava;

import com.google.common.graph.Network;
import java.util.Map;
import java.util.Queue;
import java.util.HashMap;
import java.util.PriorityQueue;

/**
 * A class that calculates shortest paths in a weighted graph.
 */
public class Dijkstra<V, E extends EdgeWeight> {

    /**
     * Priority queue element for nodes with natural order based on currently known shortest path.
     */
    public static class QueueElem<V> implements Comparable<V> {
        V node;
        double dist;
        boolean done;

        QueueElem(V n, double dist) {
            this.node = n;
            this.dist = dist;
            this.done = false;
        }

        @Override
        public int compareTo(Object o) {
            if (o==null || !(o instanceof QueueElem)) throw new IllegalArgumentException("comparing to non-queue-element.");
            QueueElem<V> otherElem = (QueueElem<V>)o;
            return Double.compare(this.dist, otherElem.dist );
        }

    }

    private final Network<V, E> network;

    public Dijkstra(Network<V, E> network) {
        this.network = network;
    }

    /**
     * Compute the "shortest path" from the start node to all others in the network.
     * We can actually calculate lowest weight for any type of edge weights - not just
     * distances. This method does not return the shorest actual paths.
     * @param start find shortest distance from this node to each node in the network
     * @return a map from node to shortest distance
     */
    public Map<V, Double> shortestPath(V start) {
        // --Setup--
        // We a priority queue of the least distance known so far.
        Queue<QueueElem<V>> vertexQ = new PriorityQueue<QueueElem<V>>();

        // We need to be able to look up priority queue elements by node.
        Map<V, QueueElem<V>> vertexMap = new HashMap<>();

        // Final determination on distance for each node. Also allows us to
        //    skip over edges back to nodes that the algorithm is
        //   already done with.
        Map<V, Double> distances = new HashMap<>();


        for (V n: network.nodes()) {
            double dist = n==start ? 0.0 : Double.POSITIVE_INFINITY;
            QueueElem<V> elem = new QueueElem<>(n, dist);
            vertexQ.add(elem);
            vertexMap.put(n, elem);
        }

        // Repeatedly find nearest and update known distances
        while (!vertexQ.isEmpty()) {

            // We can finalize the shortest path for the nearest remaining node.
            QueueElem<V> uElem = vertexQ.remove();
            V u = uElem.node;
            distances.put(u, uElem.dist);  // distance we return to caller for this node
            System.out.printf("--> Shortest-path to %s is %8.1f\n\n", u, uElem.dist);

            // Search adjacent node for possible improvement.
            for (V v : network.adjacentNodes(u)) {
                if (distances.keySet().contains(v)) continue;  // already determined

                // What is the distance along this path?
                QueueElem<V> vElem = vertexMap.get(v);
                E vEdge = network.edgeConnectingOrNull(u, v);
                double vEdgeDist = vEdge.getWeight();                
                double newfoundDist = uElem.dist + vEdgeDist;

                if (newfoundDist < vElem.dist) {

                    // We found a shorter distance.
                    System.out.printf("Distance to %s revised from %8.1f to %8.1f.\n", vElem.node, vElem.dist, newfoundDist);
                    vElem.dist = newfoundDist;
                    // Add and remove the element to recompute priority
                    vertexQ.remove(vElem);
                    vertexQ.add(vElem);
                }
            }
        }

        return distances;
    }


}