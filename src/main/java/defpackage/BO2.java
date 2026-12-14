package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class BO2 {
    public static final BO2 O;
    public static final BO2 P;
    public static final BO2 Q;
    public static final /* synthetic */ BO2[] R;

    static {
        BO2 bo2 = new BO2("ASK", 0);
        O = bo2;
        BO2 bo3 = new BO2("OFF", 1);
        P = bo3;
        BO2 bo4 = new BO2("NOTHING", 2);
        Q = bo4;
        R = new BO2[]{bo2, bo3, bo4};
    }

    public static BO2 valueOf(String str) {
        return (BO2) Enum.valueOf(BO2.class, str);
    }

    public static BO2[] values() {
        return (BO2[]) R.clone();
    }
}
