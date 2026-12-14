package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class L5 {
    public static final L5 O;
    public static final L5 P;
    public static final /* synthetic */ L5[] Q;

    static {
        L5 l5 = new L5("DONE", 0);
        O = l5;
        L5 l6 = new L5("RETRY", 1);
        P = l6;
        Q = new L5[]{l5, l6};
    }

    public static L5 valueOf(String str) {
        return (L5) Enum.valueOf(L5.class, str);
    }

    public static L5[] values() {
        return (L5[]) Q.clone();
    }
}
