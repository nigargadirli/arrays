public class Announcement {
    public String marka;
    public String model;
    public Integer il;
    public String reng;
    public String seher;
    public Integer qiymet;

    @Override
    public String toString() {
        return "Announcement{" +
                "marka='" + marka + '\'' +
                ", model='" + model + '\'' +
                ", il=" + il +
                ", reng='" + reng + '\'' +
                ", seher='" + seher + '\'' +
                ", qiymet=" + qiymet +
                '}';
    }

    public Announcement(String marka, String model, Integer il, String reng, String seher, Integer qiymet) {
        this.marka = marka;
        this.model = model;
        this.il = il;
        this.reng = reng;
        this.seher = seher;
        this.qiymet = qiymet;
    }
}
