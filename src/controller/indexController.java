package controller;

public class indexController {

	public indexController() {
		super();
	}
	
	public int recursiva(int n) {
		
		if(n <= 1) {
			return 1;
		}else {
			return n * recursiva(n - 2);
		}
	}
}
