package problems;

/**
 * Calcula o floor e ceil de um numero em um array usando a estrategia de busca
 * binaria.
 * 
 * Restricoes: 
 * - Algoritmo in-place (nao pode usar memoria extra a nao ser variaveis locais) 
 * - O tempo de seu algoritmo deve ser O(log n).
 * 
 * @author Adalberto
 *
 */
public class FloorCeilBinarySearchImpl implements FloorCeil {

	private Integer floor(Integer[] array, int leftIndex, int rightIndex, Integer x){
		int mid = (leftIndex + rightIndex)/2;
		Integer candidate = null;
		Integer resp = null;

		if(leftIndex <= rightIndex){
			if(array[mid] == x){
				resp = array[mid];
			} else if (array[mid] < x){
				candidate = array[mid];
				resp = floor(array, mid + 1, rightIndex, x);
				if(resp == null){
					resp = candidate;
				}
			} else {
				resp = floor(array, leftIndex, mid - 1, x);
			}
		}
		return resp;
	}

	private Integer ceil(Integer[] array, int leftIndex, int rightIndex, Integer x){
		int mid = (leftIndex + rightIndex)/2;
		Integer candidate = null;
		Integer resp = null;

		if(leftIndex <= rightIndex){
			if(array[mid] == x){
				resp = array[mid];
			} else if(array[mid] > x){
				candidate = array[mid];
				resp = ceil(array, leftIndex, mid - 1, x);
				if(resp == null){
					resp = candidate;
				}
			} else {
				resp = ceil(array, mid + 1, rightIndex, x);
			}
		}
		return resp;
	}

	@Override
	public Integer floor(Integer[] array, Integer x) {
		return floor(array, 0, array.length - 1, x);
	}

	@Override
	public Integer ceil(Integer[] array, Integer x) {
		return ceil(array, 0, array.length - 1, x);
	}
}


/*class Main {
	public static void main(String[] args) {
		Integer[] array = {2,4,6,8,10};
		FloorCeilBinarySearchImpl f = new FloorCeilBinarySearchImpl();
		System.out.println(f.ceil(array, 6));
	}
}
*/