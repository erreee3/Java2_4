
public class Exp4_1 {

	public static void main(String[] args) {

		int months = 9;
		
		if(months < 1 || months > 12) {
			System.out.println("不正な月です");
			System.out.println("プログラムを終了します");
			return;
		}
		
		String season = switch(months) {
		case 3,4,5 -> "春";
		case 6,7,8 -> "夏";
		case 9,10,11 -> "秋";
		case 12,1,2 -> "冬";
		
		default -> "不明";
		};
		
		switch (season) {
	      case "春" -> System.out.println("入力された" + months + "月は春です。 桜の季節です。"); 
	      case "夏" -> System.out.println("入力された" + months + "月は春です。 向日葵の季節です。"); 
	      case "秋" -> System.out.println("入力された" + months + "月は春です。 紅葉の季節です。"); 
	      case "冬" -> System.out.println("入力された" + months + "月は春です。 椿がきれいです。"); 
		}
		
		
	}

}
