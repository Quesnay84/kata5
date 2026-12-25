package software.ulpgc.katas.infrastructure;

public record Replica(String id, String service, String address, int port ) {
    public String healthUrl(){
        return "http://" + address + ":" + port + "/health";
    }
}
