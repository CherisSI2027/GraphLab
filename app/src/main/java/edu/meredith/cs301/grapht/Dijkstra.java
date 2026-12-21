package edu.meredith.cs301.grapht;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultWeightedEdge;

/**
 * A class that calculates shortest paths in a weighted graph.
 * 
 * 
 */
public class Dijkstra<V> {

    /**
     * Priority queue element for nodes with natural order based on currently known shortest path.
     */
    public static class ShortestPath<V> implements Comparable<V> {
        V node;
        double dist;
        boolean done;
        V pred; // predecessor in path

        ShortestPath(V n, double dist) {
            this.node = n;
            this.dist = dist;
            this.done = false;
            this.pred = null;
        }

        @Override
        public int compareTo(Object o) {
            if (o==null || !(o instanceof ShortestPath)) throw new IllegalArgumentException("comparing to non-queue-element.");
            ShortestPath<V> otherElem = (ShortestPath<V>)o;
            return Double.compare(this.dist, otherElem.dist );
        }

    }

    private final Graph<V, DefaultWeightedEdge> network;

    public Dijkstra(Graph<V, DefaultWeightedEdge> network) {
        this.network = network;
    }

    /**
     * oppositeVertex
     * @param u vertex we are starting with
     * @param e edge to examine
     * @return vertex on opposite side of this edge
     */
    public V oppositeVertex(V u, DefaultWeightedEdge e)
    {
        // Because source and target are not meaningful in an undirected
        //   graph, we must examine both to find the opposite one.
        V v1 = this.network.getEdgeSource(e);
        V v2 = this.network.getEdgeTarget(e);
        return (v1==u) ? v2 : v1;
    }

    /**
     * Compute the "shortest path" from the start node to all others in the network.
     * We can actually calculate lowest weight for any type of edge weights - not just
     * distances. The path info returned can also be used to reconstruct the actual paths.
     * @param start origin vertext for all paths calculated
     * @return a map from vertex to info about its shortest path
     */
    public Map<V, ShortestPath<V>> shortestPaths(V start) {
        // --Setup--
        // Info we track about each vertex as the alg progresses.
        Map<V, ShortestPath<V>> bestSoFar = new HashMap<>();

        // We a priority queue of the least distance known so far.
        Queue<ShortestPath<V>> priorityQ = new PriorityQueue<ShortestPath<V>>();

        // This is similar to "final distances" in DSAJ Part. Activity 14.7.3,
        //    but also includes predecessors, which can be used to
        //    trace back the shortest path.
        Map<V, ShortestPath<V>> finalPaths = new HashMap<>();

        for (V v: network.vertexSet()) {
            // All but *s* (start vertex) have distance infinity.
            //    So s will will be processed first and all others
            //    will have distances "relaxed" as we go along.
            double dist = v==start ? 0.0 : Double.POSITIVE_INFINITY;

            // Tracks best path to each vertex - along with best known distance
            ShortestPath<V> pathInfo = new ShortestPath<>(v, dist);
            bestSoFar.put(v, pathInfo);

            // starts with all vertices, but most are infinity
            priorityQ.add(pathInfo);
        }

        // Graph-related method calls we will need:
        //   - network.edgesOf(vertex)
        //   - network.getEdgeWeight(edge)
        //   - this.oppositeVertex()  // defined above

        // Priority queue calls we need
        //    - isEmpty()
        //    - remove()
        //    - add()
        //  Important: When changing the priority (distance) of a queue element:
        //     (1) remove it
        //     (2) change the distance
        //     (3) add it back

        // For the maps, we just need get() and put()

        // TODO: Implement the algorithm.
        // Outer loop repeatedly pull the best so far and finalizes that (adding to finalPaths)
        //   System.out.printf("--> Shortest-path to %s is %8.1f\n\n", u, uElem.dist);
        //   Use this to print info when a shortest distance is determined
        // Inner loop explores adjacent nodes to search for possible improvements
        //   Use this to print info when distances are "relaxed"
        //   System.out.printf("Distance to %s revised from %8.1f to %8.1f.\n", vElem.node, vElem.dist, newfoundDist);
        while (!priorityQ.isEmpty())
        {
            ShortestPath<V> uElem = priorityQ.remove();
            V u = uElem.node;
            uElem.done = true;
            finalPaths.put(u, uElem);
            System.out.printf("--> Shortest-path to %s is %8.1f\n\n", u, uElem.dist);

            for (DefaultWeightedEdge curEdge : this.network.edgesOf(u)) 
            {
                V v = this.oppositeVertex(u, curEdge);
                ShortestPath<V> vElem = bestSoFar.get(v);
                if (vElem.done) continue;
                double uDist = network.getEdgeWeight(curEdge);
                double newfoundDist = uElem.dist + uDist;

                if (newfoundDist < vElem.dist)
                {
                     System.out.printf("Distance to %s revised from %8.1f to %8.1f.\n", vElem.node, vElem.dist, newfoundDist);
                     priorityQ.remove(vElem);
                     vElem.dist = newfoundDist;
                     vElem.pred = u;
                     priorityQ.add(vElem);
                }
            }
        }

        // END-TODO:

        return finalPaths;
    }

}