package com.loope;

public class uglynumber {
static int num =20;
	public static void main(String[] args) {
		 int temp = num;

	        while (temp % 2 == 0){
	            temp = temp / 2;
	        }

	        while (temp % 3 == 0){
	            temp = temp / 3;
	        }

	        while (temp % 5 == 0){
	            temp = temp / 5;
	        }

	        if (temp == 1){
	            System.out.println(num + " is an Ugly Number");
	        }
	        else{
	            System.out.println(num + " is Not an Ugly Number");
	        }
	    }
	

	}


