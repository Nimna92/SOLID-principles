public class MySQLDatabase implements RecordWriter {
    public void save(String record) {
        System.out.println("[MySQL] Saved: " + record);
    }
}
