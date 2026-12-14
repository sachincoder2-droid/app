package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class FC0 {
    public static final FC0 O;
    public static final FC0 P;
    public static final FC0 Q;
    public static final /* synthetic */ FC0[] R;

    static {
        FC0 fc0 = new FC0("FRIENDLY", 0);
        O = fc0;
        FC0 fc1 = new FC0("ROMANTIC", 1);
        P = fc1;
        FC0 fc2 = new FC0("INTENSE", 2);
        Q = fc2;
        R = new FC0[]{fc0, fc1, fc2};
    }

    public static FC0 valueOf(String str) {
        return (FC0) Enum.valueOf(FC0.class, str);
    }

    public static FC0[] values() {
        return (FC0[]) R.clone();
    }

    public final String a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "friendly";
        }
        if (iOrdinal == 1) {
            return "romantic";
        }
        if (iOrdinal == 2) {
            return "intense";
        }
        throw new C6288nN();
    }
}
