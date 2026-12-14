package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: wA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8650wA2 {
    public static final EnumC8650wA2 O;
    public static final EnumC8650wA2 P;
    public static final EnumC8650wA2 Q;
    public static final EnumC8650wA2 R;
    public static final /* synthetic */ EnumC8650wA2[] S;

    static {
        EnumC8650wA2 enumC8650wA2 = new EnumC8650wA2("StartInput", 0);
        O = enumC8650wA2;
        EnumC8650wA2 enumC8650wA3 = new EnumC8650wA2("StopInput", 1);
        P = enumC8650wA3;
        EnumC8650wA2 enumC8650wA4 = new EnumC8650wA2("ShowKeyboard", 2);
        Q = enumC8650wA4;
        EnumC8650wA2 enumC8650wA5 = new EnumC8650wA2("HideKeyboard", 3);
        R = enumC8650wA5;
        S = new EnumC8650wA2[]{enumC8650wA2, enumC8650wA3, enumC8650wA4, enumC8650wA5};
    }

    public static EnumC8650wA2 valueOf(String str) {
        return (EnumC8650wA2) Enum.valueOf(EnumC8650wA2.class, str);
    }

    public static EnumC8650wA2[] values() {
        return (EnumC8650wA2[]) S.clone();
    }
}
