package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: lk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5856lk2 {
    public static final EnumC5856lk2 O;
    public static final EnumC5856lk2 P;
    public static final EnumC5856lk2 Q;
    public static final EnumC5856lk2 R;
    public static final EnumC5856lk2 S;
    public static final /* synthetic */ EnumC5856lk2[] T;

    static {
        EnumC5856lk2 enumC5856lk2 = new EnumC5856lk2("NAMED", 0);
        O = enumC5856lk2;
        EnumC5856lk2 enumC5856lk3 = new EnumC5856lk2("CALL_WORDS", 1);
        P = enumC5856lk3;
        EnumC5856lk2 enumC5856lk4 = new EnumC5856lk2("OTHER_DEVICE", 2);
        Q = enumC5856lk4;
        EnumC5856lk2 enumC5856lk5 = new EnumC5856lk2("NOT_ASKED", 3);
        R = enumC5856lk5;
        EnumC5856lk2 enumC5856lk6 = new EnumC5856lk2("UNKNOWN", 4);
        S = enumC5856lk6;
        T = new EnumC5856lk2[]{enumC5856lk2, enumC5856lk3, enumC5856lk4, enumC5856lk5, enumC5856lk6};
    }

    public static EnumC5856lk2 valueOf(String str) {
        return (EnumC5856lk2) Enum.valueOf(EnumC5856lk2.class, str);
    }

    public static EnumC5856lk2[] values() {
        return (EnumC5856lk2[]) T.clone();
    }
}
