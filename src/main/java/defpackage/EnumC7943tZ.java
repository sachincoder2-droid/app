package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: tZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7943tZ {
    public static final EnumC7943tZ O;
    public static final EnumC7943tZ P;
    public static final EnumC7943tZ Q;
    public static final EnumC7943tZ R;
    public static final /* synthetic */ EnumC7943tZ[] S;

    static {
        EnumC7943tZ enumC7943tZ = new EnumC7943tZ("SUCCESS", 0);
        O = enumC7943tZ;
        EnumC7943tZ enumC7943tZ2 = new EnumC7943tZ("CANCELLED", 1);
        P = enumC7943tZ2;
        EnumC7943tZ enumC7943tZ3 = new EnumC7943tZ("FAILED", 2);
        Q = enumC7943tZ3;
        EnumC7943tZ enumC7943tZ4 = new EnumC7943tZ("UNAVAILABLE", 3);
        R = enumC7943tZ4;
        S = new EnumC7943tZ[]{enumC7943tZ, enumC7943tZ2, enumC7943tZ3, enumC7943tZ4};
    }

    public static EnumC7943tZ valueOf(String str) {
        return (EnumC7943tZ) Enum.valueOf(EnumC7943tZ.class, str);
    }

    public static EnumC7943tZ[] values() {
        return (EnumC7943tZ[]) S.clone();
    }
}
