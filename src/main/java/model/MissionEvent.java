package model;

public class MissionEvent {
    private Integer id;
    private Integer astronautId;
    private MissionEventType eventType;
    private Integer day;
    private MissionEventType type;
    private Integer basePoints;

    public MissionEvent(){}

    public MissionEvent(Integer id, Integer astronautId, MissionEventType eventType, Integer day, MissionEventType type, Integer basePoints) {
        this.id = id;
        this.astronautId = astronautId;
        this.eventType = eventType;
        this.day = day;
        this.type = type;
        this.basePoints = basePoints;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getAstronautId() {
        return astronautId;
    }

    public void setAstronautId(Integer astronautId) {
        this.astronautId = astronautId;
    }

    public MissionEventType getEventType() {
        return eventType;
    }

    public void setEventType(MissionEventType eventType) {
        this.eventType = eventType;
    }

    public Integer getDay() {
        return day;
    }

    public void setDay(Integer day) {
        this.day = day;
    }

    public MissionEventType getType() {
        return type;
    }

    public void setType(MissionEventType type) {
        this.type = type;
    }

    public Integer getBasePoints() {
        return basePoints;
    }

    public void setBasePoints(Integer basePoints) {
        this.basePoints = basePoints;
    }

    @Override
    public String toString() {
        return "MissionEvent{" +
                "id=" + id +
                ", astronautId=" + astronautId +
                ", eventType=" + eventType +
                ", day=" + day +
                ", type=" + type +
                ", basePoints=" + basePoints +
                '}';
    }
}
