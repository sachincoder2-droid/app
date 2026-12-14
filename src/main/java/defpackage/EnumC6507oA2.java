package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: oA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6507oA2 {
    public static final EnumC6507oA2 O;
    public static final /* synthetic */ EnumC6507oA2[] P;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC6507oA2 EF0;

    static {
        EnumC6507oA2 enumC6507oA2 = new EnumC6507oA2("Filled", 0);
        EnumC6507oA2 enumC6507oA3 = new EnumC6507oA2("Outlined", 1);
        O = enumC6507oA3;
        P = new EnumC6507oA2[]{enumC6507oA2, enumC6507oA3};
    }

    public static EnumC6507oA2 valueOf(String str) {
        return (EnumC6507oA2) Enum.valueOf(EnumC6507oA2.class, str);
    }

    public static EnumC6507oA2[] values() {
        return (EnumC6507oA2[]) P.clone();
    }
}
