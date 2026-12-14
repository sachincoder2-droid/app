package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Fx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0616Fx1 {
    public static final EnumC0616Fx1 O;
    public static final EnumC0616Fx1 P;
    public static final EnumC0616Fx1 Q;
    public static final EnumC0616Fx1 R;
    public static final EnumC0616Fx1 S;
    public static final /* synthetic */ EnumC0616Fx1[] T;

    static {
        EnumC0616Fx1 enumC0616Fx1 = new EnumC0616Fx1("READY", 0);
        O = enumC0616Fx1;
        EnumC0616Fx1 enumC0616Fx2 = new EnumC0616Fx1("NOT_INCLUDED", 1);
        P = enumC0616Fx2;
        EnumC0616Fx1 enumC0616Fx3 = new EnumC0616Fx1("REFUSED", 2);
        Q = enumC0616Fx3;
        EnumC0616Fx1 enumC0616Fx4 = new EnumC0616Fx1("UNREACHABLE", 3);
        R = enumC0616Fx4;
        EnumC0616Fx1 enumC0616Fx5 = new EnumC0616Fx1("NOT_ASKED", 4);
        S = enumC0616Fx5;
        T = new EnumC0616Fx1[]{enumC0616Fx1, enumC0616Fx2, enumC0616Fx3, enumC0616Fx4, enumC0616Fx5};
    }

    public static EnumC0616Fx1 valueOf(String str) {
        return (EnumC0616Fx1) Enum.valueOf(EnumC0616Fx1.class, str);
    }

    public static EnumC0616Fx1[] values() {
        return (EnumC0616Fx1[]) T.clone();
    }
}
