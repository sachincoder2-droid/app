package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7256qz2 {
    public static final EnumC7256qz2 O;
    public static final EnumC7256qz2 P;
    public static final EnumC7256qz2 Q;
    public static final EnumC7256qz2 R;
    public static final /* synthetic */ EnumC7256qz2[] S;

    static {
        EnumC7256qz2 enumC7256qz2 = new EnumC7256qz2("NONE", 0);
        O = enumC7256qz2;
        EnumC7256qz2 enumC7256qz3 = new EnumC7256qz2("OPEN", 1);
        P = enumC7256qz3;
        EnumC7256qz2 enumC7256qz4 = new EnumC7256qz2("REFUSED", 2);
        Q = enumC7256qz4;
        EnumC7256qz2 enumC7256qz5 = new EnumC7256qz2("UNKNOWN", 3);
        R = enumC7256qz5;
        S = new EnumC7256qz2[]{enumC7256qz2, enumC7256qz3, enumC7256qz4, enumC7256qz5};
    }

    public static EnumC7256qz2 valueOf(String str) {
        return (EnumC7256qz2) Enum.valueOf(EnumC7256qz2.class, str);
    }

    public static EnumC7256qz2[] values() {
        return (EnumC7256qz2[]) S.clone();
    }
}
