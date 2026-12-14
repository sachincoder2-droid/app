package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: vK1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8421vK1 {
    public static final EnumC8421vK1 O;
    public static final EnumC8421vK1 P;
    public static final EnumC8421vK1 Q;
    public static final EnumC8421vK1 R;
    public static final EnumC8421vK1 S;
    public static final EnumC8421vK1 T;
    public static final /* synthetic */ EnumC8421vK1[] U;

    static {
        EnumC8421vK1 enumC8421vK1 = new EnumC8421vK1("CHECKING", 0);
        O = enumC8421vK1;
        EnumC8421vK1 enumC8421vK2 = new EnumC8421vK1("OK", 1);
        P = enumC8421vK2;
        EnumC8421vK1 enumC8421vK3 = new EnumC8421vK1("NO_PERMISSION", 2);
        Q = enumC8421vK3;
        EnumC8421vK1 enumC8421vK4 = new EnumC8421vK1("NO_OWNER", 3);
        R = enumC8421vK4;
        EnumC8421vK1 enumC8421vK5 = new EnumC8421vK1("NO_MODEL", 4);
        S = enumC8421vK5;
        EnumC8421vK1 enumC8421vK6 = new EnumC8421vK1("ENGINE_FAILED", 5);
        T = enumC8421vK6;
        U = new EnumC8421vK1[]{enumC8421vK1, enumC8421vK2, enumC8421vK3, enumC8421vK4, enumC8421vK5, enumC8421vK6};
    }

    public static EnumC8421vK1 valueOf(String str) {
        return (EnumC8421vK1) Enum.valueOf(EnumC8421vK1.class, str);
    }

    public static EnumC8421vK1[] values() {
        return (EnumC8421vK1[]) U.clone();
    }
}
