package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ce, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0226Ce {
    public static final EnumC0226Ce O;
    public static final EnumC0226Ce P;
    public static final EnumC0226Ce Q;
    public static final /* synthetic */ EnumC0226Ce[] R;

    static {
        EnumC0226Ce enumC0226Ce = new EnumC0226Ce("NONE", 0);
        O = enumC0226Ce;
        EnumC0226Ce enumC0226Ce2 = new EnumC0226Ce("MISSING", 1);
        P = enumC0226Ce2;
        EnumC0226Ce enumC0226Ce3 = new EnumC0226Ce("EXPIRED", 2);
        Q = enumC0226Ce3;
        R = new EnumC0226Ce[]{enumC0226Ce, enumC0226Ce2, enumC0226Ce3};
    }

    public static EnumC0226Ce valueOf(String str) {
        return (EnumC0226Ce) Enum.valueOf(EnumC0226Ce.class, str);
    }

    public static EnumC0226Ce[] values() {
        return (EnumC0226Ce[]) R.clone();
    }
}
