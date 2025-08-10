package com.solveit.programming.controller;

import com.solveit.programming.helper.MazeConverter;
import com.solveit.programming.model.Graph;
import com.solveit.programming.model.MazePathResponse;
import com.solveit.programming.model.MazeRequest;
import com.solveit.programming.service.MazeSolverService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/maze")
public class MazeController {

    private final MazeSolverService mazeSolverService;

    @CrossOrigin
    @PostMapping("/solve")
    public ResponseEntity<MazePathResponse> solveMaze(@RequestBody MazeRequest maze) {
        Graph graph = MazeConverter.convert(maze.getMaze());
        List<String> strings = mazeSolverService.shortestDistance(graph);
        MazePathResponse response = new MazePathResponse();
        response.setPath(MazeConverter.convertPath(strings));
        return ResponseEntity.ok(response);
    }
}
