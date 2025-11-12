package practice;

public class javapractice {

	public static void main (String[]args) {
 //swapping numbers without variable
//	int a = 100;
//	int b = 50;
//	System.out.println(a);
//	System.out.println(b);
	
//	a= a+b;
//	b=a-b;
//	a=a-b;
//	System.out.println(a);
//	System.out.println(b);

	//Swapping numbers with variable	
//int a = 100;
//int b = 50;
//int c;
//c=a;
//a=b;
//b=c;
//System.out.println(a);
//System.out.println(b);
	
	//swapping string	
		
//String A = "krithick";//8
//String B ="rudhvick";//8
//	
//A=A+B; //krithickrudhvick
//B= A.substring(0, A.length()-B.length());//krithickrudhvick-rudhvick
//A=A.substring(B.length());
//System.out.println(A);
//System.out.println(B);

        //String reverse
//String AB = "sara";
//String CD = "";
//
//for(int i=AB.length()-1;i>=0;i--) {
//	CD= CD + AB.charAt(i); 
//}
//System.out.println(CD);
	
         //odd or even
//	int num =39;
//	if 	(num%2==0) 
//	    System.out.println("even");	
//	else 
//		System.out.println("odd");	

		
		//palindrome 
//String A = "madam";
//String B ="";
//for (int i = A.length()-1;i>=0;i--) {
//	B=B+A.charAt(i);
//}
//	//System.out.println(B);
//if(B.equals(A)) 
//	System.out.println("Palindrone");
//	else 
//	System.out.println("not palindrome");

       //factorial
//int factorial = 1;
//for (int i=5; i>=1;i--) {
//factorial = factorial*i;
//System.out.println(factorial);
   	
	//vowel and non vowel count

//String S ="rama";		
//int vowel=0;
//int nonvowel=0;
//for(int i=0;i<S.length();i++) {
//char C = S.charAt(i);
//if 
//	(C=='a'||C=='e'||C=='i'||C=='o'||C=='u') 
//	vowel++;
//else
//	   nonvowel++;
//	
//}
//System.out.println(nonvowel) ;
//	System.out.println(vowel);
//
//}	
//String S = "pavi";
//String S1="rama";  // pavi
//S=S+S1; //pavirama/8
//S1=S.substring(0, S.length()-S1.length());//pavirama-rama
//S=S.substring(S1.length());
//
//		System.out.println(S);
//		System.out.println(S1);
//String S = "rama";
//String S1="";
//
//for(int i=S.length()-1;i>=0;i--) {
//	System.out.print(S.charAt(i));	

		
//String d = "pavithrA";
//int vowel=0;
//int nonvowel=0;
//
//for(int i=0;i<d.length();i++) {
//	char b = d.charAt(i);
//if
//(b=='a'||b=='e'||b=='i'||b=='o'||b=='u'||b=='A') 
// vowel++;
//else
//	nonvowel++;
//}
//System.out.println(vowel);
//System.out.println(nonvowel);

		
//int num = 17;
//boolean prime=true;
//
//for(int i=2;i<  num;i++) {
//if(num%i==0) {
//	prime=false;
//}
//}
//
//if(prime == true) 
//	System.out.println("it is a prime");
//	else
//		System.out.println("it is a not prime");

//int numb = 127;
//int a,b=0;
//int D = numb;  
//while(D>0) {
//a=D%10;
//b=(b*10)+a;	
//D=D/10;	
//}	
//
//	System.out.println(b);		
	


//int numb = 153;
//int a ,b=0;
//int D = numb;  
//while(D>0) {
//a=D%10;
//b=a*a*a+b;	
//D=D/10;	
//}	
//if (b==numb)
//	System.out.println("armstrong");		
//else
//	System.out.println("not armstrong");		
//	}
//}
	
//int numb = 153;
//int a,b=0;
//int D = numb;  
//while( D>0) {
//a=D%10;
//b=D*10;
//D=D/10;	
//
//
//
//}	
//	System.out.println("armstrong");		
//	}
//}
	
//String S = "java";
//String res = "";
//	System.out.println("Given String is" + S);
//	for (int i = 0;i<S.length();i++) {
//		char C = S.charAt(i);
//	if(res.indexOf(C)==-1) {
//		res = res + C;
//	}
//	}
//System.out.println(res);	
//	}}

//String S = "rama";
//String S1 = "";
//for (int i =0;i<S.length();i++) {
//	char C = S.charAt(i);
//if(S1.indexOf(C)==-1) {
//	S1 = S1+C;
//}
//}
//System.out.println(S1);
//	}}
//String S = "madam";
//String S1 = "";
//for (int i=S.length()-1;i>=0;i--) {
//	S1 = S1 + S.charAt(i);
//	}
//System.out.println(S1);
//if (S1.equals(S))
//	System.out.println("palindrome");
//else
//	System.out.println("not palindrome");
//	}
//	}	
//int a =0;
//int b= 1;
//int c= 0;
//for (int i=1;i<=3;i++) {
//	int n=a+b;
//System.out.println(n);
//  a=b;
//  b=c;
//remove duplicates
//String S = "rama";
//String S1 = "";
//for (int i=0;i<S.length();i++) {
//	char C = S.charAt(i);
//if (S1.indexOf(C) == -1) {
//	S1=S1 + C;
//		
//}
//System.out.println(S1);

String S = "rama";
String S1 = " ";
for (int i =S.length()-1;i>=0;i--) {
	char c = S.charAt(i);
if (S.indexOf(c)== S.lastIndexOf(c)) {
	S1=S1+c;
}}
System.out.print(S1);
}

}	
