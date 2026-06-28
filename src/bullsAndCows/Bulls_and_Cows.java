package bullsAndCows;

import java.util.Scanner;

public class Bulls_and_Cows {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("你好 这是一个很简陋的“猜数字”游戏");
		System.out.println("玩法类似于经典的Bulls and Cows:");
		System.out.println("你将通过提问来猜测一个4位数字组合（没有重复项）");
		System.out.println("我将会告诉你 数字正确，及其中位置正确 的数字个数");
		System.out.println("接下来请选择你的游戏难度吧:");
		System.out.println("简单 普通 困难 极限");
		String input_difficulty = sc.nextLine();
		difficulty(input_difficulty);
		String answer = creatAnswers();
		for(int i=questionsCounts(input_difficulty);i>0;i--) {
			String input_question = sc.nextLine();
			checkAnswers(answer,input_question,input_difficulty);
		}
		sc.close();
		System.out.print("Ohno，你的提问次数用完了。正确答案是");
		System.out.println(answer);
	}
    
	public static void difficulty(String a){
    	if(a.equals("简单")) {
    		System.out.println("你选择了简单：你将有25次提问机会来猜出正确答案");
    	}else if(a.equals("普通")) {
    		System.out.println("你选择了普通：你将有15次提问机会来猜出正确答案");
    	}else if(a.equals("困难")) {
    		System.out.println("你选择了困难：你将有10次提问机会来猜出正确答案");
    	}else if(a.equals("极限")){
    		System.out.println("你选择了极限：你将有6次提问机会来猜出正确答案");
    		System.out.println("Tips：6次接近该游戏理论极限，Good luck^ ^");
    	}
    }
    
    public static int questionsCounts(String a) {
    	int counts = 0;
    	if(a.equals("简单")) {
    		counts = 25;
    	}else if(a.equals("普通")) {
    		counts = 15;
    	}else if(a.equals("困难")) {
    		counts = 10;
    	}else if(a.equals("极限")) {
    		counts = 6;
    	}
    	return counts;
    }
    
    public static String creatAnswers() {
    	int a =(int)(Math.random()*10);
    	int b =(int)(Math.random()*10);
    	int c =(int)(Math.random()*10);
    	int d =(int)(Math.random()*10);
    	while(a==b||a==c||a==d||b==c||b==d||c==d) {
    		a =(int)(Math.random()*10);
        	b =(int)(Math.random()*10);
        	c =(int)(Math.random()*10);
        	d =(int)(Math.random()*10);
    	}
    	String answer = ""+a+b+c+d;
    	return answer;
    }
    public static void checkAnswers(String answer,String question,String difficulty) {
		if(difficulty.equals("极限")){
			if(answer.equals(question)){
				System.out.println("牛！！!");
			}else{
				int numberCounts = 0;
				for(int i=0;i<4;i++){
					String number = String.valueOf(question.charAt(i));
					if(answer.contains(number)){
						numberCounts++;
					}
				}
				int positionCounts = 0;
				for(int i=0;i<4;i++) {
					if(question.charAt(i) == answer.charAt(i)) {
						positionCounts++;
					}
				}System.out.println("正确的数字有"+numberCounts+"个，"+"其中位置正确的有"+positionCounts+"个");
			}
		}else if(answer.equals(question)) {
    		System.out.println("You win!");
    	}else {
			int numberCounts = 0;
			for(int i=0;i<4;i++){
				String number = String.valueOf(question.charAt(i));
				if(answer.contains(number)){
					numberCounts++;
				}
			}
    		int positionCounts = 0;
    		for(int i=0;i<4;i++) {
    			if(question.charAt(i) == answer.charAt(i)) {
        			positionCounts++;
        		}
    		}System.out.println("正确的数字有"+numberCounts+"个，"+"其中位置正确的有"+positionCounts+"个");
    	}
    }
}
