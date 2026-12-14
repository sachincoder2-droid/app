package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class KQ {
    public static final KQ O;
    public static final KQ P;
    public static final KQ Q;
    public static final /* synthetic */ KQ[] R;

    static {
        KQ kq = new KQ("ALWAYS_OVERRIDE", 0);
        O = kq;
        KQ kq2 = new KQ("REQUIRED", 1);
        P = kq2;
        KQ kq3 = new KQ("OPTIONAL", 2);
        Q = kq3;
        R = new KQ[]{kq, kq2, kq3};
    }

    public static KQ valueOf(String str) {
        return (KQ) Enum.valueOf(KQ.class, str);
    }

    public static KQ[] values() {
        return (KQ[]) R.clone();
    }
}
