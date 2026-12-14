package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Jj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0977Jj2 {
    public static final EnumC0977Jj2 O;
    public static final EnumC0977Jj2 P;
    public static final EnumC0977Jj2 Q;
    public static final EnumC0977Jj2 R;
    public static final /* synthetic */ EnumC0977Jj2[] S;

    static {
        EnumC0977Jj2 enumC0977Jj2 = new EnumC0977Jj2("ON", 0);
        O = enumC0977Jj2;
        EnumC0977Jj2 enumC0977Jj3 = new EnumC0977Jj2("OFF", 1);
        P = enumC0977Jj3;
        EnumC0977Jj2 enumC0977Jj4 = new EnumC0977Jj2("UNKNOWN", 2);
        Q = enumC0977Jj4;
        EnumC0977Jj2 enumC0977Jj5 = new EnumC0977Jj2("NOT_SPEAKER", 3);
        R = enumC0977Jj5;
        S = new EnumC0977Jj2[]{enumC0977Jj2, enumC0977Jj3, enumC0977Jj4, enumC0977Jj5};
    }

    public static EnumC0977Jj2 valueOf(String str) {
        return (EnumC0977Jj2) Enum.valueOf(EnumC0977Jj2.class, str);
    }

    public static EnumC0977Jj2[] values() {
        return (EnumC0977Jj2[]) S.clone();
    }
}
