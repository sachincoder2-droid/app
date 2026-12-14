package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class OZ2 {
    public static final OZ2 O;
    public static final /* synthetic */ OZ2[] P;

    static {
        OZ2 oz2 = new OZ2("DEFAULT", 0);
        O = oz2;
        P = new OZ2[]{oz2, new OZ2("SIGNED", 1), new OZ2("FIXED", 2)};
    }

    public static OZ2[] values() {
        return (OZ2[]) P.clone();
    }
}
