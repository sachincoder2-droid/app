package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class K43 {
    public static final K43 O;
    public static final /* synthetic */ K43[] P;

    static {
        K43 k43 = new K43("DEFAULT", 0);
        O = k43;
        P = new K43[]{k43, new K43("SIGNED", 1), new K43("FIXED", 2)};
    }

    public static K43[] values() {
        return (K43[]) P.clone();
    }
}
