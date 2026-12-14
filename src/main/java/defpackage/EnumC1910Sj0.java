package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Sj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1910Sj0 {
    public static final EnumC1910Sj0 O;
    public static final EnumC1910Sj0 P;
    public static final EnumC1910Sj0 Q;
    public static final EnumC1910Sj0 R;
    public static final /* synthetic */ EnumC1910Sj0[] S;

    static {
        EnumC1910Sj0 enumC1910Sj0 = new EnumC1910Sj0("DAY", 0);
        O = enumC1910Sj0;
        EnumC1910Sj0 enumC1910Sj1 = new EnumC1910Sj0("TOKEN", 1);
        P = enumC1910Sj1;
        EnumC1910Sj0 enumC1910Sj2 = new EnumC1910Sj0("MINUTE", 2);
        Q = enumC1910Sj2;
        EnumC1910Sj0 enumC1910Sj3 = new EnumC1910Sj0("UNKNOWN", 3);
        R = enumC1910Sj3;
        S = new EnumC1910Sj0[]{enumC1910Sj0, enumC1910Sj1, enumC1910Sj2, enumC1910Sj3};
    }

    public static EnumC1910Sj0 valueOf(String str) {
        return (EnumC1910Sj0) Enum.valueOf(EnumC1910Sj0.class, str);
    }

    public static EnumC1910Sj0[] values() {
        return (EnumC1910Sj0[]) S.clone();
    }
}
