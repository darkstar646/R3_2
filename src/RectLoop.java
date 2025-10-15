//R3_2
//準備
/*
public class RectLoop extends MyFrame2{
	public void run() {
		setColor(0,128,0);
		int x=30;
		while (x<=170) {
			System.out.println(x);
			fillRect(x,80,10,100);
			x+=20;
		}
	}

	public static void main(String[] args) {
		System.out.println("プログラムを実行します");
		MyFrame2 frame1=new RectLoop();
	}
}
*/

public class RectLoop extends MyFrame2{
	public void run() {
		setColor(0,128,0);
		int d=30;
		while (d<=350) {
			System.out.println(d);
			fillRect(50,d,100,10);
			d+=27;
		}
	}

	public static void main(String[] args) {
		System.out.println("プログラムを実行します");
		MyFrame2 frame1=new RectLoop();
		frame1.setLocation(200,100);
		frame1.setSize(300,400);
	}
}