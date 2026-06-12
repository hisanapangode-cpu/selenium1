package pack;

import org.testng.annotations.Test;

public class Test2 {
	
	@Test (priority=3)
	
	public void atest() {
		
		System.out.println("atest");
	

}

@Test  (priority=2)

public void btest() {
	System.out.println("btest");
	
}

@Test  (priority=1)

public void ctest() {
	System.out.println("ctest");
	
}}
