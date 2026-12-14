package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: wd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8768wd1 {
    public static final EnumC8768wd1 O;
    public static final EnumC8768wd1 P;
    public static final EnumC8768wd1 Q;
    public static final EnumC8768wd1 R;
    public static final EnumC8768wd1 S;
    public static final EnumC8768wd1 T;
    public static final /* synthetic */ EnumC8768wd1[] U;

    static {
        EnumC8768wd1 enumC8768wd1 = new EnumC8768wd1("IMAGE", 0);
        O = enumC8768wd1;
        EnumC8768wd1 enumC8768wd2 = new EnumC8768wd1("VIDEO", 1);
        P = enumC8768wd2;
        EnumC8768wd1 enumC8768wd3 = new EnumC8768wd1("AUDIO", 2);
        Q = enumC8768wd3;
        EnumC8768wd1 enumC8768wd4 = new EnumC8768wd1("DOCUMENT", 3);
        R = enumC8768wd4;
        EnumC8768wd1 enumC8768wd5 = new EnumC8768wd1("ARCHIVE", 4);
        S = enumC8768wd5;
        EnumC8768wd1 enumC8768wd6 = new EnumC8768wd1("ANY", 5);
        T = enumC8768wd6;
        U = new EnumC8768wd1[]{enumC8768wd1, enumC8768wd2, enumC8768wd3, enumC8768wd4, enumC8768wd5, enumC8768wd6};
    }

    public static EnumC8768wd1 valueOf(String str) {
        return (EnumC8768wd1) Enum.valueOf(EnumC8768wd1.class, str);
    }

    public static EnumC8768wd1[] values() {
        return (EnumC8768wd1[]) U.clone();
    }
}
