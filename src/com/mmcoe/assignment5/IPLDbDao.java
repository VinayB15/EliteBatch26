package com.mmcoe.assignment5;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class IPLDbDao {
	public boolean addTeam(Team team) {
		try (Connection conn = IPLJdbcUtil.getConnection();
			 PreparedStatement stmt = conn.prepareStatement("insert into teams (name) values (?)")) {
			stmt.setString(1, team.getName());
			return stmt.executeUpdate() > 0;
		} catch (SQLException e) {
			return false;
		}
	}

	public int getTeamId(String teamName) throws SQLException {
		try (Connection conn = IPLJdbcUtil.getConnection();
			 PreparedStatement stmt = conn.prepareStatement("select id from teams where name = ?")) {
			stmt.setString(1, teamName);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) return rs.getInt("id");
			return -1;
		}
	}

	public List<String> listTeams() {
		List<String> teams = new ArrayList<>();
		try (Connection conn = IPLJdbcUtil.getConnection();
			 PreparedStatement stmt = conn.prepareStatement("select name from teams order by name");
			 ResultSet rs = stmt.executeQuery()) {
			while (rs.next()) teams.add(rs.getString("name"));
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return teams;
	}

	public boolean deleteTeam(String teamName) {
		try (Connection conn = IPLJdbcUtil.getConnection()) {
			conn.setAutoCommit(false);
			try {
				int teamId = getTeamId(teamName);
				if (teamId == -1) return false;
				try (PreparedStatement s1 = conn.prepareStatement("delete from players where team_id = ?");
					 PreparedStatement s2 = conn.prepareStatement("delete from teams where id = ?")) {
					s1.setInt(1, teamId); s1.executeUpdate();
					s2.setInt(1, teamId); s2.executeUpdate();
				}
				conn.commit();
				return true;
			} catch (SQLException e) {
				conn.rollback();
				return false;
			}
		} catch (SQLException e) {
			return false;
		}
	}

	public boolean addPlayer(String teamName, Player p) {
		try (Connection conn = IPLJdbcUtil.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(
				 "insert into players (name, jersey_number, role, nationality, bidding_amount, team_id) values (?,?,?,?,?,?)")) {
			int teamId = getTeamId(teamName);
			if (teamId == -1) return false;
			stmt.setString(1, p.getName());
			stmt.setInt(2, p.getJerseyNumber());
			stmt.setString(3, p.getRole());
			stmt.setString(4, p.getNationality());
			stmt.setDouble(5, p.getBiddingAmount());
			stmt.setInt(6, teamId);
			return stmt.executeUpdate() > 0;
		} catch (SQLException e) {
			return false;
		}
	}

	public boolean deletePlayer(String teamName, int jerseyNumber) {
		try (Connection conn = IPLJdbcUtil.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(
				 "delete from players where team_id = (select id from teams where name = ?) and jersey_number = ?")) {
			stmt.setString(1, teamName);
			stmt.setInt(2, jerseyNumber);
			return stmt.executeUpdate() > 0;
		} catch (SQLException e) {
			return false;
		}
	}

	public boolean updatePlayerBidding(String teamName, int jerseyNumber, double newAmount) {
		try (Connection conn = IPLJdbcUtil.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(
				 "update players set bidding_amount = ? where team_id = (select id from teams where name = ?) and jersey_number = ?")) {
			stmt.setDouble(1, newAmount);
			stmt.setString(2, teamName);
			stmt.setInt(3, jerseyNumber);
			return stmt.executeUpdate() > 0;
		} catch (SQLException e) {
			return false;
		}
	}

	public List<Player> getPlayers(String teamName) {
		List<Player> players = new ArrayList<>();
		try (Connection conn = IPLJdbcUtil.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(
				 "select name, jersey_number, role, nationality, bidding_amount from players where team_id = (select id from teams where name = ?) order by jersey_number")) {
			stmt.setString(1, teamName);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				players.add(new Player(rs.getString("name"), rs.getInt("jersey_number"),
					rs.getString("role"), rs.getString("nationality"), rs.getDouble("bidding_amount")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return players;
	}

	public List<Player> findPlayersByPrice(double min, double max) {
		List<Player> players = new ArrayList<>();
		try (Connection conn = IPLJdbcUtil.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(
				 "select name, jersey_number, role, nationality, bidding_amount from players where bidding_amount between ? and ? order by bidding_amount")) {
			stmt.setDouble(1, min);
			stmt.setDouble(2, max);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				players.add(new Player(rs.getString("name"), rs.getInt("jersey_number"),
					rs.getString("role"), rs.getString("nationality"), rs.getDouble("bidding_amount")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return players;
	}
}
