package com.example.tictactoev3;
import javafx.beans.binding.Bindings;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;

import static com.example.tictactoev3.TicTacToe.board;

class EVE {

    /**
     * Creates the arena for the EvE mode for the game
     * @param grid GridPane for the game
     * @param game StackPane for the game
     * @param button Buttons for the game
     */
    public static void createEVEArena(GridPane grid, StackPane game, Button button) {

        final int HIGHEST_VALUE = 1;
        final int LOWEST_VALUE = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                //Pane pane = new Pane();
                button = new Button(" ");
                //button.setFont(Font.font("Monospace", 50));

                grid.add(button, i, j);
                button.prefWidthProperty().bind(Bindings.min(game.widthProperty().divide(3),
                        game.heightProperty().divide(3)));
                button.prefHeightProperty().bind(Bindings.min(game.widthProperty().divide(3),
                        game.heightProperty().divide(3)));

                if (button.getText().equals(" ")) {
                    int random = (int) Math.round(Math.random());

                    if (random == 1) {
                        button.setText("X");
                        board[GridPane.getRowIndex(button)][GridPane.getColumnIndex(button)] = 1;
                    } else {
                        button.setText("O");
                        board[GridPane.getRowIndex(button)][GridPane.getColumnIndex(button)] = 0;
                    }
                }

            }
        }
    }
}
