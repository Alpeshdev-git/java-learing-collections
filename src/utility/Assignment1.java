package utility;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

public class Assignment1 {

	public static void main(String[] args) {
		List<String> list=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the how many words you have to enter");
        int n=sc.nextInt();
        for(int i=0;i<n;i++)
        {
        	String s=sc.next();
        	list.add(s);
        }
        System.out.println("The String Enter by you ");
        for(int i=0;i<list.size();i++)
        {
        	System.out.print(list.get(i)+" ");
        }
        System.out.println();
        System.out.println("************************************");
      
        
        Iterator<String> it=list.iterator();
        System.out.println("By using iterator ");
        while(it.hasNext())
        {
        	System.out.print(" "+it.next());
        }
        System.out.println();
        System.out.println("************************************");
        
        System.out.println("By using backword iterator ");
        ListIterator<String> it1=list.listIterator();
        while(it1.hasNext())
        {
        	it1.next();
        }
        while(it1.hasPrevious())
        {
        	System.out.println(" "+it1.previous());
        }
        System.out.println();
        System.out.println("************************************");
        Collections.sort(list);
        
        System.out.println("the list in reverse order is");
        list.reversed();

        for (String str : list) {

			System.out.print(" "+str);
		}
        System.out.println();
        System.out.println("************************************");
        System.out.println("Enter the index you have to remove element");
        int index=sc.nextInt();
        try {
        	list.remove(index);
        	 for(String s:list)
             {
             	System.out.print(" "+s);
             }
        }catch(IndexOutOfBoundsException e)
        {
        	e.printStackTrace();
        }
        System.out.println();
        System.out.println("************************************");
        
        System.out.println("Enter the String you have to search");
        String str1=sc.next();
        int index1=Collections.binarySearch(list,"Alpesh");
        if(index1<0)
        {
        	System.out.println("The String not found");
        }
        else
        {
        	System.out.println("The String found at index"+index1);
        }
	}

}
