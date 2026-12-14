package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: eP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3887eP0 {
    public static final EnumC3887eP0 O;
    public static final EnumC3887eP0 P;
    public static final EnumC3887eP0 Q;
    public static final EnumC3887eP0 R;
    public static final EnumC3887eP0 S;
    public static final EnumC3887eP0 T;
    public static final EnumC3887eP0 U;
    public static final EnumC3887eP0 V;
    public static final EnumC3887eP0 W;
    public static final /* synthetic */ EnumC3887eP0[] X;

    static {
        EnumC3887eP0 enumC3887eP0 = new EnumC3887eP0("NONE", 0);
        O = enumC3887eP0;
        EnumC3887eP0 enumC3887eP1 = new EnumC3887eP0("ROUTINE", 1);
        P = enumC3887eP1;
        EnumC3887eP0 enumC3887eP2 = new EnumC3887eP0("RETRY", 2);
        Q = enumC3887eP2;
        EnumC3887eP0 enumC3887eP3 = new EnumC3887eP0("BUSY", 3);
        R = enumC3887eP3;
        EnumC3887eP0 enumC3887eP4 = new EnumC3887eP0("QUOTA", 4);
        S = enumC3887eP4;
        EnumC3887eP0 enumC3887eP5 = new EnumC3887eP0("FATAL", 5);
        T = enumC3887eP5;
        EnumC3887eP0 enumC3887eP6 = new EnumC3887eP0("UNDECLARED_CALL", 6);
        U = enumC3887eP6;
        EnumC3887eP0 enumC3887eP7 = new EnumC3887eP0("HANDLE_HELD", 7);
        V = enumC3887eP7;
        EnumC3887eP0 enumC3887eP8 = new EnumC3887eP0("STALE_HANDLE", 8);
        W = enumC3887eP8;
        X = new EnumC3887eP0[]{enumC3887eP0, enumC3887eP1, enumC3887eP2, enumC3887eP3, enumC3887eP4, enumC3887eP5, enumC3887eP6, enumC3887eP7, enumC3887eP8};
    }

    public static EnumC3887eP0 valueOf(String str) {
        return (EnumC3887eP0) Enum.valueOf(EnumC3887eP0.class, str);
    }

    public static EnumC3887eP0[] values() {
        return (EnumC3887eP0[]) X.clone();
    }
}
