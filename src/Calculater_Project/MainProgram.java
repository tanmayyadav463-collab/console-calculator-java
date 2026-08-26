package Calculater_Project;

import java.util.Scanner;

public class MainProgram {

    public static void main(String[] args) {

        // ============================================================
        //                    SCANNER OBJECT
        // ============================================================
        Scanner sc = new Scanner(System.in);

        // Variable used to ask the user whether they want to continue
        String loopOption = "n";

        // ============================================================
        //                    MAIN PROGRAM LOOP
        // ============================================================
        do {

            // --------------------------------------------------------
            //                    MAIN MENU
            // --------------------------------------------------------
            System.out.println("\n\n");
            System.out.println("\t================================================");
            System.out.println("\t              CALCULATOR PROJECT               ");
            System.out.println("\t================================================");
            System.out.println("\t\t1. Arithmetic Calculator");
            System.out.println("\t\t2. Discount Calculator");
            System.out.println("\t\t3. Interest Calculator");
            System.out.println("\t------------------------------------------------");
            System.out.print("\tEnter the option : ");

            int mainOption = sc.nextInt();

            // ========================================================
            //                    MAIN SWITCH
            // ========================================================
            switch (mainOption) {

                // ====================================================
                //              CASE 1 : ARITHMETIC
                // ====================================================
                case 1:

                    // ---------------- Arithmetic Menu ----------------
                    System.out.println("\n\n");
                    System.out.println("\t================================================");
                    System.out.println("\t           ARITHMETIC CALCULATOR                ");
                    System.out.println("\t================================================");
                    System.out.println("\t\t1. Addition");
                    System.out.println("\t\t2. Subtraction");
                    System.out.println("\t\t3. Multiplication");
                    System.out.println("\t\t4. Division");
                    System.out.println("\t------------------------------------------------");

                    // ---------------- Taking Option -------------------
                    System.out.print("\tEnter Your Option : ");
                    int option = sc.nextInt();

                    // ---------------- Taking Numbers ------------------
                    System.out.println("\n\tEnter two numbers to calculate:");
                    
                    System.out.print("\tNumber 1 : ");
                    int num1 = sc.nextInt();

                    System.out.print("\tNumber 2 : ");
                    int num2 = sc.nextInt();

                    // ==================================================
                    //                  ARITHMETIC LOGIC
                    // ==================================================
                    switch (option) {

                        // ---------------- Addition --------------------
                        case 1:
                            int add = num1 + num2;

                            System.out.println("\n\t--------------------------------------------");
                            System.out.println("\tAddition of given numbers is : " + add);
                            System.out.println("\t--------------------------------------------");
                            break;

                        // ---------------- Subtraction -----------------
                        case 2:
                            int sub = (num1 - num2);

                            System.out.println("\n\t--------------------------------------------");
                            System.out.println("\tSubtraction of given numbers is : " + sub);
                            System.out.println("\t--------------------------------------------");
                            break;

                        // ---------------- Multiplication -------------
                        case 3:
                            int mul = (num1 * num2);

                            System.out.println("\n\t--------------------------------------------");
                            System.out.println("\tMultiplication of given numbers is : " + mul);
                            System.out.println("\t--------------------------------------------");
                            break;

                        // ---------------- Division --------------------
                        case 4:
                            try {

                                float div = (num1 / num2);

                                System.out.println("\n\t--------------------------------------------");
                                System.out.println("\tDivision of given numbers is : " + div);
                                System.out.println("\t--------------------------------------------");

                            } catch (ArithmeticException e) {

                                System.out.println("\n\t********************************************");
                                System.out.println("\tERROR : The given number cannot be divided by Zero.");
                                System.out.println("\t********************************************");
                            }
                            break;

                        // ---------------- Invalid Option --------------
                        default:
                            System.out.println("\n\t********************************************");
                            System.out.println("\tInvalid input!!");
                            System.out.println("\tPlease check the input option.");
                            System.out.println("\t********************************************");
                    }

                    break;

                // ====================================================
                //              CASE 2 : DISCOUNT
                // ====================================================
                case 2:

                    System.out.println("\n\n");
                    System.out.println("\t================================================");
                    System.out.println("\t             DISCOUNT CALCULATOR                ");
                    System.out.println("\t================================================");

                    // ---------------- Product Price -------------------
                    System.out.print("\tPrice of product : ");
                    int productPrice = sc.nextInt();

                    // ---------------- Discount ------------------------
                    System.out.print("\tDiscount on the product (%) : ");
                    int productDiscount = sc.nextInt();

                    // ---------------- Calculation --------------------
                    float sellingPrice = productPrice - (productPrice * (productDiscount / 100.0f));

                    // ---------------- Result --------------------------
                    System.out.println("\n\t--------------------------------------------");
                    System.out.println("\tPrice after " + productDiscount
                            + "% discount is : " + sellingPrice);
                    System.out.println("\t--------------------------------------------");

                    break;

                // ====================================================
                //              CASE 3 : INTEREST
                // ====================================================
                case 3:

                    System.out.println("\n\n");
                    System.out.println("\t================================================");
                    System.out.println("\t             INTEREST CALCULATOR                ");
                    System.out.println("\t================================================");

                    // ---------------- Principal Amount ----------------
                    System.out.print("\tPrincipal Amount : ");
                    int principalAmount = sc.nextInt();

                    // ---------------- Rate of Interest ----------------
                    System.out.print("\tRate of Interest (%) : ");
                    double interest = sc.nextFloat();

                    // ---------------- Time ----------------------------
                    System.out.print("\tTime (Years) : ");
                    double time = sc.nextFloat();

                    // ---------------- Interest Calculation -----------
                    double calculateInterst =
                            (principalAmount * interest * time) / 100;

                    // ---------------- Total Amount -------------------
                    double totalAmont =
                            principalAmount + calculateInterst;

                    // ---------------- Results -------------------------
                    System.out.println("\n\t--------------------------------------------");
                    System.out.println("\tTotal interest on the amount : "
                            + calculateInterst);

                    System.out.println("\tTotal Amount with interest : "
                            + totalAmont);
                    System.out.println("\t--------------------------------------------");

                    break;

                // ====================================================
                //              INVALID MAIN OPTION
                // ====================================================
                default:

                    System.out.println("\n\t********************************************");
                    System.out.println("\tInvalid input!!");
                    System.out.println("\tPlease check the input option.");
                    System.out.println("\t********************************************");
            }

            // ========================================================
            //                CONTINUE OPTION
            // ========================================================
            System.out.println("\n");
            System.out.println("\t================================================");
            System.out.print("\tDo you want to continue? (y/n) : ");

            loopOption = sc.next();

            System.out.println("\t================================================");

        } while (loopOption.equals("y") || loopOption.equals("Y"));

        // ============================================================
        //                    EXIT MESSAGE
        // ============================================================
        System.out.println("\n\n");
        System.out.println("\t================================================");
        System.out.println("\t        Thank You for using Calculator!        ");
        System.out.println("\t                 Have a nice day!               ");
        System.out.println("\t================================================");

        // Closing Scanner
        sc.close();
    }
}