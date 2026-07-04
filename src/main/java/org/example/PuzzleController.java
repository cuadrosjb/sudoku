package org.example;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allow CORS for all origins
public class PuzzleController {
    private final SudokuGenerator generator = new SudokuGenerator();
    private final SudokuValidator validator = new SudokuValidator();

    @GetMapping("/puzzle")
    public int[][] getPuzzle() {
        return generator.generatePuzzle();
    }

    @PostMapping("/validate")
    public boolean validateSolution(@RequestBody int[][] board) {
        return validator.isValidSolution(board);
    }
}