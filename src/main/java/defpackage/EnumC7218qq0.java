package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7218qq0 {
    public static final EnumC7218qq0 O;
    public static final EnumC7218qq0 P;
    public static final EnumC7218qq0 Q;
    public static final EnumC7218qq0 R;
    public static final EnumC7218qq0 S;
    public static final /* synthetic */ EnumC7218qq0[] T;

    static {
        EnumC7218qq0 enumC7218qq0 = new EnumC7218qq0("BEFORE", 0);
        O = enumC7218qq0;
        EnumC7218qq0 enumC7218qq1 = new EnumC7218qq0("DURING", 1);
        P = enumC7218qq1;
        EnumC7218qq0 enumC7218qq2 = new EnumC7218qq0("AFTER", 2);
        Q = enumC7218qq2;
        EnumC7218qq0 enumC7218qq3 = new EnumC7218qq0("ONLY", 3);
        R = enumC7218qq3;
        EnumC7218qq0 enumC7218qq4 = new EnumC7218qq0("OVER_HER", 4);
        S = enumC7218qq4;
        T = new EnumC7218qq0[]{enumC7218qq0, enumC7218qq1, enumC7218qq2, enumC7218qq3, enumC7218qq4};
    }

    public static EnumC7218qq0 valueOf(String str) {
        return (EnumC7218qq0) Enum.valueOf(EnumC7218qq0.class, str);
    }

    public static EnumC7218qq0[] values() {
        return (EnumC7218qq0[]) T.clone();
    }
}
