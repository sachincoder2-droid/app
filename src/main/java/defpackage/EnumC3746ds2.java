package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ds2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3746ds2 {
    public static final EnumC3746ds2 O;
    public static final EnumC3746ds2 P;
    public static final EnumC3746ds2 Q;
    public static final EnumC3746ds2 R;
    public static final EnumC3746ds2 S;
    public static final EnumC3746ds2 T;
    public static final EnumC3746ds2 U;
    public static final EnumC3746ds2 V;
    public static final EnumC3746ds2 W;
    public static final /* synthetic */ EnumC3746ds2[] X;

    static {
        EnumC3746ds2 enumC3746ds2 = new EnumC3746ds2("NONE", 0);
        O = enumC3746ds2;
        EnumC3746ds2 enumC3746ds3 = new EnumC3746ds2("RETRY", 1);
        P = enumC3746ds3;
        EnumC3746ds2 enumC3746ds4 = new EnumC3746ds2("TURN_ON_NFC", 2);
        Q = enumC3746ds4;
        EnumC3746ds2 enumC3746ds5 = new EnumC3746ds2("TURN_ON_WIFI", 3);
        R = enumC3746ds5;
        EnumC3746ds2 enumC3746ds6 = new EnumC3746ds2("TURN_ON_LOCATION", 4);
        S = enumC3746ds6;
        EnumC3746ds2 enumC3746ds7 = new EnumC3746ds2("GRANT_PERMISSION", 5);
        T = enumC3746ds7;
        EnumC3746ds2 enumC3746ds8 = new EnumC3746ds2("FREE_SPACE", 6);
        U = enumC3746ds8;
        EnumC3746ds2 enumC3746ds9 = new EnumC3746ds2("QUICK_SHARE", 7);
        V = enumC3746ds9;
        EnumC3746ds2 enumC3746ds10 = new EnumC3746ds2("PICK_AGAIN", 8);
        W = enumC3746ds10;
        X = new EnumC3746ds2[]{enumC3746ds2, enumC3746ds3, enumC3746ds4, enumC3746ds5, enumC3746ds6, enumC3746ds7, enumC3746ds8, enumC3746ds9, enumC3746ds10};
    }

    public static EnumC3746ds2 valueOf(String str) {
        return (EnumC3746ds2) Enum.valueOf(EnumC3746ds2.class, str);
    }

    public static EnumC3746ds2[] values() {
        return (EnumC3746ds2[]) X.clone();
    }
}
