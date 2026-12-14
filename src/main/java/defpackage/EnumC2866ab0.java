package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ab0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2866ab0 {
    public static final EnumC2866ab0 O;
    public static final EnumC2866ab0 P;
    public static final EnumC2866ab0 Q;
    public static final EnumC2866ab0 R;
    public static final /* synthetic */ EnumC2866ab0[] S;

    static {
        EnumC2866ab0 enumC2866ab0 = new EnumC2866ab0("IDENTIFIED", 0);
        O = enumC2866ab0;
        EnumC2866ab0 enumC2866ab1 = new EnumC2866ab0("UNSURE", 1);
        P = enumC2866ab1;
        EnumC2866ab0 enumC2866ab2 = new EnumC2866ab0("UNKNOWN", 2);
        Q = enumC2866ab2;
        EnumC2866ab0 enumC2866ab3 = new EnumC2866ab0("TOO_SMALL", 3);
        R = enumC2866ab3;
        S = new EnumC2866ab0[]{enumC2866ab0, enumC2866ab1, enumC2866ab2, enumC2866ab3};
    }

    public static EnumC2866ab0 valueOf(String str) {
        return (EnumC2866ab0) Enum.valueOf(EnumC2866ab0.class, str);
    }

    public static EnumC2866ab0[] values() {
        return (EnumC2866ab0[]) S.clone();
    }
}
