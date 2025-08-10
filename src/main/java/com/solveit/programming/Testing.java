package com.solveit.programming;

import com.solveit.programming.helper.MazeConverter;
import com.solveit.programming.model.Graph;
import com.solveit.programming.service.MazeSolverService;

import java.util.List;

public class Testing {

    public static void main(String[] args) {
        int[][] maze = new int[][]{
                {1, 0, 1, 0, 1},
                {1, 0, 1, 0, 1},
                {2, 1, 1, 0, 1},
                {0, 0, 0, 0, 1},
                {1, 1, 1, 3, 1},
        };

        Graph graph = MazeConverter.convert(maze);
        graph.printGraph();
        MazeSolverService mazeSolverService = new MazeSolverService();
        List<String> strings = mazeSolverService.shortestDistance(graph);
        System.out.println(strings.reversed());

    }

}
