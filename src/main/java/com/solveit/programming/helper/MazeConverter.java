package com.solveit.programming.helper;

import com.solveit.programming.model.Graph;
import org.springframework.util.StringUtils;

import java.util.List;

public final class MazeConverter {

    private MazeConverter() {}

    public static Graph convert(int[][] maze) {
        Graph graph = new Graph(true);

        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length; j++) {
                if (maze[i][j] > 0) {
                    String vertex = createVertex(i, j);
                    graph.addVertex(vertex);
                    addPositions(maze[i][j], i, j, graph);
                    if (j + 1 < maze[i].length && maze[i][j + 1] > 0) {
                        graph.addEdge(vertex, createVertex(i, j + 1));
                        addPositions(maze[i][j + 1], i, j + 1, graph);
                    }
                    if (i + 1 < maze.length && maze[i + 1][j] > 0) {
                        graph.addEdge(vertex, createVertex(i + 1, j));
                        addPositions(maze[i + 1][j], i + 1, j, graph);
                    }
                }
            }
        }
        return graph;
    }

    public static int[][] convertPath(List<String> path) {
        path = path.reversed();
        int[][] pathArray = new int[path.size()][2];
        for (int i = 0; i < path.size(); i++) {
            String[] split = path.get(i).split(":");
            pathArray[i][0] = Integer.parseInt(split[0]);
            pathArray[i][1] = Integer.parseInt(split[1]);
        }
        return pathArray;
    }

    private static String createVertex(int i, int j) {
        return i + ":" + j;
    }

    private static void addPositions(int value, int i, int j, Graph graph) {
        if (value == 2 && !StringUtils.hasLength(graph.getStarting())) {
            graph.setStarting(createVertex(i, j));
        }
        if (value == 3 && !StringUtils.hasLength(graph.getEnding())) {
            graph.setEnding(createVertex(i, j));
        }
    }

}
