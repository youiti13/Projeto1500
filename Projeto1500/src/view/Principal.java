package view;


import controller.OrdenaVetor;

public class Principal {
	public static void main (String[] Args) {
		int tamanho = 1500;
		 int [] vetorOriginal = new int [tamanho];
		 
		
	        for (int i = 0; i < tamanho; i++) {
	            vetorOriginal[i] = tamanho - 1 - i;
	        }
	        
	       
		 
		 
		 System.out.println("Bubble");
			System.out.println("=================================");
			
			int[] vetorBubble = vetorOriginal.clone();
			OrdenaVetor testeBubble = new OrdenaVetor();
			
			long inicio = System.nanoTime();
		
			testeBubble.bubble(vetorBubble);
			
			long fim = System.nanoTime();
			
			
			System.out.println("Tempo gasto: " +((fim -inicio) / Math.pow(10,9)));
			
			
			System.out.println("=================================");
			
			System.out.println("Merge"
					+ "");
			
			System.out.println("=================================");
			
			OrdenaVetor testeMerge = new OrdenaVetor();
			
			int [] vetorMerge = vetorOriginal.clone();
			inicio = System.nanoTime();
			
			testeMerge.merge(vetorMerge, 0, vetorMerge.length - 1);
			
			fim = System.nanoTime();
			
			System.out.println("Tempo gasto: " +((fim -inicio) / Math.pow(10,9)));
			
		
			
			System.out.println("=================================");
			
			System.out.println("Quick");
			System.out.println("=================================");
			
			int [] vetorQuick = vetorOriginal.clone();
			
			OrdenaVetor testeQuick = new OrdenaVetor();
			testeQuick.quick(vetorQuick, 0, vetorQuick.length - 1);
			
			System.out.println("Tempo gasto: " +((fim -inicio) / Math.pow(10,9)));
			
			
			
			System.out.println("=================================");
			
			
			
		}

	
	}


