package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: kx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5638kx0 {
    public static final EnumC5638kx0 O;
    public static final EnumC5638kx0 P;
    public static final EnumC5638kx0 Q;
    public static final EnumC5638kx0 R;
    public static final /* synthetic */ EnumC5638kx0[] S;

    static {
        EnumC5638kx0 enumC5638kx0 = new EnumC5638kx0("REFUSED", 0);
        O = enumC5638kx0;
        EnumC5638kx0 enumC5638kx1 = new EnumC5638kx0("RATE_LIMITED", 1);
        P = enumC5638kx1;
        EnumC5638kx0 enumC5638kx2 = new EnumC5638kx0("NETWORK", 2);
        Q = enumC5638kx2;
        EnumC5638kx0 enumC5638kx3 = new EnumC5638kx0("OTHER", 3);
        R = enumC5638kx3;
        S = new EnumC5638kx0[]{enumC5638kx0, enumC5638kx1, enumC5638kx2, enumC5638kx3};
    }

    public static EnumC5638kx0 valueOf(String str) {
        return (EnumC5638kx0) Enum.valueOf(EnumC5638kx0.class, str);
    }

    public static EnumC5638kx0[] values() {
        return (EnumC5638kx0[]) S.clone();
    }
}
