package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ar1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0072Ar1 {
    public static final EnumC0072Ar1 O;
    public static final EnumC0072Ar1 P;
    public static final EnumC0072Ar1 Q;
    public static final EnumC0072Ar1 R;
    public static final EnumC0072Ar1 S;
    public static final /* synthetic */ EnumC0072Ar1[] T;

    static {
        EnumC0072Ar1 enumC0072Ar1 = new EnumC0072Ar1("NO", 0);
        O = enumC0072Ar1;
        EnumC0072Ar1 enumC0072Ar2 = new EnumC0072Ar1("NEVER_CHECKED", 1);
        P = enumC0072Ar2;
        EnumC0072Ar1 enumC0072Ar3 = new EnumC0072Ar1("OTHER_BUILD", 2);
        Q = enumC0072Ar3;
        EnumC0072Ar1 enumC0072Ar4 = new EnumC0072Ar1("EXPIRED", 3);
        R = enumC0072Ar4;
        EnumC0072Ar1 enumC0072Ar5 = new EnumC0072Ar1("DEBUG", 4);
        S = enumC0072Ar5;
        T = new EnumC0072Ar1[]{enumC0072Ar1, enumC0072Ar2, enumC0072Ar3, enumC0072Ar4, enumC0072Ar5};
    }

    public static EnumC0072Ar1 valueOf(String str) {
        return (EnumC0072Ar1) Enum.valueOf(EnumC0072Ar1.class, str);
    }

    public static EnumC0072Ar1[] values() {
        return (EnumC0072Ar1[]) T.clone();
    }
}
