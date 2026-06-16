package enums;

public enum OdemeDurumEnum {
    ODENDI("ödendi"),
    ODENMEDI("ödenmedi");

    private String name;

    OdemeDurumEnum(String name){
        this.name=name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
