package de.hbrs.parkhaus.util;

public enum Command {

    ENTER("enter"),
    LEAVE("leave"),
    START("start"),
    STOP("start"),
    UNDO("undo"),
    REDO("redo"),
    FULL("full"),
    CARS("cars"),
    MAX("max"),
    MIN("min"),
    SUM("sum"),
    AVG("avg"),
    CHART("chart"),
    CONFIG("config"),
    OCCUPIED("occupied"),
    INVALID("invalid"),
    TOMCAT("tomcat"),
    SUM_DAILY_GAIN("daily price sum"),
    SUM_WEEKLY_GAIN("weekly price sum"),
    ACTUAL_COSTS("actual costs"),
    CHANGE_MAX("change_max"),
    CHANGE_OPEN_FROM("change_open_from"),
    CHANGE_OPEN_TO("change_open_to"),
    CHANGE_DELAY("change_delay"),
    CHANGE_SIMULATION_SPEED("change_simulation_speed"),
    DEFAULT("");

    private final String cmd;

    Command(String cmd) {
        this.cmd = cmd;
    }

    @Override
    public String toString() {
        return cmd;
    }

    public static Command from(String cmd) {
        for (Command command : Command.values()) {
            if (command.cmd.equalsIgnoreCase(cmd)) {
                return command;
            }
        }
        return DEFAULT;
    }
}
