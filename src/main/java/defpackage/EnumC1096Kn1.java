package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Kn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1096Kn1 {
    public static final EnumC1096Kn1 O;
    public static final EnumC1096Kn1 P;
    public static final EnumC1096Kn1 Q;
    public static final EnumC1096Kn1 R;
    public static final EnumC1096Kn1 S;
    public static final EnumC1096Kn1 T;
    public static final EnumC1096Kn1 U;
    public static final EnumC1096Kn1 V;
    public static final /* synthetic */ EnumC1096Kn1[] W;

    static {
        EnumC1096Kn1 enumC1096Kn1 = new EnumC1096Kn1("LATIN", 0);
        O = enumC1096Kn1;
        EnumC1096Kn1 enumC1096Kn2 = new EnumC1096Kn1("INDIC", 1);
        P = enumC1096Kn2;
        EnumC1096Kn1 enumC1096Kn3 = new EnumC1096Kn1("ARABIC", 2);
        Q = enumC1096Kn3;
        EnumC1096Kn1 enumC1096Kn4 = new EnumC1096Kn1("HANGUL", 3);
        R = enumC1096Kn4;
        EnumC1096Kn1 enumC1096Kn5 = new EnumC1096Kn1("CJK", 4);
        S = enumC1096Kn5;
        EnumC1096Kn1 enumC1096Kn6 = new EnumC1096Kn1("THAI", 5);
        T = enumC1096Kn6;
        EnumC1096Kn1 enumC1096Kn7 = new EnumC1096Kn1("CYRILLIC", 6);
        U = enumC1096Kn7;
        EnumC1096Kn1 enumC1096Kn8 = new EnumC1096Kn1("OTHER", 7);
        V = enumC1096Kn8;
        W = new EnumC1096Kn1[]{enumC1096Kn1, enumC1096Kn2, enumC1096Kn3, enumC1096Kn4, enumC1096Kn5, enumC1096Kn6, enumC1096Kn7, enumC1096Kn8};
    }

    public static EnumC1096Kn1 valueOf(String str) {
        return (EnumC1096Kn1) Enum.valueOf(EnumC1096Kn1.class, str);
    }

    public static EnumC1096Kn1[] values() {
        return (EnumC1096Kn1[]) W.clone();
    }
}
