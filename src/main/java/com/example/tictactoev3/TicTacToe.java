package com.example.tictactoev3;
import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.text.*;
import javafx.stage.Stage;

import static com.example.tictactoev3.PVP.createArena;

/**
 * @author Nicholas Roy - 1169824
 * @author Hariharan Vallath - 1173133
 * @version 3.0
 * @since 2024-04-01
 * <P>Program to simulate games of Tic-Tac-Toe</P>
 */

public class TicTacToe extends Application implements TicTacConstants {

    //Button[][] board = new Button[3][3];
    static int modeChoice; // Variable to pick game mode
    static int[][] board = {{-1, -1, -1}, {-1, -1, -1}, {-1, -1, -1}};
    static boolean playerXTurn = true;
    static boolean winnerX = false;
    static boolean winnerO = false;
    static int count = 0;


    /**
     * Starts the game
     * @param primaryStage Stage to start game on
     * @throws Exception For throwing any exceptions
     */
    @Override // Override the start method in the Application class
    public void start(Stage primaryStage) throws Exception {
        winnerX = false;
        winnerO = false;

        GridPane grid = new GridPane();

        grid.setHgap(5);
        grid.setVgap(5);
        grid.setAlignment(Pos.CENTER);

        StackPane game = new StackPane(grid);

        game.setStyle("-fx-background-color: rgb(255,229,152);");

        game.setPrefSize(150, 150);

        Menu(grid, game, primaryStage);

        primaryStage.setTitle("Tic-Tac-Toe");
        Scene scene1 = new Scene(game);
        primaryStage.setScene(scene1);
        primaryStage.show();

    }

    /**
     * Creates the menu for the game with buttons for each game mode
     * @param menuGrid GridPane for the menu
     * @param menuStack StackPane for the menu
     * @param primaryStage Stage to start game on
     */
    public static void Menu(GridPane menuGrid, StackPane menuStack, Stage primaryStage) {

        // Game mode buttons

        // Mode 2 - environment vs player
        Button start2 = new Button("Single-player");

//        grid.add(start3, 2, 4);
        menuGrid.add(start2, 3, 0);
        start2.prefWidthProperty().bind(Bindings.min(menuStack.widthProperty().divide(3),
                menuStack.heightProperty().divide(3)));
        start2.prefHeightProperty().bind(Bindings.min(menuStack.widthProperty().divide(5),
                menuStack.heightProperty().divide(30)));

        start2.setOnAction(e -> {
            for (int i=0;i<3;i++){
                for (int j=0;j<3;j++){
                    board[i][j]=-1;
                }
            }
            count=0;
            modeChoice = PLAYER_VS_ENVIRONMENT;

            createArena(menuGrid, menuStack);

            Text winMessage = new Text();
            if (winnerX && !winnerO) {
                winMessage.setText("X wins!");
            } else if (winnerO && !winnerX) {
                winMessage.setText("O wins!");
            } else {
                if (count==9)
                    winMessage.setText("Draw!");
            }
            menuGrid.add(winMessage, 0, 3);
        });


        // Mode 1 - player vs player
        Button start1 = new Button("Multiplayer");

//        grid.add(start1, 0, 4);
        menuGrid.add(start1, 3, 1);
        start1.prefWidthProperty().bind(Bindings.min(menuStack.widthProperty().divide(3),
                menuStack.heightProperty().divide(3)));
        start1.prefHeightProperty().bind(Bindings.min(menuStack.widthProperty().divide(5),
                menuStack.heightProperty().divide(30)));

        // Mode 3 - environment vs environment
        Button start3 = new Button("Simulate game");

//        grid.add(start3, 2, 4);
        menuGrid.add(start3, 3, 2);
        start3.prefWidthProperty().bind(Bindings.min(menuStack.widthProperty().divide(3),
                menuStack.heightProperty().divide(3)));
        start3.prefHeightProperty().bind(Bindings.min(menuStack.widthProperty().divide(5),
                menuStack.heightProperty().divide(30)));

        start1.setOnAction(e -> {
            for (int i=0;i<3;i++){
                for (int j=0;j<3;j++){
                    board[i][j]=-1;
                }
            }
            count=0;
            modeChoice = PLAYER_VS_PLAYER;

            createArena(menuGrid, menuStack);

            Text winMessage = new Text();
            if (winnerX && !winnerO) {
                winMessage.setText("X wins!");
            } else if (winnerO && !winnerX) {
                winMessage.setText("O wins!");
            } else {
                if (count==9)
                    winMessage.setText("Draw!");
            }
            menuGrid.add(winMessage, 0, 3);
        });

        start3.setOnAction(e -> {
            modeChoice = ENVIRONMENT_VS_ENVIRONMENT;

            createArena(menuGrid, menuStack);

            Text winMessage = new Text();
            if (winnerX && !winnerO) {
                winMessage.setText("X wins!");
            } else if (winnerO && !winnerX) {
                winMessage.setText("O wins!");
            } else {
                    winMessage.setText("Draw!");
            }
            menuGrid.add(winMessage, 0, 3);

        });
        Button exit = new Button("EXIT");
        menuGrid.add(exit, 3, 3);
        exit.prefWidthProperty().bind(Bindings.min(menuStack.widthProperty().divide(3),
                menuStack.heightProperty().divide(3)));
        exit.prefHeightProperty().bind(Bindings.min(menuStack.widthProperty().divide(5),
                menuStack.heightProperty().divide(30)));

        exit.setOnAction(e -> {
            System.exit(0);
        });

    }

