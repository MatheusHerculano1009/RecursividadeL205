package controller;

public class RecursividadeL205Controller {
	
	public int MDC(int a, int b, int ref) {
		if (a % ref == 0 && b % ref == 0) {
			return ref;
		}
		else {
			return MDC(a, b, ref-1);
		}
	}

}
