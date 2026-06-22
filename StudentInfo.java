import java.util.Scanner;

public class StudentInfo {
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("-----Good Day-----");
        System.out.print("Please Enter your name: ");
        String name= scanner.nextLine();

        System.out.print("Index Number: ");
        String ID=scanner.nextLine();

        System.out.print("Enter Deparmtment: ");
        String depart = scanner.nextLine();

        System.out.print("Gender(M/F) : ");
        String gender = scanner.nextLine();

        System.out.print("Enter Your Age: ");
        int age = scanner.nextInt();
        Boolean Is_Adult= age>=18;

        System.out.print("Level: ");
        int level = scanner.nextInt();

        System.out.print("GPA: ");
        double gpa = scanner.nextDouble();








        System.out.println("\n");
        if (Is_Adult){
            System.out.println("Name: "+name);
            System.out.println("Index number: "+ID);
            System.out.println("Age: "+age);
            System.out.println("Gender: "+gender);
            System.out.println("Department: "+depart);
            System.out.println("Level: "+level);
            System.out.println("GPA: "+gpa);
            System.out.println("\n");
            System.out.println("Adult Status: "+Is_Adult);
            if (gpa >=3.5 && gpa >=4.0){
                System.out.println("Academic Class: First Class");
                System.out.println("=============================");
            }
            else if (gpa >= 3.0 && gpa <= 3.49 )
            {
                System.out.println("Academic Class: Second Class Upper");
                System.out.println("=============================");
            }

            else if (gpa >= 2.5 && gpa <= 2.99){
                System.out.println("Academic Class: Second Class Upper");
                System.out.println("=============================");
            }
            else
            {
                System.out.println("Academic Class: Pass");
                System.out.println("=============================");
            }


        }
        else
        {
            System.out.println("Name: "+name);
            System.out.println("Index number: "+ID);
            System.out.println("Age: "+age);
            System.out.println("Gender: "+gender);
            System.out.println("Department: "+depart);
            System.out.println("Level: "+level);
            System.out.println("GPA: "+gpa);
            System.out.println("\n");
            System.out.println("Adult Status: "+Is_Adult);
            if (gpa >=3.5 && gpa <=4.0){
                System.out.println("Academic Class: First Class");
                System.out.println("=============================");
            }
            else if (gpa >= 3.0 && gpa <= 3.49 )
            {
                System.out.println("Academic Class: Second Class Upper");
                System.out.println("=============================");
            }

            else if (gpa >= 2.5 && gpa <= 2.99){
                System.out.println("Academic Class: Second Class Upper");
                System.out.println("=============================");
            }
            else
            {
                System.out.println("Academic Class: Pass");
                System.out.println("=============================");
            }


        }



        scanner.close();
    }
}
