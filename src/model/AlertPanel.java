package model;

public class AlertPanel {
    private FlaggingEngine flagger;

    //  This constructor takes a FlaggingEngine argument
    public AlertPanel(FlaggingEngine flagger) {
        this.flagger = flagger;
    }

    public void showAlerts() {
        flagger.checkFlags();
    }
}

