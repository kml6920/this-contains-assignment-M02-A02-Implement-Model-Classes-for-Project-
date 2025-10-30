package model;

import java.util.ArrayList;
import java.util.List;

public class MetadataStore {
    private List<EmailMetadata> emails = new ArrayList<>();

    public void saveMetadata(EmailMetadata metadata) {
        emails.add(metadata);
        System.out.println("Metadata saved: " + metadata);
    }

    public List<EmailMetadata> getAllMetadata() {
        return emails;
    }
}
