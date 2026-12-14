package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7206qn0 {
    public static final EnumC7206qn0 O;
    public static final EnumC7206qn0 P;
    public static final EnumC7206qn0 Q;
    public static final EnumC7206qn0 R;
    public static final /* synthetic */ EnumC7206qn0[] S;

    static {
        EnumC7206qn0 enumC7206qn0 = new EnumC7206qn0("ASK", 0);
        O = enumC7206qn0;
        EnumC7206qn0 enumC7206qn1 = new EnumC7206qn0("OFF", 1);
        P = enumC7206qn1;
        EnumC7206qn0 enumC7206qn2 = new EnumC7206qn0("NO", 2);
        Q = enumC7206qn2;
        EnumC7206qn0 enumC7206qn3 = new EnumC7206qn0("NOTHING", 3);
        R = enumC7206qn3;
        S = new EnumC7206qn0[]{enumC7206qn0, enumC7206qn1, enumC7206qn2, enumC7206qn3};
    }

    public static EnumC7206qn0 valueOf(String str) {
        return (EnumC7206qn0) Enum.valueOf(EnumC7206qn0.class, str);
    }

    public static EnumC7206qn0[] values() {
        return (EnumC7206qn0[]) S.clone();
    }
}
