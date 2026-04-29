package com.example.footballcrudapp.exception;

public class FootballCrudException {

    // 409 CONFLICT — resource already exists
    // 404 NOT FOUND — resource not found
    // 400 BAD REQUEST — invalid data

    public static class PlayerAlreadyExists extends RuntimeException {
        public PlayerAlreadyExists(String playerName) {
            super("Player already exists with name: " + playerName);
        }
    }

    public static class TeamAlreadyExists extends RuntimeException {
        public TeamAlreadyExists(String teamName) {
            super("Team already exists with name: " + teamName);
        }
    }

    public static class ManagerAlreadyAssigned extends RuntimeException {
        public ManagerAlreadyAssigned(String managerName, String teamName) {
            super("Manager '" + managerName + "' is already assigned to team: " + teamName);
        }
    }

    public static class PlayerNotFound extends RuntimeException {
        public PlayerNotFound(String playerName) {
            super("Player not found with name: " + playerName);
        }

        public PlayerNotFound(Integer id) {
            super("Player not found with id: " + id);
        }
    }

    public static class TeamNotFound extends RuntimeException {
        public TeamNotFound(String teamName) {
            super("Team not found with name: " + teamName);
        }
        public TeamNotFound(Integer id) {
            super("Team not found with id: " + id);
        }
    }

    public static class InvalidLeaguePosition extends RuntimeException {
        public InvalidLeaguePosition(int position) {
            super("Invalid league position: " + position + ". Premier League has 20 teams, position must be between 1 and 20.");
        }
    }

    public static class StadiumCapacityTooSmall extends RuntimeException {
        public StadiumCapacityTooSmall(String teamName, String stadium, int capacity) {
            super("Team '" + teamName + "' qualifies for Champions League, but stadium '" + stadium
                    + "' has only " + capacity + " seats. UEFA requires minimum 50,000.");
        }
    }
}

