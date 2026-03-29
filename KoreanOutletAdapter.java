package project02;

public class KoreanOutletAdapter implements Charger {
    private KoreanOutlet outlet;

    public KoreanOutletAdapter(KoreanOutlet outlet) {
        this.outlet = outlet;
    }

    @Override
    public int charge() {
        int voltage = outlet.provide();
        System.out.println("Adapter가 " + voltage + "V를 변환합니다.");
        return voltage; // 변환된 전압 반환
    }
}