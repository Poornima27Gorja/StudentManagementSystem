package com.lpu.test;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.lpu.entity.Student;

public class DemoTest {
	
	@BeforeAll
	//in beforeAll and AfterAll we should keep static 
	public static void m1() {
		System.out.println("Before All");
		}
	
	@AfterAll
	//in beforeAll and AfterAll we should keep static 
	public static void m2() {
		System.out.println("After All test method");
	}
	
	@BeforeEach
	public void m3() {
		System.out.println("before each test method");
	}
	
	@AfterEach
	public void m4() {
		System.out.println("After each test method");
	}
	
	
	@Test
	public void demo1() {
	//checks equal or not (expeceted-one , actual equal or not)
	Assertions.assertEquals("xyz","xyz");
	}
	
	@Test
	public void demo2() {
//	check null or not if null error comes the asked for not-null
	Assertions.assertNotNull(null, "null value is not allowed");
	}
	
	@Test
	public void demo3() {
		//checks weather it is giving expected exception , throwable exception
		Assertions.assertThrows(ArithmeticException.class, () ->{
			int res = 7/0;
					} );
	}
	
	@Test
	public void demo4() {
		//checks whether it is not getting exception  if exception comes it fails
		Assertions.assertDoesNotThrow(() -> {
			int res = 9/9;
		});
	}
	
	@Test
	public void demo5() {
		//compares the references or object
		Student s1 = new Student();
		Student s2 = new Student();
		Assertions.assertSame(s1,s2);
		
	}
	
	@Test
	public void demo6() {
		//
		int age = 17;
		if(age < 18) {
			fail("age is less than 18");
		}
	}
	
	@Test
	//checks both elements are same or not 
	public void demo7() {
		int[] arr1 = {10, 20, 7};
		int[] arr2 = {10, 20, 7};
		
		Assertions.assertArrayEquals(arr1, arr2);
	}
	
	@Test
	public void demo8() {
		//checks weather the res is true or false 
		boolean res = true;
		Assertions.assertTrue(res);
		Assertions.assertFalse(res);
	}
	
	public void demo9() {
		//checks weather the res is  false or not 
		boolean res = true;
		Assertions.assertFalse(res);
	}
	
	@ParameterizedTest
	@CsvSource({ "2,3,5" , "10,6,5" , "-1,1,0"})
	void testAddition(int a,int b, int expected ) {
		int res =  a + b;
		Assertions.assertEquals(expected, res);
	}
	
}

