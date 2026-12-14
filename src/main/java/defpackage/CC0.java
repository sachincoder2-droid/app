package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class CC0 {
    public static final CC0 O;
    public static final CC0 P;
    public static final CC0 Q;
    public static final CC0 R;
    public static final CC0 S;
    public static final CC0 T;
    public static final CC0 U;
    public static final /* synthetic */ CC0[] V;

    static {
        CC0 cc0 = new CC0("NEEDS_PAYMENT", 0);
        O = cc0;
        CC0 cc1 = new CC0("NEEDS_AGE", 1);
        P = cc1;
        CC0 cc2 = new CC0("NEEDS_ACK", 2);
        Q = cc2;
        CC0 cc3 = new CC0("SAFETY_HOLD", 3);
        R = cc3;
        CC0 cc4 = new CC0("NEEDS_CONSENT_RECORD", 4);
        S = cc4;
        CC0 cc5 = new CC0("TERMS_CHANGED", 5);
        T = cc5;
        CC0 cc6 = new CC0("MINOR_LOCK", 6);
        U = cc6;
        V = new CC0[]{cc0, cc1, cc2, cc3, cc4, cc5, cc6};
    }

    public static CC0 valueOf(String str) {
        return (CC0) Enum.valueOf(CC0.class, str);
    }

    public static CC0[] values() {
        return (CC0[]) V.clone();
    }
}
