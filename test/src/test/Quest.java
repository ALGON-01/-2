package test;

import java.util.Scanner;

public class Quest {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        String[] kuizu = {"日本で一番人口が多いのはどこ","徳島県の名産はどれ","徳島県で有名な踊りはどれ"};

	        String[][] senntaku = {
	            {"1. 大阪", "2. 東京", "3. 名古屋"},
	            {"1. 小豆", "2. すだち", "3. イワシ"},
	            {"盆踊り","ソーラン節","阿波踊り"}
	        };

	        int[] kotae = {2, 2,3}; 
	        int score = 0;

	        System.out.println("--- クイズゲーム ---");

	        for (int i = 0; i < kuizu.length; i++) {
	            System.out.println("Q" + (i + 1) + ". " + kuizu[i]);
	            for (String x : senntaku[i]) {
	                System.out.println(x);
	            }

	            System.out.print("答えを入力してください (1〜3): ");
	            int answer = sc.nextInt();

	            if (answer == kotae[i]) {
	                System.out.println("正解");
	                score++;
	            } else {
	                System.out.println("不正解");
	            }
	        }

	        System.out.println("あなたの得点は " + score + " / " + kuizu.length + " 点です！");
	    }

}
