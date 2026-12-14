package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: hM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4680hM1 {
    public static final EnumC4680hM1 O;
    public static final EnumC4680hM1 P;
    public static final EnumC4680hM1 Q;
    public static final EnumC4680hM1 R;
    public static final EnumC4680hM1 S;
    public static final /* synthetic */ EnumC4680hM1[] T;

    static {
        EnumC4680hM1 enumC4680hM1 = new EnumC4680hM1("SHARING", 0);
        O = enumC4680hM1;
        EnumC4680hM1 enumC4680hM2 = new EnumC4680hM1("DENIED", 1);
        P = enumC4680hM2;
        EnumC4680hM1 enumC4680hM3 = new EnumC4680hM1("NOT_SHOWN", 2);
        Q = enumC4680hM3;
        EnumC4680hM1 enumC4680hM4 = new EnumC4680hM1("CAPTURE_FAILED", 3);
        R = enumC4680hM4;
        EnumC4680hM1 enumC4680hM5 = new EnumC4680hM1("STILL_OPEN", 4);
        S = enumC4680hM5;
        T = new EnumC4680hM1[]{enumC4680hM1, enumC4680hM2, enumC4680hM3, enumC4680hM4, enumC4680hM5};
    }

    public static EnumC4680hM1 valueOf(String str) {
        return (EnumC4680hM1) Enum.valueOf(EnumC4680hM1.class, str);
    }

    public static EnumC4680hM1[] values() {
        return (EnumC4680hM1[]) T.clone();
    }
}
