package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Kd2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1057Kd2 {
    public static final EnumC1057Kd2 O;
    public static final EnumC1057Kd2 P;
    public static final EnumC1057Kd2 Q;
    public static final EnumC1057Kd2 R;
    public static final EnumC1057Kd2 S;
    public static final /* synthetic */ EnumC1057Kd2[] T;

    static {
        EnumC1057Kd2 enumC1057Kd2 = new EnumC1057Kd2("LAN", 0);
        O = enumC1057Kd2;
        EnumC1057Kd2 enumC1057Kd3 = new EnumC1057Kd2("BLUETOOTH", 1);
        P = enumC1057Kd3;
        EnumC1057Kd2 enumC1057Kd4 = new EnumC1057Kd2("CLOUD", 2);
        Q = enumC1057Kd4;
        EnumC1057Kd2 enumC1057Kd5 = new EnumC1057Kd2("OFFLINE", 3);
        R = enumC1057Kd5;
        EnumC1057Kd2 enumC1057Kd6 = new EnumC1057Kd2("UNKNOWN", 4);
        S = enumC1057Kd6;
        T = new EnumC1057Kd2[]{enumC1057Kd2, enumC1057Kd3, enumC1057Kd4, enumC1057Kd5, enumC1057Kd6};
    }

    public static EnumC1057Kd2 valueOf(String str) {
        return (EnumC1057Kd2) Enum.valueOf(EnumC1057Kd2.class, str);
    }

    public static EnumC1057Kd2[] values() {
        return (EnumC1057Kd2[]) T.clone();
    }
}
