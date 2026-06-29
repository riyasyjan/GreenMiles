package greenmiles.dto;

public class WalletResponse {

    private String name;
    private Integer greenPoints;
    private String badge;
    private Integer nextBadgePoints;

    public WalletResponse() {
    }

    public WalletResponse(String name, Integer greenPoints, String badge, Integer nextBadgePoints) {
        this.name = name;
        this.greenPoints = greenPoints;
        this.badge = badge;
        this.nextBadgePoints = nextBadgePoints;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getGreenPoints() {
        return greenPoints;
    }

    public void setGreenPoints(Integer greenPoints) {
        this.greenPoints = greenPoints;
    }

    public String getBadge() {
        return badge;
    }

    public void setBadge(String badge) {
        this.badge = badge;
    }

    public Integer getNextBadgePoints() {
        return nextBadgePoints;
    }

    public void setNextBadgePoints(Integer nextBadgePoints) {
        this.nextBadgePoints = nextBadgePoints;
    }
}