public class secondlargest {
    
    public static void main(String[] args) {

        int[] arr = {20, 5, 15, 30, 10};

        int largest = arr[0];
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > largest) {
                second = largest;
                largest = arr[i];
            } else if (arr[i] > second && arr[i] != largest) {
                second = arr[i];
            }
        }

        System.out.println("Second Largest: " + second);
    }
}
    

