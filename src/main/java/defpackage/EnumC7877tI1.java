package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: tI1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7877tI1 {
    public static final EnumC7877tI1 O;
    public static final EnumC7877tI1 P;
    public static final EnumC7877tI1 Q;
    public static final EnumC7877tI1 R;
    public static final EnumC7877tI1 S;
    public static final EnumC7877tI1 T;
    public static final /* synthetic */ EnumC7877tI1[] U;

    static {
        EnumC7877tI1 enumC7877tI1 = new EnumC7877tI1("INSTALL", 0);
        O = enumC7877tI1;
        EnumC7877tI1 enumC7877tI2 = new EnumC7877tI1("UPDATE", 1);
        P = enumC7877tI2;
        EnumC7877tI1 enumC7877tI3 = new EnumC7877tI1("OPEN", 2);
        Q = enumC7877tI3;
        EnumC7877tI1 enumC7877tI4 = new EnumC7877tI1("UNINSTALL", 3);
        R = enumC7877tI4;
        EnumC7877tI1 enumC7877tI5 = new EnumC7877tI1("CANCEL", 4);
        S = enumC7877tI5;
        EnumC7877tI1 enumC7877tI6 = new EnumC7877tI1("PRICE", 5);
        T = enumC7877tI6;
        U = new EnumC7877tI1[]{enumC7877tI1, enumC7877tI2, enumC7877tI3, enumC7877tI4, enumC7877tI5, enumC7877tI6};
    }

    public static EnumC7877tI1 valueOf(String str) {
        return (EnumC7877tI1) Enum.valueOf(EnumC7877tI1.class, str);
    }

    public static EnumC7877tI1[] values() {
        return (EnumC7877tI1[]) U.clone();
    }
}
