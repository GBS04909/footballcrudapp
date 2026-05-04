package com.example.footballcrudapp.exception;

public class FootballCrudException{

    // 409 CONFLICT — resource already exists
    // 404 NOT FOUND — resource not found
    // 400 BAD REQUEST — invalid data
    public abstract static class FootballException extends RuntimeException {
        private final String messageKey;
        private final Object[] args;

        public FootballException(String messageKey, Object... args) {
            super(messageKey);
            this.messageKey = messageKey;
            this.args = args;
        }

        public String getMessageKey() {
            return messageKey;
        }

        public Object[] getArgs() {
            return args;
        }
    }

    public static class PlayerAlreadyExists extends FootballException {
        public PlayerAlreadyExists(String playerName) {
            super("player.already.exists", playerName);
        }
    }

    public static class TeamAlreadyExists extends FootballException {
        public TeamAlreadyExists(String teamName) {
            super("team.already.exists", teamName);
        }
    }

    public static class ManagerAlreadyAssigned extends FootballException {
        public ManagerAlreadyAssigned(String managerName, String teamName) {
            super("manager.already.assigned", managerName, teamName);
        }
    }

    public static class PlayerNotFound extends FootballException {
        public PlayerNotFound(String playerName) {
            super("player.not.found.by.name", playerName);
        }

        public PlayerNotFound(Integer id) {
            super("player.not.found.by.id", id);
        }
    }

    public static class TeamNotFound extends FootballException {
        public TeamNotFound(String teamName) {
            super("team.not.found.by.name", teamName);
        }
        public TeamNotFound(Integer id) {
            super("team.not.found.by.id", id);
        }
    }

    public static class InvalidLeaguePosition extends FootballException {
        public InvalidLeaguePosition(int position) {
            super("invalid.league.position", position);
        }
    }

    public static class StadiumCapacityTooSmall extends FootballException {
        public StadiumCapacityTooSmall(String teamName, String stadium, int capacity) {
            super("stadium.capacity.too.small", teamName, stadium, capacity);
        }
    }
}

