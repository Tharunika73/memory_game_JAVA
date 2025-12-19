import java.util.*;
import java.io.*;
public class Main
{
	static int total_row=4;
	static int total_col=4;
	static void enableRawMode() throws IOException, InterruptedException {
		// disable canonical mode, disable echo
		Runtime.getRuntime().exec(new String[] {"sh","-c","stty raw -echo </dev/tty"}).waitFor();
	}

	static void disableRawMode() throws IOException, InterruptedException {
		// restore terminal
		Runtime.getRuntime().exec(new String[] {"sh","-c","stty sane </dev/tty"}).waitFor();
	}
	static void clear() {
		System.out.print("\033[H\033[2J");
		System.out.flush();
	}
	static void println(int inp) {
		System.out.print(inp);
		System.out.print("\r\n");
	}
	static void println(String inp) {
		System.out.print(inp);
		System.out.print("\r\n");
	}
	static void println() {
		System.out.print("\r\n");
	}

	static void display_mat(int [][] board,boolean [][] isOpen,int cur_row,int cur_col) {
		clear();

		println("MEMORY GAME");
		println("Use Arrow Keys to play game");
		println("Enter space to open the boxes!");
		println("Enter 'q' or 'Q' tu quit the game");
		System.out.println("+----+----+----+----+");
		for (int i=0; i<total_row; i++) {
			System.out.print("|");
			for(int j=0; j<total_col; j++) {
				if(isOpen[i][j]) {
					if(i==cur_row&&j==cur_col) {
						System.out.printf("[%2d]|",board[i][j]);
					}
					else {
						System.out.printf(" %2d |",board[i][j]);
					}

				}
				else {
					if(i==cur_row&&j==cur_col) {
						System.out.print("[  ]|");
					}
					else {
						System.out.print("    |");
					}

				}

			}
			println();
			System.out.println("+----+----+----+----+");
		}
	}
	static boolean gamecheck(boolean [][] isOpen) {
		for(int i=0; i<total_row; i++) {
			for(int j=0; j<total_col; j++) {
				if(isOpen[i][j]==false) {
					return false;
				}
			}
		}
		return true;
	}

	static void gameplay(int [][] board,boolean [][] isOpen) throws Exception
	{
		int work_row=0;
		int work_col=0;
		int prev_row=0;
		int prev_col=0;
		int cal_row;
		int cal_col;
		int click=1;
		while(true)
		{
			display_mat(board,isOpen,work_row,work_col);
			if(gamecheck(isOpen)) {
				println("YOU WON!!!");
				break;
			}
			int inp1=System.in.read();
			if(inp1==27)
			{
				int inp2=System.in.read();
				if(inp2==91)
				{
					int inp3=System.in.read();
					int [][] path= {{-1,0},{1,0},{0,1},{0,-1}};
					int path_ind=inp3-65;
					cal_row=work_row+path[path_ind][0];
					cal_col=work_col+path[path_ind][1];
					if(cal_row>=0&&cal_row<total_row&&cal_col>=0&&cal_col<total_col)
					{
						work_col=cal_col;
						work_row=cal_row;
					}
				}
			}

			else
			{
				if(inp1==' ') {
					if(click==1) {
						isOpen[work_row][work_col]=true;
						display_mat(board,isOpen,work_row,work_col);
						prev_row=work_row;
						prev_col=work_col;
						click++;
					}
					else if(click==2) {
						isOpen[work_row][work_col]=true;
						display_mat(board,isOpen,work_row,work_col);
						if(board[prev_row][prev_col]==board[work_row][work_col]) {
							click=1;
						}
						else {
							Thread.sleep(500);
							isOpen[work_row][work_col]=false;
							isOpen[prev_row][prev_col]=false;
							click=1;
							display_mat(board,isOpen,work_row,work_col);
						}
					}


				}
				else if(inp1=='q'|| inp1=='Q')
				{
					println("EXISTING the Game!!");
					break;
				}
				else
				{
				    println();
					println("Enter CORRECT KEYS to play the game");
					println();
				}
			}

		}
	}
	public static void main(String[] args) throws Exception {
		int [][] board=new int[total_row][total_col];
		boolean [][]isOpen=new boolean[total_row][total_col];
		int vis=1;
		println("Game");
		for (int i=0; i<total_row; i++) {
			for(int j=0; j<total_col; j++) {
				board[i][j]=vis;
				vis++;
				if(vis>(total_row*total_col)/2) {
					vis=1;
				}
			}
		}
		//display_mat(board,isOpen,0,0);
		enableRawMode();
		gameplay(board,isOpen);
		disableRawMode();
	}
}
