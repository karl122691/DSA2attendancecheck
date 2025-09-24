/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package attendancecheck;

import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Attendancecheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students in class: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        String[] studentNames = new String[n];

      
        System.out.println("Enter " + n + " student names:");
        for (int i = 0; i < n; i++) {
            studentNames[i] = sc.nextLine();
        }

      
        System.out.print("Enter name to check attendance: ");
        String target = sc.nextLine();

       
        int position = linearSearch(studentNames, target);

        if (position == -1) {
            System.out.println(target + " is not in the class list.");
        } else {
            System.out.println(target + " is in the class list at position: " + (position + 1));
        }

        sc.close();
    }

   
    public static int linearSearch(String[] arr, String target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equalsIgnoreCase(target)) { 
                return i;
            }
        }
        return -1;
    }
}