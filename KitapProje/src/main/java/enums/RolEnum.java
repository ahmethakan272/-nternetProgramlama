package enums;

public enum RolEnum {
    ADMIN("admin"),
    KULLANICI("kullanıcı");

    private String name; //final olabilir

    RolEnum(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    } // fnal olursa set çalışmaz
}
