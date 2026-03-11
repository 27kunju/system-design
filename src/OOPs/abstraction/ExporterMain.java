package OOPs.abstraction;



import java.util.List;

abstract class DataExporter {

    boolean validate(List<String> data) {
        // Check null or empty
        if (data == null || data.isEmpty()) {
            System.out.println("Export failed: No data to export.");
            return false;
        }

        System.out.println("Validation passed. Exporting " + data.size() + " records.");
        return true;
    }

    abstract void export(List<String> data);
}

class CSVExporter extends DataExporter {

    @Override
    void export(List<String> data) {
        if (!validate(data)) {
            return;
        }

        System.out.println("CSV: " + String.join(",", data));
    }
}

class JSONExporter extends DataExporter {

    @Override
    void export(List<String> data) {
        if (!validate(data)) {
            return;
        }

        String json = "[\"" + String.join("\", \"", data) + "\"]";
        System.out.println("JSON: " + json);
    }
}

public class ExporterMain{
    public static void main(String[] args) {

        DataExporter csv = new CSVExporter();
        csv.export(List.of("Alice", "Bob", "Charlie"));

        System.out.println();

        DataExporter json = new JSONExporter();
        json.export(List.of("Alice", "Bob", "Charlie"));

        System.out.println();

        csv.export(List.of()); // Should fail validation
    }
}
