package com.mmcoe.assignment5;

import java.util.Scanner;

public class IPLMain {
	public static void main(String[] args) {
		IPLService service = new IPLService();
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n===== IPL Management =====");
			System.out.println("1. Add Team");
			System.out.println("2. Delete Team");
			System.out.println("3. Add Player");
			System.out.println("4. Delete Player");
			System.out.println("5. Update Player Bidding");
			System.out.println("6. Display Team");
			System.out.println("7. Display All Teams");
			System.out.println("8. Find Players by Price Range");
			System.out.println("0. Exit");
			System.out.print("Choice: ");

			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
				case 1 -> {
					System.out.print("Team name: ");
					String name = sc.nextLine();
					if (service.addTeam(new Team(name)))
						System.out.println("Team added.");
					else
						System.out.println("Failed to add team.");
				}
				case 2 -> {
					System.out.print("Team name: ");
					if (service.deleteTeam(sc.nextLine()))
						System.out.println("Team deleted.");
					else
						System.out.println("Team not found.");
				}
				case 3 -> {
					System.out.print("Team name: ");
					String team = sc.nextLine();
					System.out.print("Player name: ");
					String pname = sc.nextLine();
					System.out.print("Jersey number: ");
					int jersey = sc.nextInt();
					sc.nextLine();
					System.out.print("Role: ");
					String role = sc.nextLine();
					System.out.print("Nationality: ");
					String nation = sc.nextLine();
					System.out.print("Bidding amount: ");
					double amt = sc.nextDouble();
					if (service.addPlayer(team, new Player(pname, jersey, role, nation, amt)))
						System.out.println("Player added.");
					else
						System.out.println("Failed to add player.");
				}
				case 4 -> {
					System.out.print("Team name: ");
					String tname = sc.nextLine();
					System.out.print("Jersey number: ");
					int jnum = sc.nextInt();
					if (service.deletePlayer(tname, jnum))
						System.out.println("Player deleted.");
					else
						System.out.println("Player not found.");
				}
				case 5 -> {
					System.out.print("Team name: ");
					String tn = sc.nextLine();
					System.out.print("Jersey number: ");
					int jn = sc.nextInt();
					System.out.print("New bidding amount: ");
					double amt2 = sc.nextDouble();
					if (service.updatePlayerBidding(tn, jn, amt2))
						System.out.println("Bidding amount updated.");
					else
						System.out.println("Player not found.");
				}
				case 6 -> {
					System.out.print("Team name: ");
					try {
						service.displayTeam(sc.nextLine());
					} catch (TeamNotFoundException e) {
						System.out.println(e.getMessage());
					}
				}
				case 7 -> service.displayAllTeams();
				case 8 -> {
					System.out.print("Min price: ");
					double min = sc.nextDouble();
					System.out.print("Max price: ");
					double max = sc.nextDouble();
					service.findPlayersByPrice(min, max);
				}
				case 0 -> {
					System.out.println("Bye.");
					sc.close();
					return;
				}
				default -> System.out.println("Invalid choice.");
			}
		}
	}
}
