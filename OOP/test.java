package OOP;

import java.util.Scanner;

public class test {
    public static boolean LaSnt(int x) 
	{
		if(x < 2) return false;
		for(int i = 2; i <= Math.sqrt(x);i++)
		{
			if(x%i == 0)
			{
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args)
	{
		Scanner kb = new Scanner(System.in);
		int n = kb.nextInt();
		if(LaSnt(n))
		{
			System.out.println(n+" La So Nguyen To");
		}
		else
		{
			System.out.println(n+ " Khong la So Nguyen To");
		}
	}
}
