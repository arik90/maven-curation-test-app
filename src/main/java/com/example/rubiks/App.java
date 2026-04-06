package com.example.rubiks;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class App {

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        RubiksCube cube = new RubiksCube();

        System.out.println("=== Rubik's Cube ===");
        System.out.println("Shuffling...\n");
        cube.shuffle(20);
        System.out.println(cube.display());

        System.out.println("Moves: R L U D F B (add ' for counter-clockwise, e.g. R')");
        System.out.println("Type 'quit' to exit.\n");

        int moveCount = 0;
        while (true) {
            System.out.print("> ");
            String line = reader.readLine();
            if (line == null || line.trim().equalsIgnoreCase("quit")) {
                System.out.println("Bye!");
                break;
            }
            String move = line.trim().toUpperCase();
            if (move.length() == 0) continue;

            if (!cube.applyMove(move)) {
                System.out.println("Unknown move: " + move);
                continue;
            }
            moveCount++;
            System.out.println(cube.display());

            if (cube.isSolved()) {
                System.out.println("Solved in " + moveCount + " moves!");
                break;
            }
        }
    }
}
