package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Id0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0847Id0 {
    public static final EnumC0847Id0 O;
    public static final EnumC0847Id0 P;
    public static final EnumC0847Id0 Q;
    public static final EnumC0847Id0 R;
    public static final EnumC0847Id0 S;
    public static final /* synthetic */ EnumC0847Id0[] T;

    static {
        EnumC0847Id0 enumC0847Id0 = new EnumC0847Id0("SUCCESS", 0);
        O = enumC0847Id0;
        EnumC0847Id0 enumC0847Id1 = new EnumC0847Id0("CANCELLED", 1);
        P = enumC0847Id1;
        EnumC0847Id0 enumC0847Id2 = new EnumC0847Id0("LOCKOUT", 2);
        Q = enumC0847Id2;
        EnumC0847Id0 enumC0847Id3 = new EnumC0847Id0("INVALIDATED", 3);
        R = enumC0847Id3;
        EnumC0847Id0 enumC0847Id4 = new EnumC0847Id0("UNAVAILABLE", 4);
        S = enumC0847Id4;
        T = new EnumC0847Id0[]{enumC0847Id0, enumC0847Id1, enumC0847Id2, enumC0847Id3, enumC0847Id4};
    }

    public static EnumC0847Id0 valueOf(String str) {
        return (EnumC0847Id0) Enum.valueOf(EnumC0847Id0.class, str);
    }

    public static EnumC0847Id0[] values() {
        return (EnumC0847Id0[]) T.clone();
    }
}
