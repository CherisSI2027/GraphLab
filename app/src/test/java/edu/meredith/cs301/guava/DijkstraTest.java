package edu.meredith.cs301.guava;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.google.common.graph.Graphs;
import com.google.common.graph.ImmutableNetwork;
import com.google.common.graph.MutableNetwork;
import com.google.common.graph.Network;
import com.google.common.graph.NetworkBuilder;

/**
 * Test our Dikjstra shortest-path implementation using data from Goodrich DSAJ.
 */
public class DijkstraTest {

    /**
     * Edge object suitable to wrap simple distances for use by a guava network.
     *  The guava network requires the edge objeccts to be distinct.
     *  We cannot simply use Double because two edges might be the same weight.
     */
    public static class RouteEdge extends GenericWeightedEdge {
       public RouteEdge(double dist) {
           super(dist);
       }
    }

    private  ImmutableNetwork<String, GenericWeightedEdge> airports;

    @BeforeEach 
    public void setup() {

        // Create an immutable network using data from figure 14.7.2
        airports = NetworkBuilder.undirected()
                        .allowsParallelEdges(true)
                        .<String, GenericWeightedEdge>immutable()
                        .addEdge("BOS", "JFK", new RouteEdge(187.0))
                        .addEdge("BOS", "MIA", new RouteEdge(1258.0))
                        .addEdge("BOS", "ORD", new RouteEdge(867.0))
                        .addEdge("BOS", "SFO", new RouteEdge(2704.0))
                        .addEdge("BWI", "JFK", new RouteEdge(184.0))
                        .addEdge("BWI", "MIA", new RouteEdge(946.0))
                        .addEdge("BWI", "ORD", new RouteEdge(621.0))
                        .addEdge("DFW", "JFK", new RouteEdge(1391.0))
                        .addEdge("DFW", "LAX", new RouteEdge(1235.0))
                        .addEdge("DFW", "MIA", new RouteEdge(1121.0))
                        .addEdge("DFW", "ORD", new RouteEdge(802.0))
                        .addEdge("DFW", "SFO", new RouteEdge(1464.0))
                        .addEdge("JFK", "MIA", new RouteEdge(1090.0))
                        .addEdge("JFK", "ORD", new RouteEdge(740.0))
                        .addEdge("JFK", "PVD", new RouteEdge(144.0))
                        .addEdge("LAX", "MIA", new RouteEdge(2342.0))
                        .addEdge("LAX", "SFO", new RouteEdge(337.0))
                        .addEdge("ORD", "PVD", new RouteEdge(849.0))
                        .addEdge("ORD", "SFO", new RouteEdge(1846.0))
        .build();
    }

    @Test
    public void testDijkstra() {
        Dijkstra<String, GenericWeightedEdge> pathCalculator = new Dijkstra<>(airports);
        Map<String, Double> distances = pathCalculator.shortestPath("BWI");

        /* Test a few of the distances shown on Figure 14.7.2 part (j). */
        assertEquals(0.0, distances.get("BWI"));
        assertEquals(2658.0, distances.get("LAX"));
        assertEquals(328.0, distances.get("PVD"));
        assertEquals(1423.0, distances.get("DFW"));

        /* compare with what FloydWarshall tells us */
        MutableNetwork<String, GenericWeightedEdge> g0 = Graphs.copyOf(this.airports);



        FloydWarshall<String> allPathsCalculator = new FloydWarshall<>(g0);
        Network<String, GenericWeightedEdge> gstar = allPathsCalculator.allShortestPaths();

        Optional<GenericWeightedEdge>  optBWItoDFW = gstar.edgeConnecting("BWI", "DFW");
        assertTrue(optBWItoDFW.isPresent(), "DFW should be reachable from BWI");
        GenericWeightedEdge edgeBWItoDFW  = optBWItoDFW.get();
        
        assertEquals(distances.get("DFW"), edgeBWItoDFW.getWeight());
    }

    @Test
    public void testFloydWarshallDijkstra() {
        FloydWarshall<String> allPathsCalculator = new FloydWarshall<>(this.airports);
        Network<String, GenericWeightedEdge> gstar = allPathsCalculator.allShortestPaths();

        Optional<GenericWeightedEdge>  optLAXtoBOS = gstar.edgeConnecting("LAX", "BOS");
        assertTrue(optLAXtoBOS.isPresent(), "BOS should be reachable from LAX");
        GenericWeightedEdge edgeLAXtoBOS  = optLAXtoBOS.get();
        
        assertEquals(1235+1391+187, edgeLAXtoBOS.getWeight());
    }


}
