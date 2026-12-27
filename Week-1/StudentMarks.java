import java.util.*;
public class StudentMarks {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a,b,c,d,e,sum=0;
		float p;
		System.out.println("Enter first subject marks:");
		a=sc.nextInt();
		System.out.println("Enter second subject marks:");
		b=sc.nextInt();
		System.out.println("Enter third subject marks:");
		c=sc.nextInt();
		System.out.println("Enter fourth subject marks:");
		d=sc.nextInt();
		System.out.println("Enter fifth subject marks:");
		e=sc.nextInt();
		sum = sum+a+b+c+d+e;
		p=(sum)/5;
		System.out.println("total marks:"+sum);
		System.out.println("percentage:"+p);
		if(p>=90 && p<=100)
			System.out.println("Grade A");
		else if(p>=80 && p<=90)
			System.out.println("Grade B");
		else if(p>=70 && p<=80)
			System.out.println("Grade C");
		else if(p>=60 && p<=70)
			System.out.println("Grade D");
		else if(p>=50 && p<=60)
			System.out.println("Grade E");
		else
			System.out.println("FAIL");
		sc.close();
			



	}

}
