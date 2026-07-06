package com.mmcoe.assignment5;

import java.util.List;

public class IPLService {
	private IPLDbDao dao;

	public IPLService() {
		dao = new IPLDbDao();
	}

	public boolean addTeam(Team team) {
		return dao.addTeam(team);
	}

	public boolean deleteTeam(String name) {
		return dao.deleteTeam(name);
	}

	public List<String> listTeams() {
		return dao.listTeams();
	}

	public boolean addPlayer(String teamName, Player p) {
		return dao.addPlayer(teamName, p);
	}

	public boolean deletePlayer(String teamName, int jerseyNumber) {
		return dao.deletePlayer(teamName, jerseyNumber);
	}

	public boolean updatePlayerBidding(String teamName, int jerseyNumber, double newAmount) {
		return dao.updatePlayerBidding(teamName, jerseyNumber, newAmount);
	}

	public void displayTeam(String teamName) throws TeamNotFoundException {
		List<Player> players = dao.getPlayers(teamName);
		if (teamName == null || players.isEmpty())
			throw new TeamNotFoundException("Team not found: " + teamName);
		System.out.println("Team: " + teamName);
		System.out.println("Players:");
		for (int i = 0; i < players.size(); i++)
			System.out.println("  " + (i + 1) + ". " + players.get(i));
	}

	public Team findTeamByName(String name) throws TeamNotFoundException {
		List<String> teams = dao.listTeams();
		for (String t : teams) {
			if (t.equalsIgnoreCase(name))
				return new Team(t);
		}
		throw new TeamNotFoundException("Team not found: " + name);
	}

	public void displayAllTeams() {
		List<String> teams = dao.listTeams();
		if (teams.isEmpty()) {
			System.out.println("No teams found.");
			return;
		}
		for (String teamName : teams) {
			try {
				displayTeam(teamName);
				System.out.println();
			} catch (TeamNotFoundException ignored) {}
		}
	}

	public void findPlayersByPrice(double min, double max) {
		List<Player> players = dao.findPlayersByPrice(min, max);
		if (players.isEmpty())
			System.out.println("No players in that price range.");
		else
			players.forEach(System.out::println);
	}
}
