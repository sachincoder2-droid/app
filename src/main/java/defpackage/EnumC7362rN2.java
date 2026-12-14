package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: rN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7362rN2 {
    public static final EnumC7362rN2 O;
    public static final EnumC7362rN2 P;
    public static final EnumC7362rN2 Q;
    public static final EnumC7362rN2 R;
    public static final EnumC7362rN2 S;
    public static final EnumC7362rN2 T;
    public static final /* synthetic */ EnumC7362rN2[] U;

    static {
        EnumC7362rN2 enumC7362rN2 = new EnumC7362rN2("CREATED", 0);
        O = enumC7362rN2;
        EnumC7362rN2 enumC7362rN3 = new EnumC7362rN2("ADDED", 1);
        P = enumC7362rN3;
        EnumC7362rN2 enumC7362rN4 = new EnumC7362rN2("JOINED", 2);
        Q = enumC7362rN4;
        EnumC7362rN2 enumC7362rN5 = new EnumC7362rN2("TWIN", 3);
        R = enumC7362rN5;
        EnumC7362rN2 enumC7362rN6 = new EnumC7362rN2("MISMATCH", 4);
        S = enumC7362rN6;
        EnumC7362rN2 enumC7362rN7 = new EnumC7362rN2("EMPTY", 5);
        T = enumC7362rN7;
        U = new EnumC7362rN2[]{enumC7362rN2, enumC7362rN3, enumC7362rN4, enumC7362rN5, enumC7362rN6, enumC7362rN7};
    }

    public static EnumC7362rN2 valueOf(String str) {
        return (EnumC7362rN2) Enum.valueOf(EnumC7362rN2.class, str);
    }

    public static EnumC7362rN2[] values() {
        return (EnumC7362rN2[]) U.clone();
    }
}
