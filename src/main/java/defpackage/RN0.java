package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class RN0 {
    public static final RN0 O;
    public static final RN0 P;
    public static final RN0 Q;
    public static final RN0 R;
    public static final /* synthetic */ RN0[] S;

    static {
        RN0 rn0 = new RN0("OK", 0);
        O = rn0;
        RN0 rn1 = new RN0("BROKEN", 1);
        P = rn1;
        RN0 rn2 = new RN0("REFUSED", 2);
        Q = rn2;
        RN0 rn3 = new RN0("SKIPPED", 3);
        R = rn3;
        S = new RN0[]{rn0, rn1, rn2, rn3};
    }

    public static RN0 valueOf(String str) {
        return (RN0) Enum.valueOf(RN0.class, str);
    }

    public static RN0[] values() {
        return (RN0[]) S.clone();
    }
}
