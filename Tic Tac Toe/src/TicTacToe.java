import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TicTacToe
{
    int screenWidth = 600;
    int screenHeight =650;
    
    JFrame window = new JFrame("Tic-Tac-Toe"); //window like the app itself
    JLabel textLabel = new JLabel(); //Just a label to hold and format texts.
    JButton scores = new JButton();
    JPanel screen = new JPanel(); // holds labels.
    JPanel gamePanel = new JPanel(); // actual tictactoe panel in the window.
    JPanel scoreBoard = new JPanel();

    JButton[][] board = new JButton[3][3];

    
    
    

    
    String playerX = "X";
    String playerO = "O";
    String CurrentPlayer =  playerX;
    boolean gameOver = false;
    int turns = 0;
    int xScores =0;
    int oScores = 0;
    boolean restart = false;
    boolean tie = false;
    
    TicTacToe()
    {
        window.setVisible(true);
        window.setSize(screenWidth,screenHeight);
        window.setLocationRelativeTo(null);
        window.setResizable(true);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new BorderLayout());

        textLabel.setBackground(Color.darkGray); //Background color
        textLabel.setForeground(Color.white); // Font color
        textLabel.setFont(new Font("Arial",Font.BOLD,50));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("Tic-Tac-Toe");
        textLabel.setOpaque(true);

        gamePanel.setLayout(new GridLayout(3,3));
        gamePanel.setBackground(Color.darkGray);
        
        // Scoreboard
        scores.setBackground(Color.darkGray); //Background color
        scores.setForeground(Color.white); // Font color
        scores.setFont(new Font("Arial",Font.BOLD,50));
        scores.setHorizontalAlignment(JLabel.CENTER);
        scores.setText("X: "+xScores+"    O: "+oScores);
        scores.setOpaque(true);
        
        
        
        
        // Restart button
        JButton restart_button= new JButton();
        scoreBoard.setBackground(Color.DARK_GRAY);
        scoreBoard.add(restart_button);
        restart_button.setBackground(Color.DARK_GRAY);
        restart_button.setForeground(Color.white);
        restart_button.setFont(new Font("Arial",Font.BOLD,30));
        restart_button.setText("Restart");
        restart_button.setFocusable(false);

       
        restart_button.addActionListener(new ActionListener()
        {         
            public void actionPerformed(ActionEvent e)
            {
                  reset_values();
            }       
        });     
        




        // X and O Grid
        for(int row =0;row<3;row++){
            for (int col = 0; col<3; col++)
            {
                JButton tile = new JButton();
                board[row][col] = tile;
                gamePanel.add(tile);
                tile.setBackground(Color.DARK_GRAY);
                tile.setForeground(Color.white);
                tile.setFont(new Font("Arial",Font.BOLD,120));
                tile.setFocusable(false);
                
               

              
                tile.addActionListener(new ActionListener()
                 {
                    public void actionPerformed(ActionEvent e)
                    {
                        if (gameOver)
                            return;
                        
                        if(restart == false)
                        {
                            JButton tile = (JButton)e.getSource();
                            
                            if (tile.getText()=="") //to prevent a tile from getting overwritten when clicked again.
                            {
                                tile.setText(CurrentPlayer);
                                turns++;
                                checkWinner();
                                if(!gameOver)
                                {
                                    if (CurrentPlayer == playerX){
                                    CurrentPlayer = playerO;
                                    textLabel.setText(CurrentPlayer +"'s turn");
                                }
                                else{
                                    CurrentPlayer = playerX;
                                    textLabel.setText(CurrentPlayer +"'s turn");
                                }
                                }
                            }
                        }
                    }

                });
            }
        }

        
       

        screen.setLayout(new BorderLayout());
        screen.add(textLabel);
        window.add(screen,BorderLayout.NORTH);
        window.add(gamePanel);
        scoreBoard.add(scores);
        window.add(scoreBoard, BorderLayout.SOUTH);
    }

     void checkWinner()
     {

            // horizontal
            for(int r = 0; r<3; r++)
            {
                if(board[r][0].getText() =="")
                    continue;
                if(board[r][0].getText() == board[r][1].getText() && board[r][1].getText()==board[r][2].getText()){
                    for(int i = 0; i<3;i++)
                    {
                        setWinner(board[r][i]);
                    }
                    gameOver = true;
                    return;
                }
            }
            // vertical
            for(int c =0; c<3; c++)
            {
                if (board[0][c].getText() == "")
                    continue;
                if(board[0][c].getText() == board[1][c].getText() && board[1][c].getText()== board[2][c].getText())
                {
                     for(int i = 0; i<3;i++)
                    {
                        setWinner(board[i][c]);
                    }
                    gameOver = true;
                    return;
                }
            }

            //Diagonal
            if(board[0][0].getText() == board[1][1].getText() && board[1][1].getText() == board[2][2].getText() && board[0][0].getText()!= "")
            {
                 for(int i = 0; i<3;i++)
                    {
                        setWinner(board[i][i]);
                    }
                    gameOver = true;
                    return;
            }
            
            else if(board[0][2].getText() == board[1][1].getText() && board[1][1].getText() == board[2][0].getText() && board[0][2].getText()!= "")
            {
                
               setWinner(board[0][2]);
               setWinner(board[1][1]);
               setWinner(board[2][0]);
               gameOver = true;
               return;
            
            }
            

            // Tie
             if(turns ==9)
             {
                for(int r = 0; r<3; r++)
                {
                    for(int c= 0;c<3; c++)
                    {
                        setTie(board[r][c]);
                    }
                }
                gameOver = true;
                return;
              
             }
             
             
            
            
          
        }

    void setWinner(JButton tile)
    {
        tile.setForeground(Color.green);
        tile.setBackground(Color.gray);
        textLabel.setText(CurrentPlayer +" is the winner!");
        if(tie == false)
             {
                if (CurrentPlayer == playerX)
                {
                    xScores++;
                    System.out.println("Player x scores:" +xScores);
                    scores.setText("X: "+xScores/3+"    O: "+oScores/3);
                   
                }
                else if(CurrentPlayer == playerO)
                {
                    oScores++;
                    System.out.println("Player o scores:" +oScores);
                    scores.setText("X: "+xScores/3+"    O: "+oScores/3);
                    
                }
             }
    }
    void setTie(JButton tile)
    {
        textLabel.setForeground(Color.ORANGE);
        tile.setBackground(Color.gray);
        textLabel.setText("It's a tie!");
        tie = true;
    }
    void reset_values()
    {
        
        
        for(int i = 0; i<3; i++)  
        {
            for(int j= 0; j<3; j++)
            {
                board[i][j].setText("");     
                board[i][j].setForeground(Color.white);
                board[i][j].setBackground(Color.DARK_GRAY);
            }           
        }
        gameOver = false;
        turns = 0;
        textLabel.setForeground(Color.white);
        tie = false;
       
         
        

    }
}
