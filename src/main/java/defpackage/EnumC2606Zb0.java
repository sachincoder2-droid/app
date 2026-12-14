package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Zb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2606Zb0 {
    public static final EnumC2606Zb0 O;
    public static final EnumC2606Zb0 P;
    public static final EnumC2606Zb0 Q;
    public static final EnumC2606Zb0 R;
    public static final /* synthetic */ EnumC2606Zb0[] S;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC2606Zb0 EF0;

    static {
        EnumC2606Zb0 enumC2606Zb0 = new EnumC2606Zb0("WRONG_TOOL", 0);
        EnumC2606Zb0 enumC2606Zb1 = new EnumC2606Zb0("WRONG_ARGS", 1);
        O = enumC2606Zb1;
        EnumC2606Zb0 enumC2606Zb2 = new EnumC2606Zb0("WRONG_TIMING", 2);
        P = enumC2606Zb2;
        EnumC2606Zb0 enumC2606Zb3 = new EnumC2606Zb0("WRONG_TARGET", 3);
        EnumC2606Zb0 enumC2606Zb4 = new EnumC2606Zb0("UNWANTED_ENTIRELY", 4);
        Q = enumC2606Zb4;
        EnumC2606Zb0 enumC2606Zb5 = new EnumC2606Zb0("EXECUTION_ERROR", 5);
        R = enumC2606Zb5;
        S = new EnumC2606Zb0[]{enumC2606Zb0, enumC2606Zb1, enumC2606Zb2, enumC2606Zb3, enumC2606Zb4, enumC2606Zb5, new EnumC2606Zb0("UNKNOWN", 6)};
    }

    public static EnumC2606Zb0 valueOf(String str) {
        return (EnumC2606Zb0) Enum.valueOf(EnumC2606Zb0.class, str);
    }

    public static EnumC2606Zb0[] values() {
        return (EnumC2606Zb0[]) S.clone();
    }
}
