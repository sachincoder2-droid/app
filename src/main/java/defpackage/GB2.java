package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class GB2 {
    public static final GB2 O;
    public static final GB2 P;
    public static final GB2 Q;
    public static final /* synthetic */ GB2[] R;

    static {
        GB2 gb2 = new GB2("FREE", 0);
        O = gb2;
        GB2 gb3 = new GB2("LICENSED", 1);
        P = gb3;
        GB2 gb4 = new GB2("PRO_MAX", 2);
        Q = gb4;
        R = new GB2[]{gb2, gb3, gb4};
    }

    public static GB2 valueOf(String str) {
        return (GB2) Enum.valueOf(GB2.class, str);
    }

    public static GB2[] values() {
        return (GB2[]) R.clone();
    }

    public final boolean a(GB2 gb2) {
        return ordinal() >= gb2.ordinal();
    }
}
