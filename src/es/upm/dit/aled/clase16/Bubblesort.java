package es.upm.dit.aled.clase16;

public class Bubblesort {
	
	public static void bubbleSort(int[] list) {
		for(int i=0; i<list.length; i++) {
			for(int j=0; j<list.length-1-i; j++) {
				if(list[j] > list[j+1]) {
					int temporal = list[j];
					list[j] = list[j+1];
					list[j+1] = temporal;
				}
			}
		}
	}

	public static void main(String[] args) {
		int[] list = {31, 29, 27, 86, 9, 63, 72, 12, 15, 92, 5, 0, 32, 5, 43, 73, 87, 17, 72};
		bubbleSort(list);
		System.out.println("Ordenado: ");
		for (int v : list) {
			System.out.println(v);
		}
	}

}
