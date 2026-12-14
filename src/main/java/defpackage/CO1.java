package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class CO1 {
    public static final CO1 O;
    public static final CO1 P;
    public static final CO1 Q;
    public static final CO1 R;
    public static final CO1 S;
    public static final CO1 T;
    public static final /* synthetic */ CO1[] U;

    static {
        CO1 co1 = new CO1("ShutDown", 0);
        O = co1;
        CO1 co2 = new CO1("ShuttingDown", 1);
        P = co2;
        CO1 co3 = new CO1("Inactive", 2);
        Q = co3;
        CO1 co4 = new CO1("InactivePendingWork", 3);
        R = co4;
        CO1 co5 = new CO1("Idle", 4);
        S = co5;
        CO1 co6 = new CO1("PendingWork", 5);
        T = co6;
        U = new CO1[]{co1, co2, co3, co4, co5, co6};
    }

    public static CO1 valueOf(String str) {
        return (CO1) Enum.valueOf(CO1.class, str);
    }

    public static CO1[] values() {
        return (CO1[]) U.clone();
    }
}
