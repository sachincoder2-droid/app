package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ai0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2901ai0 {
    public static final EnumC2901ai0 O;
    public static final EnumC2901ai0 P;
    public static final EnumC2901ai0 Q;
    public static final EnumC2901ai0 R;
    public static final EnumC2901ai0 S;
    public static final EnumC2901ai0 T;
    public static final EnumC2901ai0 U;
    public static final EnumC2901ai0 V;
    public static final EnumC2901ai0 W;
    public static final /* synthetic */ EnumC2901ai0[] X;

    static {
        EnumC2901ai0 enumC2901ai0 = new EnumC2901ai0("WORKS", 0);
        O = enumC2901ai0;
        EnumC2901ai0 enumC2901ai1 = new EnumC2901ai0("NO_CALL", 1);
        P = enumC2901ai1;
        EnumC2901ai0 enumC2901ai2 = new EnumC2901ai0("GONE", 2);
        Q = enumC2901ai2;
        EnumC2901ai0 enumC2901ai3 = new EnumC2901ai0("BUSY", 3);
        R = enumC2901ai3;
        EnumC2901ai0 enumC2901ai4 = new EnumC2901ai0("DAY_LIMIT", 4);
        S = enumC2901ai4;
        EnumC2901ai0 enumC2901ai5 = new EnumC2901ai0("MINUTE_LIMIT", 5);
        T = enumC2901ai5;
        EnumC2901ai0 enumC2901ai6 = new EnumC2901ai0("NO_CREDIT", 6);
        U = enumC2901ai6;
        EnumC2901ai0 enumC2901ai7 = new EnumC2901ai0("BAD_KEY", 7);
        V = enumC2901ai7;
        EnumC2901ai0 enumC2901ai8 = new EnumC2901ai0("UNREACHABLE", 8);
        W = enumC2901ai8;
        X = new EnumC2901ai0[]{enumC2901ai0, enumC2901ai1, enumC2901ai2, enumC2901ai3, enumC2901ai4, enumC2901ai5, enumC2901ai6, enumC2901ai7, enumC2901ai8};
    }

    public static EnumC2901ai0 valueOf(String str) {
        return (EnumC2901ai0) Enum.valueOf(EnumC2901ai0.class, str);
    }

    public static EnumC2901ai0[] values() {
        return (EnumC2901ai0[]) X.clone();
    }
}
