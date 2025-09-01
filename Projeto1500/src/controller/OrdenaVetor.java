package controller;

import vitor.bubblesort.BubbleSort;
import vitor.mergesort.MergeSort;
import vitor.quicksort.QuickSort;

public class OrdenaVetor {

	public OrdenaVetor() {
		super();
	}
	
public void bubble(int [] vetor) {
		
		BubbleSort test = new BubbleSort();
		
		  test.bubbleSort(vetor);
		 
	}
 
	 
	 public void merge(int[] vetor, int inicio, int fim) {
		 MergeSort test = new MergeSort();
		 
		 test.mergeSort(vetor, inicio, fim);
		 
	 }
	 
	public void quick(int[] vetor, int inicio, int fim) {
		 QuickSort tester = new QuickSort();
		 tester.quickSort(vetor, inicio, fim);
		
	 }
	
	
	}   

