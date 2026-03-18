package com.cms.main;

import java.util.Scanner;

import com.cms.dao.ComplaintDAO;
import com.cms.model.Complaint;

public class MainApp {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name:");
        String name = sc.nextLine();

        System.out.println("Enter your complaint:");
        String issue = sc.nextLine();

        Complaint c = new Complaint(name, issue);

        ComplaintDAO dao = new ComplaintDAO();
        dao.addComplaint(c);

        sc.close();
    }

	

	}


