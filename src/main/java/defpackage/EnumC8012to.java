package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: to, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8012to {
    public static final EnumC8012to O;
    public static final EnumC8012to P;
    public static final EnumC8012to Q;
    public static final EnumC8012to R;
    public static final /* synthetic */ EnumC8012to[] S;

    static {
        EnumC8012to enumC8012to = new EnumC8012to("NOT_APPLICABLE", 0);
        O = enumC8012to;
        EnumC8012to enumC8012to2 = new EnumC8012to("ALLOWED", 1);
        P = enumC8012to2;
        EnumC8012to enumC8012to3 = new EnumC8012to("DENIED", 2);
        Q = enumC8012to3;
        EnumC8012to enumC8012to4 = new EnumC8012to("UNKNOWN", 3);
        R = enumC8012to4;
        S = new EnumC8012to[]{enumC8012to, enumC8012to2, enumC8012to3, enumC8012to4};
    }

    public static EnumC8012to valueOf(String str) {
        return (EnumC8012to) Enum.valueOf(EnumC8012to.class, str);
    }

    public static EnumC8012to[] values() {
        return (EnumC8012to[]) S.clone();
    }
}
