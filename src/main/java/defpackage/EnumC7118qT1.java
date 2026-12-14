package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qT1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7118qT1 {
    public static final EnumC7118qT1 O;
    public static final EnumC7118qT1 P;
    public static final EnumC7118qT1 Q;
    public static final EnumC7118qT1 R;
    public static final /* synthetic */ EnumC7118qT1[] S;

    static {
        EnumC7118qT1 enumC7118qT1 = new EnumC7118qT1("DATE", 0);
        O = enumC7118qT1;
        EnumC7118qT1 enumC7118qT2 = new EnumC7118qT1("TIME", 1);
        P = enumC7118qT2;
        EnumC7118qT1 enumC7118qT3 = new EnumC7118qT1("DAY", 2);
        Q = enumC7118qT3;
        EnumC7118qT1 enumC7118qT4 = new EnumC7118qT1("MONTH", 3);
        R = enumC7118qT4;
        S = new EnumC7118qT1[]{enumC7118qT1, enumC7118qT2, enumC7118qT3, enumC7118qT4};
    }

    public static EnumC7118qT1 valueOf(String str) {
        return (EnumC7118qT1) Enum.valueOf(EnumC7118qT1.class, str);
    }

    public static EnumC7118qT1[] values() {
        return (EnumC7118qT1[]) S.clone();
    }
}
