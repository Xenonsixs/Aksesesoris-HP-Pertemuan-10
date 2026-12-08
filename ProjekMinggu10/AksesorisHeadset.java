public class AksesorisHeadset extends AksesorisHP {
    public AksesorisHeadset() {
        super("Headset", 75000);
    }

    @Override
    public void tampilkanLayanan() {
        System.out.println(
            "Layanan khusus: Headset untuk mendengarkan audio."
        );
    }
}
