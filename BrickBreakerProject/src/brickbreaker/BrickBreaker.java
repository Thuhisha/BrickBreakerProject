package brickbreaker;

import java.util.Scanner;

public class BrickBreaker {

    static char grid[][] = {
            {'w','w','w','w','w','w','w'},
            {'w',' ',' ',' ',' ',' ','w'},
            {'w',' ','1','1','1',' ','w'},
            {'w',' ','1','1','1',' ','w'},
            {'w',' ',' ',' ',' ',' ','w'},
            {'w',' ',' ',' ',' ',' ','w'},
            {'w','g','g','o','g','g','w'}
    };

    static int ballCount = 5;
    static int ballRow = 6;
    static int ballCol = 3;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true)
        {
            displayGrid();

            System.out.println("\nEnter Command (St / Lt / Rt / Exit): ");
            String cmd = sc.next();

            if(cmd.equalsIgnoreCase("St"))
            {
                moveStraight();
            }
            else if(cmd.equalsIgnoreCase("Lt"))
            {
                moveLeft();
            }
            else if(cmd.equalsIgnoreCase("Rt"))
            {
                moveRight();
            }
            else if(cmd.equalsIgnoreCase("Exit"))
            {
                break;
            }
        }
    }

    static void displayGrid()
    {
        for(int i=0;i<7;i++)
        {
            for(int j=0;j<7;j++)
            {
                System.out.print(grid[i][j]+" ");
            }
            System.out.println();
        }

        System.out.println("Ball count: "+ballCount);
    }

    static void moveStraight()
    {
        for(int i=ballRow-1;i>=0;i--)
        {
            if(grid[i][ballCol]=='1')
            {
                grid[i][ballCol]=' ';
                ballCount--;
                break;
            }
        }
    }

    static void moveLeft()
    {
        int r = ballRow-1;
        int c = ballCol-1;

        while(r>=0 && c>=0)
        {
            if(grid[r][c]=='w')
            {
                c = c+2;
            }

            else if(grid[r][c]=='1')
            {
                grid[r][c]=' ';
                ballCount--;
                break;
            }

            r--;
            c--;
        }
    }

    static void moveRight()
    {
        int r = ballRow-1;
        int c = ballCol+1;

        while(r>=0 && c<7)
        {
            if(grid[r][c]=='w')
            {
                c = c-2;
            }

            else if(grid[r][c]=='1')
            {
                grid[r][c]=' ';
                ballCount--;
                break;
            }

            r--;
            c++;
        }
    }
}