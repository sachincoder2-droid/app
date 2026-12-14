package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Rv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1855Rv1 {
    public static final EnumC1855Rv1 O;
    public static final EnumC1855Rv1 P;
    public static final /* synthetic */ EnumC1855Rv1[] Q;

    static {
        EnumC1855Rv1 enumC1855Rv1 = new EnumC1855Rv1("Vertical", 0);
        O = enumC1855Rv1;
        EnumC1855Rv1 enumC1855Rv2 = new EnumC1855Rv1("Horizontal", 1);
        P = enumC1855Rv2;
        Q = new EnumC1855Rv1[]{enumC1855Rv1, enumC1855Rv2};
    }

    public static EnumC1855Rv1 valueOf(String str) {
        return (EnumC1855Rv1) Enum.valueOf(EnumC1855Rv1.class, str);
    }

    public static EnumC1855Rv1[] values() {
        return (EnumC1855Rv1[]) Q.clone();
    }
}
