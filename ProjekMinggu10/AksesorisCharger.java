public class AksesorisCharger extends AksesorisHP {
    public AksesorisCharger() {
        super("Charger HP", 100000);
    }

    @Override
    public void tampilkanLayanan() {
        System.out.println(
            "Layanan khusus: Charger HP untuk pengisian daya."
        );
    }
}
