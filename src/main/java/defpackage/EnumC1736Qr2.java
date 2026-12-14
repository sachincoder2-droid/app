package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Qr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1736Qr2 {
    public static final EnumC1736Qr2 O;
    public static final EnumC1736Qr2 P;
    public static final EnumC1736Qr2 Q;
    public static final /* synthetic */ EnumC1736Qr2[] R;

    static {
        EnumC1736Qr2 enumC1736Qr2 = new EnumC1736Qr2("Tabs", 0);
        O = enumC1736Qr2;
        EnumC1736Qr2 enumC1736Qr3 = new EnumC1736Qr2("Divider", 1);
        P = enumC1736Qr3;
        EnumC1736Qr2 enumC1736Qr4 = new EnumC1736Qr2("Indicator", 2);
        Q = enumC1736Qr4;
        R = new EnumC1736Qr2[]{enumC1736Qr2, enumC1736Qr3, enumC1736Qr4};
    }

    public static EnumC1736Qr2 valueOf(String str) {
        return (EnumC1736Qr2) Enum.valueOf(EnumC1736Qr2.class, str);
    }

    public static EnumC1736Qr2[] values() {
        return (EnumC1736Qr2[]) R.clone();
    }
}
