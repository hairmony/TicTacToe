package com.example.tictactoev3;

import javafx.beans.binding.Bindings;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;

public class PVE extends TicTacToe implements TicTacConstants {
    public PVE() {
    }

    /**
     * Creates the arena & simulates game for PvE mode
     * @param grid GridPane for the game
     * @param game StackPane for the game
     */
    public static void createPVEArena(GridPane grid,StackPane game) {

        //Creating individual buttons so we can call them by name
        //Binding the buttons to the screen so it scales with the size
        Button button1 = new Button(" ");
        grid.add(button1, 0, 0);
        button1.prefWidthProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));
        button1.prefHeightProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));

        Button button2 = new Button(" ");
        grid.add(button2, 0, 1);
        button2.prefWidthProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));
        button2.prefHeightProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));

        Button button3 = new Button(" ");
        grid.add(button3, 0, 2);
        button3.prefWidthProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));
        button3.prefHeightProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));

        Button button4 = new Button(" ");
        grid.add(button4, 1, 0);
        button4.prefWidthProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));
        button4.prefHeightProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));

        Button button5 = new Button(" ");
        grid.add(button5, 1, 1);
        button5.prefWidthProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));
        button5.prefHeightProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));

        Button button6 = new Button(" ");
        grid.add(button6, 1, 2);
        button6.prefWidthProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));
        button6.prefHeightProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));

        Button button7 = new Button(" ");
        grid.add(button7, 2, 0);
        button7.prefWidthProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));
        button7.prefHeightProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));

        Button button8 = new Button(" ");
        grid.add(button8, 2, 1);
        button8.prefWidthProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));
        button8.prefHeightProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));

        Button button9 = new Button(" ");
        grid.add(button9, 2, 2);
        button9.prefWidthProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));
        button9.prefHeightProperty().bind(Bindings.min(game.widthProperty().divide(3),
                game.heightProperty().divide(3)));



        for (int i = 0; i < 9; i++) {

            //When a button is clicked
            button1.setOnAction(e -> {
                //if no winner is determined goes into the button
                if (!winnerO&!winnerX) {
                    //if the box is empty
                    if (button1.getText().equals(" ")) {
                        //set the text to X and the coresponding board value to 1
                        button1.setText("X");
                        board[0][0] = 1;
                        count++;
                        checkWinner();
                        //if no winner is determined
                        if (!winnerO&!winnerX) {
                            //computer determines best move based on points algorithm
                            bestMove(button1, button2, button3, button4, button5, button6, button7, button8, button9);
                            checkWinner();
                        }

                    }
                }
                if (winnerX && !winnerO) {
                    TicTacToe.winnerX = true;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "X wins!");
                } else if (winnerO && !winnerX) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = true;
                    TicTacToe.updateMessage(grid, "O wins!");
                } else if (!winnerX && !winnerO && count == 9) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "Draw!");
                }
            });

            button2.setOnAction(e -> {
                if (!winnerO&!winnerX) {
                    if (button2.getText().equals(" ")) {
                        button2.setText("X");
                        board[0][1] = 1;
                        count++;
                        checkWinner();
                        if (!winnerO&!winnerX) {
                            bestMove(button1, button2, button3, button4, button5, button6, button7, button8, button9);
                            checkWinner();
                        }
                    }
                }
                if (winnerX && !winnerO) {
                    TicTacToe.winnerX = true;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "X wins!");
                } else if (winnerO && !winnerX) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = true;
                    TicTacToe.updateMessage(grid, "O wins!");
                } else if (!winnerX && !winnerO && count == 9) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "Draw!");
                }
            });

            button3.setOnAction(e -> {
                if (!winnerO&!winnerX) {
                    if (button3.getText().equals(" ")) {
                        button3.setText("X");
                        board[0][2] = 1;
                        count++;
                        checkWinner();
                        if (!winnerO&!winnerX) {
                            bestMove(button1, button2, button3, button4, button5, button6, button7, button8, button9);
                            checkWinner();
                        }
                    }
                }
                if (winnerX && !winnerO) {
                    TicTacToe.winnerX = true;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "X wins!");
                } else if (winnerO && !winnerX) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = true;
                    TicTacToe.updateMessage(grid, "O wins!");
                } else if (!winnerX && !winnerO && count == 9) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "Draw!");
                }
            });

            button4.setOnAction(e -> {
                if (!winnerO&!winnerX) {

                    if (button4.getText().equals(" ")) {
                        button4.setText("X");
                        board[1][0] = 1;
                        count++;
                        checkWinner();
                        if (!winnerO&!winnerX) {
                            bestMove(button1, button2, button3, button4, button5, button6, button7, button8, button9);
                            checkWinner();
                        }
                    }
                }


                if (winnerX && !winnerO) {
                    TicTacToe.winnerX = true;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "X wins!");
                } else if (winnerO && !winnerX) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = true;
                    TicTacToe.updateMessage(grid, "O wins!");
                } else if (!winnerX && !winnerO && count == 9) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "Draw!");
                }



            });

            button5.setOnAction(e -> {
                if (!winnerO&!winnerX) {

                    if (button5.getText().equals(" ")) {
                        button5.setText("X");
                        board[1][1] = 1;
                        count++;
                        checkWinner();
                        if (!winnerO&!winnerX) {
                            bestMove(button1, button2, button3, button4, button5, button6, button7, button8, button9);
                            checkWinner();
                        }
                    }
                }

                playerXTurn=!playerXTurn;
                if (winnerX && !winnerO) {
                    TicTacToe.winnerX = true;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "X wins!");
                } else if (winnerO && !winnerX) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = true;
                    TicTacToe.updateMessage(grid, "O wins!");
                } else if (!winnerX && !winnerO && count == 9) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "Draw!");
                }
            });

            button6.setOnAction(e -> {
                if (!winnerO&!winnerX) {
                    if (button6.getText().equals(" ")) {
                        button6.setText("X");
                        board[1][2] = 1;
                        count++;
                        checkWinner();
                        if (!winnerO&!winnerX) {
                            bestMove(button1, button2, button3, button4, button5, button6, button7, button8, button9);
                            checkWinner();
                        }
                    }
                }
                playerXTurn=!playerXTurn;
                if (winnerX && !winnerO) {
                    TicTacToe.winnerX = true;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "X wins!");
                } else if (winnerO && !winnerX) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = true;
                    TicTacToe.updateMessage(grid, "O wins!");
                } else if (!winnerX && !winnerO && count == 9) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "Draw!");
                }
            });

            button7.setOnAction(e -> {
                if (!winnerO&!winnerX) {
                    if (button7.getText().equals(" ")) {
                        button7.setText("X");
                        board[2][0] = 1;
                        count++;
                        checkWinner();
                        if (!winnerO&!winnerX) {
                            bestMove(button1, button2, button3, button4, button5, button6, button7, button8, button9);
                            checkWinner();
                        }
                    }
                }
                if (winnerX && !winnerO) {
                    TicTacToe.winnerX = true;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "X wins!");
                } else if (winnerO && !winnerX) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = true;
                    TicTacToe.updateMessage(grid, "O wins!");
                } else if (!winnerX && !winnerO && count == 9) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "Draw!");
                }
            });

            button8.setOnAction(e -> {
                if (!winnerO&!winnerX) {
                    if (button8.getText().equals(" ")) {
                        button8.setText("X");
                        board[2][1] = 1;
                        count++;
                        checkWinner();
                        if (!winnerO&!winnerX) {
                            bestMove(button1, button2, button3, button4, button5, button6, button7, button8, button9);
                            checkWinner();
                        }
                    }
                }
                if (winnerX && !winnerO) {
                    TicTacToe.winnerX = true;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "X wins!");
                } else if (winnerO && !winnerX) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = true;
                    TicTacToe.updateMessage(grid, "O wins!");
                } else if (!winnerX && !winnerO && count == 9) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "Draw!");
                }
            });

            button9.setOnAction(e -> {
                if (!winnerO&!winnerX) {
                    if (button9.getText().equals(" ")) {
                        button9.setText("X");
                        board[2][2] = 1;
                        count++;
                        checkWinner();
                        if (!winnerO&!winnerX) {
                            bestMove(button1, button2, button3, button4, button5, button6, button7, button8, button9);
                            checkWinner();
                        }
                    }
                }
                if (winnerX && !winnerO) {
                    TicTacToe.winnerX = true;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "X wins!");
                } else if (winnerO && !winnerX) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = true;
                    TicTacToe.updateMessage(grid, "O wins!");
                } else if (!winnerX && !winnerO && count == 9) {
                    TicTacToe.winnerX = false;
                    TicTacToe.winnerO = false;
                    TicTacToe.updateMessage(grid, "Draw!");
                }
            });
        }
    }

    /**
     * Picks the best move for the computer
     * @param button1 button to be set by computer to O
     * @param button2 button to be set by computer to O
     * @param button3 button to be set by computer to O
     * @param button4 button to be set by computer to O
     * @param button5 button to be set by computer to O
     * @param button6 button to be set by computer to O
     * @param button7 button to be set by computer to O
     * @param button8 button to be set by computer to O
     * @param button9 button to be set by computer to O
     */
    public static void bestMove(Button button1,Button button2,Button button3,Button button4,Button button5,Button button6,Button button7,Button button8,Button button9){
        int points=0,position=0;
        int temp=0;
        boolean moveDone = false;
        //Always check if it can win first
        moveDone=canWin(button1,button2,button3,button4,button5,button6,button7,button8,button9);

        if (!moveDone){
            //if it cannot win it will then try to block the user
            moveDone=canLose(button1,button2,button3,button4,button5,button6,button7,button8,button9);
        }
        if(!moveDone){
            //if it cannot win or block it will take the space with the highest value
            //if a square in a line connecting to the point in question has a X the value of the square is decremented by 1
            //if a square in a line connecting to the point in question has a O the value of the square is incremented by 1
            //The square with the highest value is then chosen


            //Bot goes first, picks random move to make it more interesting
            if (board[0][0]==-1 && board[0][1]==-1 && board[0][2]==-1 && board[1][0]==-1 && board[1][1]==-1 && board[1][2]==-1 && board[2][0]==-1 && board[2][1]==-1 && board[2][2]==-1){
                int random1, random2;
                random1=(int)(Math.random()*(2));
                random2=(int)(Math.random()*(2));
                board[random1][random2]=0;
                if (random1==0&&random2==0){button1.setText("O");}
                if (random1==0&&random2==1){button2.setText("O");}
                if (random1==0&&random2==2){button3.setText("O");}
                if (random1==1&&random2==0){button4.setText("O");}
                if (random1==1&&random2==1){button5.setText("O");}
                if (random1==1&&random2==2){button6.setText("O");}
                if (random1==2&&random2==0){button7.setText("O");}
                if (random1==2&&random2==1){button8.setText("O");}
                if (random1==2&&random2==2){button9.setText("O");}
            }
            else {
                //Corner 1
                if (board[0][0] == -1) {
                    temp += corners;
                    if (board[0][1] == 0) {
                        temp += 1;
                    }
                    if (board[0][1] == 1) {
                        temp -= 1;
                    }
                    if (board[0][2] == 0) {
                        temp += 1;
                    }
                    if (board[0][2] == 1) {
                        temp -= 1;
                    }
                    if (board[1][0] == 0) {
                        temp += 1;
                    }
                    if (board[1][0] == 1) {
                        temp -= 1;
                    }
                    if (board[2][0] == 0) {
                        temp += 1;
                    }
                    if (board[2][0] == 1) {
                        temp -= 1;
                    }
                    if (board[1][1] == 0) {
                        temp += 1;
                    }
                    if (board[1][1] == 1) {
                        temp -= 1;
                    }
                    if (board[2][2] == 0) {
                        temp += 1;
                    }
                    if (board[2][2] == 1) {
                        temp -= 1;
                    }
                    if (temp > points) {
                        position = 1;
                        points = temp;
                    }
                    temp = 0;
                }
                //Side1
                if (board[0][1] == -1) {
                    temp += sides;
                    if (board[0][0] == 0) {
                        temp += 1;
                    }
                    if (board[0][0] == 1) {
                        temp -= 1;
                    }
                    if (board[0][2] == 0) {
                        temp += 1;
                    }
                    if (board[0][2] == 1) {
                        temp -= 1;
                    }
                    if (board[1][1] == 0) {
                        temp += 1;
                    }
                    if (board[1][1] == 1) {
                        temp -= 1;
                    }
                    if (board[2][1] == 0) {
                        temp += 1;
                    }
                    if (board[2][1] == 1) {
                        temp -= 1;
                    }
                    if (temp > points) {
                        position = 2;
                        points = temp;
                    }
                    temp = 0;
                }
                //Corner2
                if (board[0][2] == -1) {
                    temp += corners;
                    if (board[0][0] == 0) {
                        temp += 1;
                    }
                    if (board[0][0] == 1) {
                        temp -= 1;
                    }
                    if (board[0][1] == 0) {
                        temp += 1;
                    }
                    if (board[0][1] == 1) {
                        temp -= 1;
                    }
                    if (board[1][2] == 0) {
                        temp += 1;
                    }
                    if (board[1][2] == 1) {
                        temp -= 1;
                    }
                    if (board[2][2] == 0) {
                        temp += 1;
                    }
                    if (board[2][2] == 1) {
                        temp -= 1;
                    }
                    if (board[1][1] == 0) {
                        temp += 1;
                    }
                    if (board[1][1] == 1) {
                        temp -= 1;
                    }
                    if (board[2][0] == 0) {
                        temp += 1;
                    }
                    if (board[2][0] == 1) {
                        temp -= 1;
                    }
                    if (temp > points) {
                        position = 3;
                        points = temp;
                    }
                    temp = 0;
                }
                //Side2
                if (board[1][0] == -1) {
                    temp += sides;
                    if (board[0][0] == 0) {
                        temp += 1;
                    }
                    if (board[0][0] == 1) {
                        temp -= 1;
                    }
                    if (board[2][0] == 0) {
                        temp += 1;
                    }
                    if (board[2][0] == 1) {
                        temp -= 1;
                    }
                    if (board[1][1] == 0) {
                        temp += 1;
                    }
                    if (board[1][1] == 1) {
                        temp -= 1;
                    }
                    if (board[1][2] == 0) {
                        temp += 1;
                    }
                    if (board[1][2] == 1) {
                        temp -= 1;
                    }
                    if (temp > points) {
                        position = 4;
                        points = temp;
                    }
                    temp = 0;
                }
                //Center
                if (board[1][1] == -1) {
                    temp += center;
                    if (board[0][0] == 0) {
                        temp += 1;
                    }
                    if (board[0][0] == 1) {
                        temp -= 1;
                    }
                    if (board[1][0] == 0) {
                        temp += 1;
                    }
                    if (board[1][0] == 1) {
                        temp -= 1;
                    }
                    if (board[2][0] == 0) {
                        temp += 1;
                    }
                    if (board[2][0] == 1) {
                        temp -= 1;
                    }
                    if (board[0][1] == 0) {
                        temp += 1;
                    }
                    if (board[0][1] == 1) {
                        temp -= 1;
                    }
                    if (board[0][2] == 0) {
                        temp += 1;
                    }
                    if (board[0][2] == 1) {
                        temp -= 1;
                    }
                    if (board[1][2] == 0) {
                        temp += 1;
                    }
                    if (board[1][2] == 1) {
                        temp -= 1;
                    }
                    if (temp > points) {
                        position = 5;
                        points = temp;
                    }
                    temp = 0;
                }
                //Side3
                if (board[1][2] == -1) {
                    temp += sides;
                    if (board[1][1] == 0) {
                        temp += 1;
                    }
                    if (board[1][1] == 1) {
                        temp -= 1;
                    }
                    if (board[1][0] == 0) {
                        temp += 1;
                    }
                    if (board[1][0] == 1) {
                        temp -= 1;
                    }
                    if (board[0][2] == 0) {
                        temp += 1;
                    }
                    if (board[0][2] == 1) {
                        temp -= 1;
                    }
                    if (board[2][2] == 0) {
                        temp += 1;
                    }
                    if (board[2][2] == 1) {
                        temp -= 1;
                    }
                    if (temp > points) {
                        position = 6;
                        points = temp;
                    }
                    temp = 0;
                }
                //Corner3
                if (board[2][0] == -1) {
                    temp += corners;
                    if (board[2][1] == 0) {
                        temp += 1;
                    }
                    if (board[2][1] == 1) {
                        temp -= 1;
                    }
                    if (board[2][2] == 0) {
                        temp += 1;
                    }
                    if (board[2][2] == 1) {
                        temp -= 1;
                    }
                    if (board[1][0] == 0) {
                        temp += 1;
                    }
                    if (board[1][0] == 1) {
                        temp -= 1;
                    }
                    if (board[0][0] == 0) {
                        temp += 1;
                    }
                    if (board[0][0] == 1) {
                        temp -= 1;
                    }
                    if (board[1][1]==0){
                        temp+=1;
                    }
                    if (board[1][1]==1){
                        temp-=1;
                    }
                    if (board[0][2]==0){
                        temp+=1;
                    }
                    if (board[0][2]==1){
                        temp-=1;
                    }
                    if (temp > points) {
                        position = 7;
                        points = temp;
                    }
                    temp = 0;
                }
                //Side4
                if(board[2][1]==-1){
                    temp+=sides;
                    if (board[2][0]==0){
                        temp+=1;
                    }
                    if (board[2][0]==1){
                        temp-=1;
                    }
                    if (board[2][2]==0){
                        temp+=1;
                    }
                    if (board[2][2]==1){
                        temp-=1;
                    }
                    if (board[1][1]==0){
                        temp+=1;
                    }
                    if (board[1][1]==1){
                        temp-=1;
                    }
                    if (board[0][1]==0){
                        temp+=1;
                    }
                    if (board[0][1]==1){
                        temp-=1;
                    }
                    if (temp > points) {
                        position = 8;
                        points = temp;
                    }
                    temp = 0;
                }
                //Corner4
                if(board[2][2]==-1){
                    temp+=corners;
                    if (board[2][1]==0){
                        temp+=1;
                    }
                    if (board[2][1]==-1){
                        temp-=1;
                    }
                    if (board[2][0]==0){
                        temp+=1;
                    }
                    if (board[2][0]==-1){
                        temp-=1;
                    }
                    if (board[1][2]==0){
                        temp+=1;
                    }
                    if (board[1][2]==-1){
                        temp-=1;
                    }
                    if (board[0][2]==0){
                        temp+=1;
                    }
                    if (board[0][2]==-1){
                        temp-=1;
                    }
                    if (board[1][1]==0){
                        temp+=1;
                    }
                    if (board[1][1]==1){
                        temp-=1;
                    }
                    if (board[0][0]==0){
                        temp+=1;
                    }
                    if (board[0][0]==1){
                        temp-=1;
                    }
                    if (temp > points) {
                        position = 9;
                    }
                }

                //Checks what the value of position is to assign the correct square
                if (position==1){
                    board[0][0]=0;
                    count++;
                    button1.setText("O");
                }
                if (position==2){
                    board[0][1]=0;
                    count++;
                    button2.setText("O");
                }
                if (position==3){
                    board[0][2]=0;
                    count++;
                    button3.setText("O");
                }
                if (position==4){
                    board[1][0]=0;
                    count++;
                    button4.setText("O");
                }
                if (position==5){
                    board[1][1]=0;
                    count++;
                    button5.setText("O");
                }
                if (position==6){
                    board[1][2]=0;
                    count++;
                    button6.setText("O");
                }
                if (position==7){
                    board[2][0]=0;
                    count++;
                    button7.setText("O");
                }
                if (position==8){
                    board[2][1]=0;
                    count++;
                    button8.setText("O");
                }
                if (position==9){
                    board[2][2]=0;
                    count++;
                    button9.setText("O");
                }
            }
        }
    }

    /**
     * Checks if the computer can win
     * @param button1 button to be set by computer to O
     * @param button2 button to be set by computer to O
     * @param button3 button to be set by computer to O
     * @param button4 button to be set by computer to O
     * @param button5 button to be set by computer to O
     * @param button6 button to be set by computer to O
     * @param button7 button to be set by computer to O
     * @param button8 button to be set by computer to O
     * @param button9 button to be set by computer to O
     */
    public static boolean canWin(Button button1,Button button2,Button button3,Button button4,Button button5,Button button6,Button button7,Button button8,Button button9){
        boolean moveDone=false;
        //checks each line square by square to see if it can win. -1 means an empty square and 0 means a computers square
        //if it can win it places the 0, and sets moveDone to true
        if (board[0][0]==-1 && board[0][1]==0 && board[0][2]==0){
            board[0][0]=0;
            count++;
            button1.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][0]==0 && board[0][1]==-1 && board[0][2]==0){
            board[0][1]=0;
            count++;
            button2.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][0]==0 && board[0][1]==0 && board[0][2]==-1){
            board[0][2]=0;
            count++;
            button3.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[1][0]==-1 && board[1][1]==0 && board[1][2]==0){
            board[1][0]=0;
            count++;
            button4.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[1][0]==0 && board[1][1]==-1 && board[1][2]==0){
            board[1][1]=0;
            count++;
            button5.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[1][0]==0 && board[1][1]==0 && board[1][2]==-1){
            board[1][2]=0;
            count++;
            button6.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[2][0]==-1 && board[2][1]==0 && board[2][2]==0){
            board[2][0]=0;
            count++;
            button7.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[2][0]==0 && board[2][1]==-1 && board[2][2]==0){
            board[2][1]=0;
            count++;
            button8.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[2][0]==0 && board[2][1]==0 && board[2][2]==-1){
            board[2][2]=0;
            count++;
            button9.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][0]==-1 && board[1][0]==0 && board[2][0]==0){
            board[0][0]=0;
            count++;
            button1.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][0]==0 && board[1][0]==-1 && board[2][0]==0){
            board[1][0]=0;
            count++;
            button4.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][0]==0 && board[1][0]==0 && board[2][0]==-1){
            board[2][0]=0;
            count++;
            button7.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][1]==-1 && board[1][1]==0 && board[2][1]==0){
            board[0][1]=0;
            count++;
            button2.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][1]==0 && board[1][1]==-1 && board[2][1]==0){
            board[1][1]=0;
            count++;
            button5.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][1]==0 && board[1][1]==0 && board[2][1]==-1){
            board[2][1]=0;
            count++;
            button8.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][2]==-1 && board[1][2]==0 && board[2][2]==0){
            board[0][2]=0;
            count++;
            button3.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][2]==0 && board[1][2]==-1 && board[2][2]==0){
            board[1][2]=0;
            count++;
            button8.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][2]==0 && board[1][2]==0 && board[2][2]==-1){
            board[2][2]=0;
            count++;
            button9.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][0]==-1 && board[1][1]==0 && board[2][2]==0){
            board[0][0]=0;
            count++;
            button1.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][0]==0 && board[1][1]==-1 && board[2][2]==0){
            board[1][1]=0;
            count++;
            button5.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][0]==0 && board[1][1]==0 && board[2][2]==-1){
            board[2][2]=0;
            count++;
            button9.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][2]==-1 && board[1][1]==0 && board[2][0]==0){
            board[0][2]=0;
            count++;
            button3.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][2]==0 && board[1][1]==-1 && board[2][0]==0){
            board[1][1]=0;
            count++;
            button5.setText("O");
            checkWinner();
            moveDone=true;
        }

        else if (board[0][2]==0 && board[1][1]==0 && board[2][0]==-1){
            board[2][0]=0;
            count++;
            button7.setText("O");
            checkWinner();
            moveDone=true;
        }

        return moveDone;
    }
    /**
     * Checks if the computer can block the user
     * @param button1 button to be set by computer to O
     * @param button2 button to be set by computer to O
     * @param button3 button to be set by computer to O
     * @param button4 button to be set by computer to O
     * @param button5 button to be set by computer to O
     * @param button6 button to be set by computer to O
     * @param button7 button to be set by computer to O
     * @param button8 button to be set by computer to O
     * @param button9 button to be set by computer to O
     */
    public static boolean canLose(Button button1,Button button2,Button button3,Button button4,Button button5,Button button6,Button button7,Button button8,Button button9){
        boolean moveDone=false;

        //checks each line square by square to see if it can win. -1 means an empty square and 1 means a enemy occupied square
        //if it can block the user it places the 0, and sets moveDone to true

        if (board[0][0]==-1 && board[0][1]==1 && board[0][2]==1){
            board[0][0]=0;
            button1.setText("O");
            count++;
            moveDone=true;
        }

        else if (board[0][0]==1 && board[0][1]==-1 && board[0][2]==1){
            board[0][1]=0;
            button2.setText("O");
            count++;
            moveDone=true;
        }

        else if (board[0][0]==1 && board[0][1]==1 && board[0][2]==-1){
            board[0][2]=0;
            button3.setText("O");
            count++;
            moveDone=true;
        }

        else if (board[1][0]==-1 && board[1][1]==1 && board[1][2]==1){
            board[1][0]=0;
            count++;
            button4.setText("O");
            moveDone=true;
        }

        else if (board[1][0]==1 && board[1][1]==-1 && board[1][2]==1){
            board[1][1]=0;
            count++;
            button5.setText("O");
            moveDone=true;
        }

        else if (board[1][0]==1 && board[1][1]==1 && board[1][2]==-1){
            board[1][2]=0;
            count++;
            button6.setText("O");
            moveDone=true;
        }

        else if (board[2][0]==-1 && board[2][1]==1 && board[2][2]==1){
            board[2][0]=0;
            count++;
            button7.setText("O");
            moveDone=true;
        }

        else if (board[2][0]==1 && board[2][1]==-1 && board[2][2]==1){
            board[2][1]=0;
            count++;
            button8.setText("O");
            moveDone=true;
        }

        else if (board[2][0]==1 && board[2][1]==1 && board[2][2]==-1){
            board[2][2]=0;
            count++;
            button9.setText("O");
            moveDone=true;
        }

        else if (board[0][0]==-1 && board[1][0]==1 && board[2][0]==1){
            board[0][0]=0;
            count++;
            button1.setText("O");
            moveDone=true;
        }

        else if (board[0][0]==1 && board[1][0]==-1 && board[2][0]==1){
            board[1][0]=0;
            count++;
            button4.setText("O");
            moveDone=true;
        }

        else if (board[0][0]==1 && board[1][0]==1 && board[2][0]==-1){
            board[2][0]=0;
            count++;
            button3.setText("O");
            moveDone=true;
        }

        else if (board[0][1]==-1 && board[1][1]==1 && board[2][1]==1){
            board[0][1]=0;
            count++;
            button2.setText("O");
            moveDone=true;
        }

        else if (board[0][1]==1 && board[1][1]==-1 && board[2][1]==1){
            board[1][1]=0;
            count++;
            button5.setText("O");
            moveDone=true;
        }

        else if (board[0][1]==1 && board[1][1]==1 && board[2][1]==-1){
            board[2][1]=0;
            count++;
            button8.setText("O");
            moveDone=true;
        }

        else if (board[0][2]==-1 && board[1][2]==1 && board[2][2]==1){
            board[0][2]=0;
            count++;
            button3.setText("O");
            moveDone=true;
        }

        else if (board[0][2]==1 && board[1][2]==-1 && board[2][2]==1){
            board[1][2]=0;
            count++;
            button6.setText("O");
            moveDone=true;
        }

        else if (board[0][2]==1 && board[1][2]==1 && board[2][2]==-1){
            board[2][2]=0;
            count++;
            button9.setText("O");
            moveDone=true;
        }

        else if (board[0][0]==-1 && board[1][1]==1 && board[2][2]==1){
            board[0][0]=0;
            count++;
            button1.setText("O");
            moveDone=true;
        }

        else if (board[0][0]==1 && board[1][1]==-1 && board[2][2]==1){
            board[1][1]=0;
            count++;
            button5.setText("O");
            moveDone=true;
        }

        else if (board[0][0]==1 && board[1][1]==1 && board[2][2]==-1){
            board[2][2]=0;
            count++;
            button9.setText("O");
            moveDone=true;
        }

        else if (board[0][2]==-1 && board[1][1]==1 && board[2][0]==1){
            board[0][2]=0;
            count++;
            button3.setText("O");
            moveDone=true;
        }

        else if (board[0][2]==1 && board[1][1]==-1 && board[2][0]==1){
            board[1][1]=0;
            count++;
            button5.setText("O");
            moveDone=true;
        }

        else if (board[0][2]==1 && board[1][1]==1 && board[2][0]==-1){
            board[2][0]=0;
            count++;
            button7.setText("O");
            moveDone=true;
        }
        return moveDone;
    }
}
