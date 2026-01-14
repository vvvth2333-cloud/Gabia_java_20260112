package chapter04;

import javax.swing.JOptionPane;

public class TwoDimension_08 {

	public static void main(String[] args) {

    int javaScore[][] = new int[2][3];
    
    for(int i=0; i<javaScore.length;) {
    	for(int j=0;j<javaScore[i].length;j++) {
    		//입력
    		int jumsu=Integer.parseInt(JOptionPane.showInputDialog("JAVA 점수"));
    		javaScore[i][j]=jumsu;
    		System.out.println("javaScore["+i+"]["+j+"]: "+javaScore[i][j]);
      }
    	    System.out.println();
    }
  }
}
