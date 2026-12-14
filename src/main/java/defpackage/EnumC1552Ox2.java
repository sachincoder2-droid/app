package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ox2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1552Ox2 {
    public static final EnumC1552Ox2 O;
    public static final EnumC1552Ox2 P;
    public static final /* synthetic */ EnumC1552Ox2[] Q;

    static {
        EnumC1552Ox2 enumC1552Ox2 = new EnumC1552Ox2("API", 0);
        O = enumC1552Ox2;
        EnumC1552Ox2 enumC1552Ox3 = new EnumC1552Ox2("DIRECT", 1);
        P = enumC1552Ox3;
        Q = new EnumC1552Ox2[]{enumC1552Ox2, enumC1552Ox3};
    }

    public static EnumC1552Ox2 valueOf(String str) {
        return (EnumC1552Ox2) Enum.valueOf(EnumC1552Ox2.class, str);
    }

    public static EnumC1552Ox2[] values() {
        return (EnumC1552Ox2[]) Q.clone();
    }
}
