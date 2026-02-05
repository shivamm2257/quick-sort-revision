// package bank;
// import java.util.*;

// public class bank{
//     public static void main(String args[]){
//         Scanner sc = new  Scanner(System.in);
//         System.out.println("Bus  pass  discount  system: "  );
//         System.out.println();
//         System.out.print("enter your age: ");
//         int age = sc.nextInt();
//         System.out.println("are you student?? true / false");
//         boolean isStudent = sc.nextBoolean();
//         System.out.println("sorry to say...  Are you disabled?  true/false");
//         boolean isDisabled = sc.nextBoolean();

//         if ( isDisabled ){
//             System.out.println("you got 90% discoutn.");
//         } else if(age < 10 ){
//             System.out.println("you got 80% discount. ");
//         } else if( isStudent && age <=20 ){
//             System.out.println("you got 60% discount");
//         } else if( isStudent && age > 20 && age <= 60){
//             System.out.println("you got 60% discoutn.");
//         } else if(isStudent && age > 60){
//             System.out.println("you got 50% discount.");
//         } else {
//             System.out.println("you  got no discount.");
//         }

//     }

// }

// // import java.util.*;

// // public class bank {

// //     public static void main(String args[]) {
// //         Scanner input = new Scanner(System.in);

// //         System.out.println("Welcome to ticket discount calculator");
// //         System.out.print("Please enter your age: ");
// //         int age = input.nextInt();

// //         System.out.print("Are you a female? (true/false): ");
// //         boolean female = input.nextBoolean();

// //         if (age < 5) {
// //             System.out.println("You got 75% discount");
// //         } 
// //         else if (age > 60 && !female) {
// //             System.out.println("You got 25% discount");
// //         } 
// //         else if (female) {
// //             System.out.println("You got 50% discount");
// //         } 
// //         else {
// //             System.out.println("You got no discount");
// //         }

// //         input.close();
// //     }
// // }

// //     public static void main(String args[]) {
// //         Scanner sc = new Scanner(System.in);
// //         System.out.println("Ticket  Discount  System: -");
// //         System.out.print("Enter your age: ");
// //         int age = sc.nextInt();
// //         System.out.println("Are you Student?    true / false");

// //         boolean isStudent = sc.nextBoolean();

// //         if (!isStudent) {
// //             System.out.println("Sorry.. you are not a student.. 0% discount..");
// //         }

// //         else if (age < 16) {
// //             System.out.println("you got 80% discount !");
// //         } else if (16 <= age && age<60) {
// //             System.out.println("you got 50% discoutn.");
// //         } else if (age >= 60) {
// //             System.out.println("you got 40% of discount.");
// //         } else {
// //             System.out.println("sorry..... you got no any discount..");
// //         }

// //     }

// // }

// array creat 3,6,2,1,8,4,9
//arr.length n 
//sort pass krenge - pivoit position find  (partition)
//sort(arr,low , pivotidx -1) / 
//partition = same parameter , povit arr(high), int i = Low -1
//for(int j=low, j<high, j++) arr[j] < arr[i] i++ 
//swap 
// i++ then povit place in wright positin 

public static int partition(int arr[], int low, int high) {
    int povit = arr[high];
    int i = low - 1;

    for (int j = low; j < high; j++) {
        if (arr[j] < high) {
            i++;
            // swap
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
    i++;
    int temp = arr[i];
    arr[i] = arr[high];
    arr[high] = temp;
    return i;
}

public static void quickSort(int arr[], int low, int high) {

    if (low < high) {
        int povitIndex = partition(arr, low, high);
        quickSort(arr, low, povitIndex - 1);
        quickSort(arr, povitIndex + 1, high);
    }
}

public static void main(String args[]) {
    int arr[] = { 3, 6, 1, 8, 9, 2, 5 };
    int n = arr.length;
    quickSort(arr, 0, n - 1);
    // print
    for (int i = 0; i < n; i++) {
        System.out.print(arr[i] + " ");
    }
    System.out.println();
}
