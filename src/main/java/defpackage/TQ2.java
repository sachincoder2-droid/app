package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class TQ2 {
    public static final TQ2 O;
    public static final TQ2 P;
    public static final TQ2 Q;
    public static final /* synthetic */ TQ2[] R;

    static {
        TQ2 tq2 = new TQ2("HOME", 0);
        O = tq2;
        TQ2 tq3 = new TQ2("LOCK", 1);
        P = tq3;
        TQ2 tq4 = new TQ2("BOTH", 2);
        Q = tq4;
        R = new TQ2[]{tq2, tq3, tq4};
    }

    public static TQ2 valueOf(String str) {
        return (TQ2) Enum.valueOf(TQ2.class, str);
    }

    public static TQ2[] values() {
        return (TQ2[]) R.clone();
    }
}
