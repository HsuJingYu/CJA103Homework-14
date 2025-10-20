package hw1;

public class hw1 {
	static public void main(String[] args) {
//		• 請設計一隻Java程式,計算12,6這兩個數值的和與積
		int number1 = 12, number2 = 6;
		int sum, product;
		sum = number1 + number2;
		product = number1 * number2;
		System.out.println("12,6的和:" + sum);
		System.out.println("12,6的積:" + product);
//		• 請設計一隻Java程式,計算200顆蛋共是幾打幾顆? (一打為12顆)
		int total = 200, box, egg;
		box = total / 12;
		egg = total % 12;
		System.out.println("200顆蛋總共是" + box + "打" + egg + "顆");
//		• 請由程式算出256559秒為多少天、多少小時、多少分與多少秒
		int sec = 256559, day = 86400, hour = 3600, min = 60;
		int days, hours, mins, secs;
		days = sec / day;
		hours = sec % day / hour;
		mins = sec % day % hour / min;
		secs = sec % day % hour % min;
		System.out.println("256550秒為" + days + "天" + hours + "小時" + mins + "分" + secs + "秒");

//		• 請定義一個常數為3.1415(圓周率),並計算半徑為5的圓面積與圓周長
		double pi = 3.1415;
		double cm, cl;
		cm = pi * Math.pow(5, 2);
		cl = 5 * 2 * pi;
		System.out.println("半徑為5的圓面積為:" + cm + "，圓周長為:" + cl);

//		• 某人在銀行存入150萬,銀行利率為2%,如果每年利息都繼續存入銀行,請用程式計算10年後,本
//		金加利息共有多少錢 (用複利計算,公式請自行google)
		double money = 1500000, rate = 0.02;

		for (int year = 1; year <= 10; year++) {
		}
		System.out.println("10年後本金加利息總共有:" + money + "錢");

//		double principal = 1500000; // 本金
//        double rate = 0.02;         // 年利率 2%
//        int years = 10;             // 年數 10 年
//
//        // 複利公式：本金 × (1 + 利率)^年數
//        double money = principal * Math.pow((1 + rate), years);
//
//        System.out.println("10年後的本利和為：" + money + "元");

//		• 請寫一隻程式,利用System.out.println()印出以下三個運算式結果:
//		5 + 5
//		5 + ‘5’
//		5 + “5”
//		並請用註解各別說明答案的產生原因
		System.out.println(5 + 5); // (1)數字 + 數字 → 數值相加 → 5 + 5 = 10
		System.out.println(5 + '5'); // (2)字元 '5' 其實是 Unicode 編碼 53 所以 5 + 53 = 58
		System.out.println(5 + "5"); // (3)數字 + 字串 → 會自動轉成字串相接 → "5" + "5" = "55"

//        • 請設計一隻Java程式,計算1~1000的偶數和 (2+4+6+8+...+1000)
		int sum1000 = 0;
		for (int i = 2; i <= 1000; i += 2) {
			sum1000 += i;
		}
		System.out.println("1~1000 的偶數和為：" + sum1000);
//        • 請設計一隻Java程式,計算1~10的連乘積 (1*2*3*...*10) (用for迴圈)
		int product1 = 1;
		for (int i = 1; i <= 10; i++) {
			product1 *= i;
		}
		System.out.println("1~10 的連乘積 (for) 為：" + product1);
//        • 請設計一隻Java程式,計算1~10的連乘積 (1*2*3*...*10) (用while迴圈)
		int product2 = 1;
		int n = 1;
		while (n <= 10) {
			product2 *= n;
			n++;
		}
		System.out.println("1~10 的連乘積 (while) 為：" + product2);
//        • 請設計一隻Java程式,輸出結果為以下:
//        1 4 9 16 25 36 49 64 81 100
		for (int i = 1; i <= 10; i++) {
			System.out.print((i * i) + " ");
		}
//        • 阿文很熱衷大樂透 (1 ~ 49),但他不喜歡有4的數字,不論是個位數或是十位數。請設計一隻程式,
//        輸出結果為阿文可以選擇的數字有哪些?總共有幾個?
		int count = 0;
		for (int i = 1; i <= 49; i++) {
			// 若個位數或十位數含「4」則跳過
			if (i / 10 == 4 || i % 10 == 4) {
				continue;
			}
			System.out.print(i + " ");
			count++;
		}
		System.out.println("\n阿文可以選擇的數字共有：" + count + " 個");
//        • 請設計一隻Java程式,輸出結果為以下:
//        1 2 3 4 5 6 7 8 9 10
//        1 2 3 4 5 6 7 8 9
//        1 2 3 4 5 6 7 8
//        1 2 3 4 5 6 7
//        1 2 3 4 5 6
//        1 2 3 4 5
//        1 2 3 4
//        1 2 3
//        1 2
//        1
		for (int i = 10; i >= 1; i--) {
			for (int j = 1; j <= i; j++) {
				System.out.print(j + " ");
			}
			System.out.println();
		}
//		• 請建立一個Test4Numbers.java，可輸出0～100裡4的倍數
		System.out.print("0～100裡4的倍數有:");
		for(int i = 0 ;i<=100;i++) {
			if(i % 4 == 0) {
				System.out.print(i +",");
			}
		}
		System.out.println();
		
		
		
//		• 請建立一個TestNineNine.java程式，可輸出九九乘法表
//		• 一：使用for迴圈 + while迴圈
		System.out.println("使用for迴圈 + while迴圈");
		for(int i = 1;i<=9;i++) {
			int j=1;
			while(j<10) {
				System.out.print(i + "*" + j +"="+ String.format("%-2s",i*j) +" ");
				j++;
			}
			System.out.println();
		}
//		• 二：使用for迴圈 + do while迴圈
		System.out.println("使用for迴圈 + do while迴圈");
		int i=1;
		do {
			for(int j = 1;j<10;j++) {
				System.out.print(i + "*" + j +"="+ String.format("%-2s",i*j) +" ");
			}
			i++;
			System.out.println();
		}while( i<10 );
//		• 三：使用while迴圈 + do while迴圈
		System.out.println("使用while迴圈 + do while迴圈");
		int d = 1 , w = 1;
		while(d<10) {
			do {
				System.out.print(w + "*" + d + "=" + String.format("%-2s",w*d) + " ");
				w++;
			}while(w<10);
			w = 1;
			System.out.println();
			d++;
		}
		
		int a = 5 ;
		System.out.println(a+=1);
		System.out.println(a++);
	}
}
