package model;

public class DashboardView {
    private MetadataStore store;

    public DashboardView(MetadataStore store) {
        this.store = store;
    }

    public void display() {
        System.out.println("Dashboard displaying " + store.getAllMetadata().size() + " emails.");
    }
}

