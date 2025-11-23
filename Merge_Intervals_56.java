package Questions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class Merge_Intervals_56 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr= {{1,3},{2,6},{8,10},{15,18}};
		merge(arr);
		for (int[] is : arr) {
			System.out.print(is+" ");
		}
		System.out.println();
	}
	 public static int[][] merge(int[][] arr) {
         if(arr.length<2){
          return arr;
         }

         Arrays.sort(arr, Comparator.comparingInt(i -> i[0]));
         List<int[]> ans = new ArrayList()<>();
         int[] current = arr[0];
         ans.add(current);
         for(int[] i:arr){
              if(i[0]<= current[1]){
                  current[1]= Math.max(i[1], current[1]);
              }else{
                  current =i;
                  ans.add(current);
              }
         }
         return ans.toArray(new int[ans.size()][]);
  }

}
