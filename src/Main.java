import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);


//        System.out.println("Enter your height : ");
//        double i = input.nextDouble() / 100;
//        System.out.println("Enter your weight : ");
//        double b = input.nextDouble();
//
//        double BMI = b / (i * i);
//        if(BMI <= 18.5){
//             System.out.println("Underweight");
//        }else if(BMI > 18.5 && BMI <= 25){
//             System.out.println("Healthy");
//        }else  if(BMI > 25 && BMI <= 30){
//             System.out.println("Overweight");
//        }else {
//             System.out.println("Obese");
//       }


//        System.out.print("what do you think about today's class: ");
//        String answer = input.nextLine();
//        answer = answer.toLowerCase();
//        if (answer.contains("perfect") || answer.contains("amazing")){
//            System.out.println("oh so the legend was true Tuwaiq is amazing man");
//        }else if (answer.contains("bad") && answer.contains("good"))
//        {
//            System.out.print("tell me what were the good and bad things: ");
//            answer = input.nextLine();
//            System.out.println("i will try to cantact them to help you about your note");
//        } else if (answer.contains("good"))
//        {
//            System.out.println("im glad you enjoyed the class this much");
//        }else {
//            System.out.println("thanks for sharing your opinion im here to help you always");
//        }

//        System.out.println("Please enter number: ");
//            int i = input.nextInt();
//            int b = input.nextInt();
//          if( i + b  / 2  == 0 ){
//              System.out.println("large number");
//          }else {
//              System.out.println("small number");
//          }
//         int i = input.nextInt() ;
//          switch (input.next()) {
//              case :
//                  System.out.println("");
//          }


////                ----------------------Q1-------------------------
//        System.out.print("Enter your role ( user / admin / superuser ) : ");
//        String role = input.nextLine().toLowerCase();
//        System.out.print("write your Password :");
//        String password = input.nextLine().toLowerCase();
//
//
//    if (role.equals("superuser") || role.equals("admin") || role.equals("user")) {
//        System.out.println("Welcome!" +" "+ role );
//    } else {
//        System.out.println("Wrong role");
//    }
////               -----------END----------Q1------------END----------


////             -----------------Q2--------------------------
        System.out.print("write 1st number : ");
        int num1 = input.nextInt();
        System.out.print("write 2nd number : ");
        int num2 = input.nextInt();
        System.out.print("write 3nd number : ");
        int num3 = input.nextInt();

        if (num1 > num2 && num1 > num3 ) {
            System.out.println("The Great Number is :" + "  " + num1 );
        } else if (num2 > num1 && num2 > num3) {
            System.out.println("The Great Number is :" + "  " + num2);
        }else if  (num3 > num1 && num3 > num2) {
            System.out.println("The Great Number is :" + "  "+ num3);
        }else if (num1 == num2 || num1 == num3 )
        {
            System.out.println( " The Great Number is : " + num1);
        } else if ( num3 == num2) {
            System.out.println("tow Number same value and the great number is :" + "  " + num3);
        }


        /// -----------------End Q2 End --------------------//


        /// --------------------Q3-----------------------------

        Random randomNum = new Random();
        int wekDay = randomNum.nextInt(7) + 1;

//
//        System.out.println("the Number :" + " " + wekDay);
//        switch (wekDay) {
//            case 1:
//                System.out.println(" Sunday");
//                break;
//                case 2:
//        System.out.println("Monday");
//                    break;
//                    case 3:
//        System.out.println("Tuesday");
//                        break;
//                        case 4:
//                        System.out.println("Wednesday");
//                        break;
//                        case 5:
//              System.out.println("Thursday");
//                            break;
//                            case 6:
//                                System.out.println("Friday");
//                                break;
//            case 7:
//                System.out.println("Saturday");
//        }

        ///  ------------------End Q3 ---------------------------- \\\



        ///  ------------------------Q4--------------------------- \\\

//        System.out.println("Write your Marks : ");
//        int marks = input.nextInt();
//
//
//        if (marks <= 100 && marks >= 90 ){
//            System.out.println("A");
//        } else if (marks <= 89 && marks >= 80 ) {
//            System.out.println("B");
//        } else if (marks <= 79 && marks >= 70) {
//            System.out.println("C");
//        } else if (marks <= 69 && marks >= 60) {
//            System.out.println("D");
//        }else {
//            System.out.println("F");
//        }
        ///  ------------------end------Q4---end------------------------ \\\

        /// ---------------------Q5-----------------------------\\
//
//        System.out.println("Please Enter your age : ");
//        int age = input.nextInt();
//
//        if (age >= 20  ) {
//            System.out.println("You are a adult.");
//        } else if (age <= 19 && age >= 13 ) {
//            System.out.println("You are a Teenager.");
//        }else {
//            System.out.println("You are a Child");
//        }
    }
    }

