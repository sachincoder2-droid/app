package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: s30, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7541s30 {
    public static final EnumC7541s30 O;
    public static final EnumC7541s30 P;
    public static final EnumC7541s30 Q;
    public static final EnumC7541s30 R;
    public static final EnumC7541s30 S;
    public static final /* synthetic */ EnumC7541s30[] T;

    static {
        EnumC7541s30 enumC7541s30 = new EnumC7541s30("SENT", 0);
        O = enumC7541s30;
        EnumC7541s30 enumC7541s31 = new EnumC7541s30("NO_NUMBER", 1);
        P = enumC7541s31;
        EnumC7541s30 enumC7541s32 = new EnumC7541s30("NO_PERMISSION", 2);
        Q = enumC7541s32;
        EnumC7541s30 enumC7541s33 = new EnumC7541s30("COOLDOWN", 3);
        R = enumC7541s33;
        EnumC7541s30 enumC7541s34 = new EnumC7541s30("FAILED", 4);
        S = enumC7541s34;
        T = new EnumC7541s30[]{enumC7541s30, enumC7541s31, enumC7541s32, enumC7541s33, enumC7541s34};
    }

    public static EnumC7541s30 valueOf(String str) {
        return (EnumC7541s30) Enum.valueOf(EnumC7541s30.class, str);
    }

    public static EnumC7541s30[] values() {
        return (EnumC7541s30[]) T.clone();
    }
}
