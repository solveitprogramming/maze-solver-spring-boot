package com.solveit.programming.service;

import com.solveit.programming.model.Graph;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;

@Slf4j
@Service
public class MazeSolverService {

    public List<String> shortestDistance(Graph graph) {
        Map<String, List<String>> paths = new HashMap<>();

        Queue<String> queue = new LinkedList<>();
        queue.add(graph.getEnding());
        paths.put(graph.getEnding(), new ArrayList<>());

        while (!queue.isEmpty()) {
            String vertex = queue.poll();
            Set<String> edges = graph.getEdges(vertex);
            List<String> vertexPaths = new ArrayList<>(paths.get(vertex));
            vertexPaths.add(vertex);

            boolean edgeFound = false;
            for (String edge : edges) {
                if (!paths.containsKey(edge)) {
                    queue.add(edge);
                    paths.put(edge, vertexPaths);
                }
                if (edge.equals(graph.getStarting())) {
                    edgeFound = true;
                    break;
                }
            }

            if (edgeFound) {
                break;
            }
        }
        return paths.getOrDefault(graph.getStarting(), new ArrayList<>());
    }

}
