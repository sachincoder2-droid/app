package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Iw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0925Iw2 {
    public static final EnumC0925Iw2 O;
    public static final EnumC0925Iw2 P;
    public static final EnumC0925Iw2 Q;
    public static final EnumC0925Iw2 R;
    public static final EnumC0925Iw2 S;
    public static final EnumC0925Iw2 T;
    public static final EnumC0925Iw2 U;
    public static final EnumC0925Iw2 V;
    public static final /* synthetic */ EnumC0925Iw2[] W;

    static {
        EnumC0925Iw2 enumC0925Iw2 = new EnumC0925Iw2("NONE", 0);
        O = enumC0925Iw2;
        EnumC0925Iw2 enumC0925Iw3 = new EnumC0925Iw2("SENDING", 1);
        P = enumC0925Iw3;
        EnumC0925Iw2 enumC0925Iw4 = new EnumC0925Iw2("SENT", 2);
        Q = enumC0925Iw4;
        EnumC0925Iw2 enumC0925Iw5 = new EnumC0925Iw2("FORCE_OFFERED", 3);
        R = enumC0925Iw5;
        EnumC0925Iw2 enumC0925Iw6 = new EnumC0925Iw2("FORCING", 4);
        S = enumC0925Iw6;
        EnumC0925Iw2 enumC0925Iw7 = new EnumC0925Iw2("FORCED", 5);
        T = enumC0925Iw7;
        EnumC0925Iw2 enumC0925Iw8 = new EnumC0925Iw2("NOT_FOUND", 6);
        U = enumC0925Iw8;
        EnumC0925Iw2 enumC0925Iw9 = new EnumC0925Iw2("FAILED", 7);
        V = enumC0925Iw9;
        W = new EnumC0925Iw2[]{enumC0925Iw2, enumC0925Iw3, enumC0925Iw4, enumC0925Iw5, enumC0925Iw6, enumC0925Iw7, enumC0925Iw8, enumC0925Iw9};
    }

    public static EnumC0925Iw2 valueOf(String str) {
        return (EnumC0925Iw2) Enum.valueOf(EnumC0925Iw2.class, str);
    }

    public static EnumC0925Iw2[] values() {
        return (EnumC0925Iw2[]) W.clone();
    }
}
