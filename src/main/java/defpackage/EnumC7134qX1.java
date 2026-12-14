package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qX1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7134qX1 {
    public static final EnumC7134qX1 O;
    public static final EnumC7134qX1 P;
    public static final EnumC7134qX1 Q;
    public static final EnumC7134qX1 R;
    public static final EnumC7134qX1 S;
    public static final /* synthetic */ EnumC7134qX1[] T;

    static {
        EnumC7134qX1 enumC7134qX1 = new EnumC7134qX1("LOSS", 0);
        O = enumC7134qX1;
        EnumC7134qX1 enumC7134qX2 = new EnumC7134qX1("ILLNESS", 1);
        P = enumC7134qX2;
        EnumC7134qX1 enumC7134qX3 = new EnumC7134qX1("HURT", 2);
        Q = enumC7134qX3;
        EnumC7134qX1 enumC7134qX4 = new EnumC7134qX1("LOW", 3);
        R = enumC7134qX4;
        EnumC7134qX1 enumC7134qX5 = new EnumC7134qX1("WORRY", 4);
        S = enumC7134qX5;
        T = new EnumC7134qX1[]{enumC7134qX1, enumC7134qX2, enumC7134qX3, enumC7134qX4, enumC7134qX5};
    }

    public static EnumC7134qX1 valueOf(String str) {
        return (EnumC7134qX1) Enum.valueOf(EnumC7134qX1.class, str);
    }

    public static EnumC7134qX1[] values() {
        return (EnumC7134qX1[]) T.clone();
    }
}
