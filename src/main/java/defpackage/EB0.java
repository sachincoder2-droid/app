package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class EB0 {
    public static final EB0 O;
    public static final EB0 P;
    public static final EB0 Q;
    public static final /* synthetic */ EB0[] R;

    static {
        EB0 eb0 = new EB0("ASKED", 0);
        O = eb0;
        EB0 eb1 = new EB0("NOT_ASKED", 1);
        P = eb1;
        EB0 eb2 = new EB0("UNKNOWN", 2);
        Q = eb2;
        R = new EB0[]{eb0, eb1, eb2};
    }

    public static EB0 valueOf(String str) {
        return (EB0) Enum.valueOf(EB0.class, str);
    }

    public static EB0[] values() {
        return (EB0[]) R.clone();
    }
}
