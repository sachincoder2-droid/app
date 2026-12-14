package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: v3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8344v3 {
    public static final EnumC8344v3 O;
    public static final EnumC8344v3 P;
    public static final EnumC8344v3 Q;
    public static final EnumC8344v3 R;
    public static final EnumC8344v3 S;
    public static final /* synthetic */ EnumC8344v3[] T;

    static {
        EnumC8344v3 enumC8344v3 = new EnumC8344v3("TERMS", 0);
        O = enumC8344v3;
        EnumC8344v3 enumC8344v4 = new EnumC8344v3("AGE", 1);
        P = enumC8344v4;
        EnumC8344v3 enumC8344v5 = new EnumC8344v3("RATED_INFO", 2);
        Q = enumC8344v5;
        EnumC8344v3 enumC8344v6 = new EnumC8344v3("RATED_CONFIRM", 3);
        R = enumC8344v6;
        EnumC8344v3 enumC8344v7 = new EnumC8344v3("BLOCKED", 4);
        S = enumC8344v7;
        T = new EnumC8344v3[]{enumC8344v3, enumC8344v4, enumC8344v5, enumC8344v6, enumC8344v7};
    }

    public static EnumC8344v3 valueOf(String str) {
        return (EnumC8344v3) Enum.valueOf(EnumC8344v3.class, str);
    }

    public static EnumC8344v3[] values() {
        return (EnumC8344v3[]) T.clone();
    }
}
