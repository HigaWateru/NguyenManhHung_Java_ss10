interface RemoveControl {
    void powerOn();

    default void checkBattery() {
        System.out.println("Pin chạy ổn định");
    }
}
public class ss10_4 {
    public static void main(String[] args) {
        RemoveControl smartLight = new RemoveControl() {
            @Override
            public void powerOn() {
                System.out.println("Đèn đã bật");
            }
        };
        smartLight.powerOn();
        smartLight.checkBattery();
    }
}