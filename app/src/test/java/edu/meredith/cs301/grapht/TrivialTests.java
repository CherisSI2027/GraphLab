package edu.meredith.cs301.grapht;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.jgrapht.Graph;
import org.jgrapht.alg.interfaces.ShortestPathAlgorithm.SingleSourcePaths;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.builder.GraphBuilder;
import org.jgrapht.graph.builder.GraphTypeBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Assemble the airport graph from Figure 14.7.2 and test GraphT's Dijsktra algorithm.
 */
public class TrivialTests {

    private Graph<String, DefaultWeightedEdge> airports;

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
    }

    @Test
    public void testDijkstra() {

        // Prints the shortest path from vertex i to vertex c. This certainly
        // exists for our particular directed graph.
        System.out.println("Shortest path from BWI to BOS:");
        DijkstraShortestPath<String, DefaultWeightedEdge> dijkstraAlg =
            new DijkstraShortestPath<>(this.airports);
        SingleSourcePaths<String, DefaultWeightedEdge> bwiPaths = dijkstraAlg.getPaths("BWI");
        System.out.println(bwiPaths.getPath("BOS") + "\n");


        /* Test a few of the distances shown on Figure 14.7.2 part (j). */
        assertEquals(0.0, bwiPaths.getPath("BWI").getWeight());
        assertEquals(2658.0, bwiPaths.getPath("LAX").getWeight());
        assertEquals(328.0, bwiPaths.getPath("PVD").getWeight());
        assertEquals(1423.0, bwiPaths.getPath("DFW").getWeight());

    }


}
