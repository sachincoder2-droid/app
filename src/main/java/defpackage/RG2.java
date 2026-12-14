package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class RG2 {
    public static final RG2 O;
    public static final RG2 P;
    public static final RG2 Q;
    public static final /* synthetic */ RG2[] R;

    static {
        RG2 rg2 = new RG2("ASKED", 0);
        O = rg2;
        RG2 rg3 = new RG2("NOT_ASKED", 1);
        P = rg3;
        RG2 rg4 = new RG2("UNKNOWN", 2);
        Q = rg4;
        R = new RG2[]{rg2, rg3, rg4};
    }

    public static RG2 valueOf(String str) {
        return (RG2) Enum.valueOf(RG2.class, str);
    }

    public static RG2[] values() {
        return (RG2[]) R.clone();
    }
}
