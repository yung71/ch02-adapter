package project02;

public class Main {
    public static void main(String[] args) {
        KoreanOutlet outlet = new KoreanOutlet();
        Charger adapter = new KoreanOutletAdapter(outlet);
        SmartPhone phone = new SmartPhone(adapter);

        phone.charge();
    }
}