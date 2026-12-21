package edu.meredith.cs301.grapht;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Map;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.builder.GraphBuilder;
import org.jgrapht.graph.builder.GraphTypeBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Assemble the airport graph from Figure 14.7.2 and test GraphT's Dijsktra algorithm.
 */
public class DijkstraTests {

    private Graph<String, DefaultWeightedEdge> airports;
    private Graph<String, DefaultWeightedEdge> activity_14_7_3;

    private static Graph<String, DefaultWeightedEdge> buildEmptyGraph()
    {
        return GraphTypeBuilder.<String, DefaultWeightedEdge> undirected()
                            .allowingMultipleEdges(false)
                            .allowingSelfLoops(false)
                            .edgeClass(DefaultWeightedEdge.class)
                            .weighted(true)
                            .buildGraph();
    }

    @BeforeEach 
    public void setup() {
        this.airports = new GraphBuilder<>(buildEmptyGraph())
                        .addVertex("BOS")
                        .addVertex("JFK")
                        .addVertex("MIA")
                        .addVertex("ORD")
                        .addVertex("SFO")
                        .addVertex("BWI")
                        .addVertex("DFW")
                        .addVertex("LAX")
                        .addVertex("PVD")
                        .addEdge("BOS", "JFK", 187.0)
                        .addEdge("BOS", "MIA", 1258.0)
                        .addEdge("BOS", "ORD", 867.0)
                        .addEdge("BOS", "SFO", 2704.0)
                        .addEdge("BWI", "JFK", 184.0)
                        .addEdge("BWI", "MIA", 946.0)
                        .addEdge("BWI", "ORD", 621.0)
                        .addEdge("DFW", "JFK", 1391.0)
                        .addEdge("DFW", "LAX", 1235.0)
                        .addEdge("DFW", "MIA", 1121.0)
                        .addEdge("DFW", "ORD", 802.0)
                        .addEdge("DFW", "SFO", 1464.0)
                        .addEdge("JFK", "MIA", 1090.0)
                        .addEdge("JFK", "ORD", 740.0)
                        .addEdge("JFK", "PVD", 144.0)
                        .addEdge("LAX", "MIA", 2342.0)
                        .addEdge("LAX", "SFO", 337.0)
                        .addEdge("ORD", "PVD", 849.0)
                        .addEdge("ORD", "SFO", 1846.0)
                        .build();

        this.activity_14_7_3 = new GraphBuilder<>(buildEmptyGraph())
                        .addVertex("s")
                        .addVertex("t")
                        .addVertex("u")
                        .addVertex("v")
                        .addVertex("x")
                        .addEdge("s", "t", 6)
                        .addEdge("s", "u", 3)
                        .addEdge("u", "t", 2)
                        .addEdge("u", "v", 8)
                        .addEdge("u", "x", 12)
                        .addEdge("t", "v", 7)
                        .addEdge("t", "x", 4)
                        .addEdge("v", "x", 3)
                        .build();

    }

    @Test
    public void testDijkstraAirports() {

        System.out.println("Shortest paths from BWI in Airport graph:");
        Dijkstra<String> ourDijkstra = new Dijkstra<>(this.airports);
        Map<String, Dijkstra.ShortestPath<String>> dists = ourDijkstra.shortestPaths("BWI");

        /* Test a few of the distances shown on Figure 14.7.2 part (j). */
        assertEquals(0.0, dists.get("BWI").dist);
        assertEquals(2658.0, dists.get("LAX").dist);
        assertEquals(328.0, dists.get("PVD").dist);
        assertEquals(1423.0, dists.get("DFW").dist);

    }

    @Test
    public void testDijkstraPA1473() {

        System.out.println("Shortest paths from s in Participation Activity 14.7.3:");
        Dijkstra<String> ourDijkstra = new Dijkstra<>(this.activity_14_7_3);
        Map<String, Dijkstra.ShortestPath<String>> dists = ourDijkstra.shortestPaths("s");

        assertEquals(0.0, dists.get("s").dist);
        assertEquals(3.0, dists.get("u").dist);
        assertEquals(5.0, dists.get("t").dist);
        assertEquals(9.0, dists.get("x").dist);
        assertEquals(11.0, dists.get("v").dist);

    }


}

