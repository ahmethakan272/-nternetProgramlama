package enums;

public enum SiparisDurumEnum {
    BEKLEMEDE("beklemede"), // içerdeki yazı kullanıcı için
    TESLIMEDILDI("teslim edildi"),
    GONDERILDI("gönderildi");

    private String name;

    SiparisDurumEnum(String name){
        this.name=name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
