package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4579h {
    public static final EnumC4579h O;
    public static final EnumC4579h P;
    public static final EnumC4579h Q;
    public static final EnumC4579h R;
    public static final /* synthetic */ EnumC4579h[] S;

    static {
        EnumC4579h enumC4579h = new EnumC4579h("GRANTED", 0);
        O = enumC4579h;
        EnumC4579h enumC4579h2 = new EnumC4579h("NO_ROOT", 1);
        P = enumC4579h2;
        EnumC4579h enumC4579h3 = new EnumC4579h("REFUSED", 2);
        Q = enumC4579h3;
        EnumC4579h enumC4579h4 = new EnumC4579h("TIMED_OUT", 3);
        R = enumC4579h4;
        S = new EnumC4579h[]{enumC4579h, enumC4579h2, enumC4579h3, enumC4579h4};
    }

    public static EnumC4579h valueOf(String str) {
        return (EnumC4579h) Enum.valueOf(EnumC4579h.class, str);
    }

    public static EnumC4579h[] values() {
        return (EnumC4579h[]) S.clone();
    }
}