    /**
     * Method to remove any existing win message
     * @param grid GridPane for teh game
     */
    static void removeMessage(GridPane grid) {
        // Find and remove any existing win message from the grid
        ObservableList<Node> children = grid.getChildren();
        for (Node node : children) {
            if (node instanceof Text && GridPane.getRowIndex(node) == 3) {
                grid.getChildren().remove(node);
                break; // Stop loop after removing the first win message
            }
        }
    }

    /**
     * Updates the message on the grid
     * @param grid GridPane for the game
     * @param message Win message from the game
     */
    public static void updateMessage(GridPane grid, String message) {
        // Find and remove any existing win message from the grid
        ObservableList<Node> children = grid.getChildren();
        for (Node node : children) {
            if (node instanceof Text && GridPane.getRowIndex(node) == 3) {
                grid.getChildren().remove(node);
                break; // Stop loop after removing the first win message
            }
        }

        // Create a new Text node with the winning message
        Text winMessage = new Text(message);

        // Add the Text node to the grid
        grid.add(winMessage, 0, 3);

    }

    /**
     * Checks if any player has won
     */
    public static void checkWinner()
    {
        int num = 0;

        // Win conditions for player X
        if (board[0][0] == 1 && board[0][1] == 1 && board[0][2] == 1) {
            num++;
        }
        if (board[1][0] == 1 && board[1][1] == 1 && board[1][2] == 1) {
            num++;
        }
        if (board[2][0] == 1 && board[2][1] == 1 && board[2][2] == 1) {
            num++;
        }
        if (board[0][0] == 1 && board[1][0] == 1 && board[2][0] == 1) {
            num++;
        }
        if (board[0][1] == 1 && board[1][1] == 1 && board[2][1] == 1) {
            num++;
        }
        if (board[0][2] == 1 && board[1][2] == 1 && board[2][2] == 1) {
            num++;
        }
        if (board[0][0] == 1 && board[1][1] == 1 && board[2][2] == 1) {
            num++;
        }
        if (board[2][0] == 1 && board[1][1] == 1 && board[0][2] == 1) {
            num++;
        }

        // Win conditions for player O
        if (board[0][0] == 0 && board[0][1] == 0 && board[0][2] == 0) {
            num--;
        }
        if (board[1][0] == 0 && board[1][1] == 0 && board[1][2] == 0) {
            num--;
        }
        if (board[2][0] == 0 && board[2][1] == 0 && board[2][2] == 0) {
            num--;
        }
        if (board[0][0] == 0 && board[1][0] == 0 && board[2][0] == 0) {
            num--;
        }
        if (board[0][1] == 0 && board[1][1] == 0 && board[2][1] == 0) {
            num--;
        }
        if (board[0][2] == 0 && board[1][2] == 0 && board[2][2] == 0) {
            num--;
        }

        if (board[0][0] == 0 && board[1][1] == 0 && board[2][2] == 0) {
            num--;
        }
        if (board[2][0] == 0 && board[1][1] == 0 && board[0][2] == 0) {
            num--;
        }

        // Set the winner
        if (num > 0) // If num is positive, player X has won
        {
            winnerX = true;
            winnerO = false;
        }
        else if (num < 0) // If num is negative, player O has won
        {
            winnerO = true;
            winnerX = false;
        }
        else // If num is 0, draw
        {
            winnerX = false;
            winnerO = false;
        }
    }

    /**
     * Main method launches application
     * @param args Unused
     */
    public static void main(String[] args) {
        Application.launch(args);
    }

}