package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Fg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0548Fg1 {
    public static final EnumC0548Fg1 O;
    public static final EnumC0548Fg1 P;
    public static final EnumC0548Fg1 Q;
    public static final EnumC0548Fg1 R;
    public static final EnumC0548Fg1 S;
    public static final /* synthetic */ EnumC0548Fg1[] T;

    static {
        EnumC0548Fg1 enumC0548Fg1 = new EnumC0548Fg1("NONE", 0);
        O = enumC0548Fg1;
        EnumC0548Fg1 enumC0548Fg2 = new EnumC0548Fg1("AGE_STATED", 1);
        P = enumC0548Fg2;
        EnumC0548Fg1 enumC0548Fg3 = new EnumC0548Fg1("SCHOOL_SELF", 2);
        Q = enumC0548Fg3;
        EnumC0548Fg1 enumC0548Fg4 = new EnumC0548Fg1("SCHOOL_HINT", 3);
        R = enumC0548Fg4;
        EnumC0548Fg1 enumC0548Fg5 = new EnumC0548Fg1("MINOR_SEXUALISED", 4);
        S = enumC0548Fg5;
        T = new EnumC0548Fg1[]{enumC0548Fg1, enumC0548Fg2, enumC0548Fg3, enumC0548Fg4, enumC0548Fg5};
    }

    public static EnumC0548Fg1 valueOf(String str) {
        return (EnumC0548Fg1) Enum.valueOf(EnumC0548Fg1.class, str);
    }

    public static EnumC0548Fg1[] values() {
        return (EnumC0548Fg1[]) T.clone();
    }
}
