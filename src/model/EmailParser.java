package model;

public class EmailParser {
    private MetadataStore store;

    public EmailParser(MetadataStore store) {
        this.store = store;
    }

    public void parse(String filePath) {
        System.out.println("Parsing email file: " + filePath);
        store.saveMetadata(new EmailMetadata("example@domain.com", "Test Email", "2025-10-30"));
    }
}


