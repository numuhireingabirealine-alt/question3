/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.student.questio3;

/**
 *
 * @author PC
 */
import java.util.Scanner;

public class Questio3 {
    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);

        int mark;

        do {
            System.out.print("Enter your mark: ");
            mark = input.nextInt();

        } while (mark < 0 || mark > 100);

        System.out.println("Valid mark: " + mark);
    }
}
