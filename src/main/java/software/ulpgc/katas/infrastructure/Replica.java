package software.ulpgc.katas.infrastructure;

public record Replica(String id, String service, String address, int port) {
    public String healthUrl() {
        return "http://" + this.address + ":" + this.port + "/health";
    }
}
