public class Main {


    public static void reverArray(int [] numbers,int start,int end){
        while(start<end){
            int temp = numbers[start];
            numbers[start] = numbers[end];
            numbers[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {

      int [] numbers = {1,2,3,4,5,6,7,8,9};
      reverArray(numbers,0,numbers.length-1);


      for(int num : numbers){
          System.out.print(num + " ");
      }

    }
}