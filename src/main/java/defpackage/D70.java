package defpackage;

import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'U' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class D70 {
    public static final Rg3 T;
    public static final D70 U;
    public static final D70 V;
    public static final D70 W;
    public static final D70 X;
    public static final D70 Y;
    public static final D70 Z;
    public static final D70 a0;
    public static final D70 b0;
    public static final D70 c0;
    public static final D70 d0;
    public static final D70 e0;
    public static final D70 f0;
    public static final D70 g0;
    public static final D70 h0;
    public static final D70 i0;
    public static final D70 j0;
    public static final D70 k0;
    public static final D70 l0;
    public static final D70 m0;
    public static final /* synthetic */ D70[] n0;
    public static final /* synthetic */ C5954m70 o0;
    public final String O;
    public final String P;
    public final C70 Q;
    public final boolean R;
    public final List S;

    static {
        C70 c70 = C70.O;
        D70 d70 = new D70("POWER_CONNECTED", 0, "power_connected", "Charger plugged in", c70, true, AbstractC6820pM.i("charging", "charger", "charge", "power", "battery"));
        U = d70;
        D70 d71 = new D70("POWER_DISCONNECTED", 1, "power_disconnected", "Charger unplugged", c70, true, AbstractC6820pM.i("charging", "charger", "charge", "power", "battery", "unplug", "nikal"));
        V = d71;
        D70 d72 = new D70("BATTERY_FULL", 2, "battery_full", "Battery full", c70, true, AbstractC6820pM.i("battery", "full", "charge", "charging", "100"));
        W = d72;
        D70 d73 = new D70("BATTERY_LOW", 3, "battery_low", "Battery low (20%)", c70, true, AbstractC6820pM.i("battery", "low", "kam", "khatam"));
        X = d73;
        D70 d74 = new D70("BATTERY_CRITICAL", 4, "battery_critical", "Battery critical (10%)", c70, true, AbstractC6820pM.i("battery", "critical", "low", "khatam"));
        Y = d74;
        D70 d75 = new D70("POWER_SAVE_ON", 5, "power_save_on", "Battery saver on", c70, false, AbstractC6820pM.i("saver", "power", "battery", "saving"));
        Z = d75;
        D70 d76 = new D70("POWER_SAVE_OFF", 6, "power_save_off", "Battery saver off", c70, false, AbstractC6820pM.i("saver", "power", "battery", "saving"));
        a0 = d76;
        C70 c71 = C70.P;
        D70 d77 = new D70("HEADSET_IN", 7, "headset_in", "Headphones plugged in", c71, true, AbstractC6820pM.i("headphone", "headphones", "headset", "earphone", "wire", "aux"));
        b0 = d77;
        D70 d78 = new D70("HEADSET_OUT", 8, "headset_out", "Headphones unplugged", c71, true, AbstractC6820pM.i("headphone", "headphones", "headset", "earphone", "wire", "aux"));
        c0 = d78;
        D70 d79 = new D70("BLUETOOTH_CONNECTED", 9, "bt_connected", "Bluetooth device connected", c71, true, AbstractC6820pM.i("bluetooth", "bt", "speaker", "buds", "earbuds", "airpods"));
        d0 = d79;
        D70 d710 = new D70("BLUETOOTH_DISCONNECTED", 10, "bt_disconnected", "Bluetooth device disconnected", c71, true, AbstractC6820pM.i("bluetooth", "bt", "speaker", "buds", "earbuds", "airpods"));
        e0 = d710;
        C70 c72 = C70.Q;
        D70 d711 = new D70("WIFI_CONNECTED", 11, "wifi_connected", "Wi-Fi connected", c72, false, AbstractC6820pM.i("wifi", "internet", "net", "network"));
        f0 = d711;
        D70 d712 = new D70("WIFI_LOST", 12, "wifi_lost", "Wi-Fi lost", c72, false, AbstractC6820pM.i("wifi", "internet", "net", "network"));
        g0 = d712;
        D70 d713 = new D70("AIRPLANE_ON", 13, "airplane_on", "Airplane mode on", c72, true, AbstractC6820pM.i("airplane", "flight", "aeroplane", "hawai"));
        h0 = d713;
        D70 d714 = new D70("AIRPLANE_OFF", 14, "airplane_off", "Airplane mode off", c72, true, AbstractC6820pM.i("airplane", "flight", "aeroplane", "hawai"));
        i0 = d714;
        C70 c73 = C70.R;
        D70 d715 = new D70("SILENT_ON", 15, "silent_on", "Phone put on silent", c73, false, AbstractC6820pM.i("silent", "ringer", "vibrate", "chup", "awaaz"));
        j0 = d715;
        D70 d716 = new D70("SILENT_OFF", 16, "silent_off", "Ringer back on", c73, false, AbstractC6820pM.i("silent", "ringer", "vibrate", "chup", "awaaz"));
        k0 = d716;
        D70 d717 = new D70("APP_INSTALLED", 17, "app_installed", "App installed", c73, true, AbstractC6820pM.i("app", "install", "apps", "application"));
        l0 = d717;
        D70 d718 = new D70("APP_REMOVED", 18, "app_removed", "App uninstalled", c73, true, AbstractC6820pM.i("app", "uninstall", "remove", "apps", "application", "hatana"));
        m0 = d718;
        D70[] d70Arr = {d70, d71, d72, d73, d74, d75, d76, d77, d78, d79, d710, d711, d712, d713, d714, d715, d716, d717, d718};
        n0 = d70Arr;
        o0 = new C5954m70(d70Arr);
        T = new Rg3(26);
    }

    public D70(String str, int i, String str2, String str3, C70 c70, boolean z, List list) {
        super(str, i);
        this.O = str2;
        this.P = str3;
        this.Q = c70;
        this.R = z;
        this.S = list;
    }

    public static D70 valueOf(String str) {
        return (D70) Enum.valueOf(D70.class, str);
    }

    public static D70[] values() {
        return (D70[]) n0.clone();
    }
}
