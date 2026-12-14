package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Md, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1261Md {
    public static final EnumC1261Md O;
    public static final EnumC1261Md P;
    public static final EnumC1261Md Q;
    public static final EnumC1261Md R;
    public static final EnumC1261Md S;
    public static final EnumC1261Md T;
    public static final EnumC1261Md U;
    public static final /* synthetic */ EnumC1261Md[] V;

    static {
        EnumC1261Md enumC1261Md = new EnumC1261Md("Paragraph", 0);
        O = enumC1261Md;
        EnumC1261Md enumC1261Md2 = new EnumC1261Md("Span", 1);
        P = enumC1261Md2;
        EnumC1261Md enumC1261Md3 = new EnumC1261Md("VerbatimTts", 2);
        Q = enumC1261Md3;
        EnumC1261Md enumC1261Md4 = new EnumC1261Md("Url", 3);
        R = enumC1261Md4;
        EnumC1261Md enumC1261Md5 = new EnumC1261Md("Link", 4);
        S = enumC1261Md5;
        EnumC1261Md enumC1261Md6 = new EnumC1261Md("Clickable", 5);
        T = enumC1261Md6;
        EnumC1261Md enumC1261Md7 = new EnumC1261Md("String", 6);
        U = enumC1261Md7;
        V = new EnumC1261Md[]{enumC1261Md, enumC1261Md2, enumC1261Md3, enumC1261Md4, enumC1261Md5, enumC1261Md6, enumC1261Md7};
    }

    public static EnumC1261Md valueOf(String str) {
        return (EnumC1261Md) Enum.valueOf(EnumC1261Md.class, str);
    }

    public static EnumC1261Md[] values() {
        return (EnumC1261Md[]) V.clone();
    }
}
