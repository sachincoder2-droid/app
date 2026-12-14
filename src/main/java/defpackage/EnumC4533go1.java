package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: go1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4533go1 {
    public static final EnumC4533go1 O;
    public static final EnumC4533go1 P;
    public static final EnumC4533go1 Q;
    public static final EnumC4533go1 R;
    public static final /* synthetic */ EnumC4533go1[] S;

    static {
        EnumC4533go1 enumC4533go1 = new EnumC4533go1("GOOD", 0);
        O = enumC4533go1;
        EnumC4533go1 enumC4533go2 = new EnumC4533go1("BAD", 1);
        P = enumC4533go2;
        EnumC4533go1 enumC4533go3 = new EnumC4533go1("WARN", 2);
        Q = enumC4533go3;
        EnumC4533go1 enumC4533go4 = new EnumC4533go1("INFO", 3);
        R = enumC4533go4;
        S = new EnumC4533go1[]{enumC4533go1, enumC4533go2, enumC4533go3, enumC4533go4};
    }

    public static EnumC4533go1 valueOf(String str) {
        return (EnumC4533go1) Enum.valueOf(EnumC4533go1.class, str);
    }

    public static EnumC4533go1[] values() {
        return (EnumC4533go1[]) S.clone();
    }
}
