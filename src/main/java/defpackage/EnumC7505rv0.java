package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: rv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7505rv0 {
    public static final EnumC7505rv0 O;
    public static final EnumC7505rv0 P;
    public static final EnumC7505rv0 Q;
    public static final EnumC7505rv0 R;
    public static final /* synthetic */ EnumC7505rv0[] S;

    static {
        EnumC7505rv0 enumC7505rv0 = new EnumC7505rv0("NONE", 0);
        O = enumC7505rv0;
        EnumC7505rv0 enumC7505rv1 = new EnumC7505rv0("ON_PLAN", 1);
        P = enumC7505rv1;
        EnumC7505rv0 enumC7505rv2 = new EnumC7505rv0("OTHER_BRAIN", 2);
        Q = enumC7505rv2;
        EnumC7505rv0 enumC7505rv3 = new EnumC7505rv0("ENDED", 3);
        R = enumC7505rv3;
        S = new EnumC7505rv0[]{enumC7505rv0, enumC7505rv1, enumC7505rv2, enumC7505rv3};
    }

    public static EnumC7505rv0 valueOf(String str) {
        return (EnumC7505rv0) Enum.valueOf(EnumC7505rv0.class, str);
    }

    public static EnumC7505rv0[] values() {
        return (EnumC7505rv0[]) S.clone();
    }
}
