package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class RQ2 {
    public static final RQ2 O;
    public static final RQ2 P;
    public static final RQ2 Q;
    public static final RQ2 R;
    public static final /* synthetic */ RQ2[] S;

    static {
        RQ2 rq2 = new RQ2("OURS", 0);
        O = rq2;
        RQ2 rq3 = new RQ2("OTHER", 1);
        P = rq3;
        RQ2 rq4 = new RQ2("NONE", 2);
        Q = rq4;
        RQ2 rq5 = new RQ2("HIDDEN", 3);
        R = rq5;
        S = new RQ2[]{rq2, rq3, rq4, rq5};
    }

    public static RQ2 valueOf(String str) {
        return (RQ2) Enum.valueOf(RQ2.class, str);
    }

    public static RQ2[] values() {
        return (RQ2[]) S.clone();
    }
}
