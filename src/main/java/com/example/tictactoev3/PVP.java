package com.example.tictactoev3;
import javafx.beans.binding.Bindings;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;

public class PVP extends TicTacToe implements TicTacConstants
{

    /**
     * Creates game arena with 9 buttons in a 3x3 grid for PvP modes
     * @param grid GridPane for arena
     * @param game StackPane for arena
     */
    public static void createArena(GridPane grid, StackPane game) {
        removeMessage(grid);
        winnerX = false;
        winnerO = false;

        if (!winnerX && !winnerO) {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    //Pane pane = new Pane();
                    Button button = new Button(" ");
                    //button.setFont(Font.font("Monospace", 50));

                    grid.add(button, i, j); //adds buttons to grid
                    button.prefWidthProperty().bind(Bindings.min(game.widthProperty().divide(3),
                            game.heightProperty().divide(3)));
                    button.prefHeightProperty().bind(Bindings.min(game.widthProperty().divide(3),
                            game.heightProperty().divide(3)));
                    if (modeChoice == PLAYER_VS_PLAYER && !winnerX && !winnerO) {
                        PVP.createPVPArena(grid, button); //makes pvp arena if theirs no winner and the choice PLAYER_VS_PLAYER is chosen
                        checkWinner();
                        if (winnerX || winnerO) { //sets i and j to 5 to exit the for loops
                            i = 5;
                            j = 5;
                        }
                    } else if (modeChoice == PLAYER_VS_ENVIRONMENT) {
                        PVE.createPVEArena(grid,game); //sets game mode to Single Player
                        checkWinner();
                    } else if (modeChoice == ENVIRONMENT_VS_ENVIRONMENT) {
                        EVE.createEVEArena(grid, game, button); //sets game mode to Simulate Game
                        checkWinner();
                    }

                }
            }

        }

    }

    /**
     * Creates the arena for PvP mode
     * @param grid GridPane for the game
     * @param button Buttons for the game
     */
    public static void createPVPArena(GridPane grid, Button button) {

        button.setOnAction(e -> {
            //if no winner exists and the button pressed is empty
            if (!winnerX &! winnerO) {
                if (button.getText().equals(" ")) {
                    if (playerXTurn) {
                        //if its players X turn X is placed where the button is pressed
                        button.setText("X");
                        board[GridPane.getRowIndex(button)][GridPane.getColumnIndex(button)] = 1;
                        count++; //increments count to check when a game is complete
                        checkWinner(); //Checks for a winner

                    } else {
                        //if its players O turn a O is placed where the button is pressed
                        button.setText("O");
                        board[GridPane.getRowIndex(button)][GridPane.getColumnIndex(button)] = 0;
                        count++; //increments count to check when a game is complete
                        checkWinner(); //Checks for a winner

                    }

                    checkWinner(); //Checks for a winner

                    if (winnerX && !winnerO) {
                        TicTacToe.winnerX = true;
                        TicTacToe.winnerO = false;
                        TicTacToe.updateMessage(grid, "X wins!"); //Displays X wins! if x wins
                    } else if (winnerO && !winnerX) {
                        TicTacToe.winnerX = false;
                        TicTacToe.winnerO = true;
                        TicTacToe.updateMessage(grid, "O wins!"); //Displays O wins! if o wins
                    } else if (!winnerX && !winnerO && count == 9) {
                        TicTacToe.winnerX = false;
                        TicTacToe.winnerO = false;
                        TicTacToe.updateMessage(grid, "Draw!"); //Displays Draw! if it is a draw
                    }

                    playerXTurn = !playerXTurn;
                }
            }
        });
    }
}
