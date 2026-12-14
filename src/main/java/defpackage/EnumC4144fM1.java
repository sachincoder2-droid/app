package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: fM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4144fM1 {
    public static final EnumC4144fM1 O;
    public static final EnumC4144fM1 P;
    public static final EnumC4144fM1 Q;
    public static final EnumC4144fM1 R;
    public static final EnumC4144fM1 S;
    public static final EnumC4144fM1 T;
    public static final /* synthetic */ EnumC4144fM1[] U;

    static {
        EnumC4144fM1 enumC4144fM1 = new EnumC4144fM1("IDLE", 0);
        O = enumC4144fM1;
        EnumC4144fM1 enumC4144fM2 = new EnumC4144fM1("ASKED", 1);
        P = enumC4144fM2;
        EnumC4144fM1 enumC4144fM3 = new EnumC4144fM1("SHOWN", 2);
        Q = enumC4144fM3;
        EnumC4144fM1 enumC4144fM4 = new EnumC4144fM1("GRANTED", 3);
        R = enumC4144fM4;
        EnumC4144fM1 enumC4144fM5 = new EnumC4144fM1("DENIED", 4);
        S = enumC4144fM5;
        EnumC4144fM1 enumC4144fM6 = new EnumC4144fM1("NOT_SHOWN", 5);
        T = enumC4144fM6;
        U = new EnumC4144fM1[]{enumC4144fM1, enumC4144fM2, enumC4144fM3, enumC4144fM4, enumC4144fM5, enumC4144fM6};
    }

    public static EnumC4144fM1 valueOf(String str) {
        return (EnumC4144fM1) Enum.valueOf(EnumC4144fM1.class, str);
    }

    public static EnumC4144fM1[] values() {
        return (EnumC4144fM1[]) U.clone();
    }
}
