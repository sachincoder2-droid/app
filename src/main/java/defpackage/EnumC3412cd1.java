package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: cd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3412cd1 {
    public static final EnumC3412cd1 O;
    public static final EnumC3412cd1 P;
    public static final EnumC3412cd1 Q;
    public static final EnumC3412cd1 R;
    public static final EnumC3412cd1 S;
    public static final EnumC3412cd1 T;
    public static final /* synthetic */ EnumC3412cd1[] U;

    static {
        EnumC3412cd1 enumC3412cd1 = new EnumC3412cd1("PLAY", 0);
        O = enumC3412cd1;
        EnumC3412cd1 enumC3412cd2 = new EnumC3412cd1("PAUSE", 1);
        P = enumC3412cd2;
        EnumC3412cd1 enumC3412cd3 = new EnumC3412cd1("TOGGLE", 2);
        Q = enumC3412cd3;
        EnumC3412cd1 enumC3412cd4 = new EnumC3412cd1("NEXT", 3);
        R = enumC3412cd4;
        EnumC3412cd1 enumC3412cd5 = new EnumC3412cd1("PREVIOUS", 4);
        S = enumC3412cd5;
        EnumC3412cd1 enumC3412cd6 = new EnumC3412cd1("STOP", 5);
        T = enumC3412cd6;
        U = new EnumC3412cd1[]{enumC3412cd1, enumC3412cd2, enumC3412cd3, enumC3412cd4, enumC3412cd5, enumC3412cd6};
    }

    public static EnumC3412cd1 valueOf(String str) {
        return (EnumC3412cd1) Enum.valueOf(EnumC3412cd1.class, str);
    }

    public static EnumC3412cd1[] values() {
        return (EnumC3412cd1[]) U.clone();
    }
}
