package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: cN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3344cN0 {
    public static final EnumC3344cN0 O;
    public static final EnumC3344cN0 P;
    public static final EnumC3344cN0 Q;
    public static final EnumC3344cN0 R;
    public static final EnumC3344cN0 S;
    public static final /* synthetic */ EnumC3344cN0[] T;

    static {
        EnumC3344cN0 enumC3344cN0 = new EnumC3344cN0("DESTROYED", 0);
        O = enumC3344cN0;
        EnumC3344cN0 enumC3344cN1 = new EnumC3344cN0("INITIALIZED", 1);
        P = enumC3344cN1;
        EnumC3344cN0 enumC3344cN2 = new EnumC3344cN0("CREATED", 2);
        Q = enumC3344cN2;
        EnumC3344cN0 enumC3344cN3 = new EnumC3344cN0("STARTED", 3);
        R = enumC3344cN3;
        EnumC3344cN0 enumC3344cN4 = new EnumC3344cN0("RESUMED", 4);
        S = enumC3344cN4;
        T = new EnumC3344cN0[]{enumC3344cN0, enumC3344cN1, enumC3344cN2, enumC3344cN3, enumC3344cN4};
    }

    public static EnumC3344cN0 valueOf(String str) {
        return (EnumC3344cN0) Enum.valueOf(EnumC3344cN0.class, str);
    }

    public static EnumC3344cN0[] values() {
        return (EnumC3344cN0[]) T.clone();
    }

    public final boolean a(EnumC3344cN0 enumC3344cN0) {
        return compareTo(enumC3344cN0) >= 0;
    }
}
