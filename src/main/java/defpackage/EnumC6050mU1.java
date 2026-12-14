package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: mU1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6050mU1 {
    public static final EnumC6050mU1 O;
    public static final EnumC6050mU1 P;
    public static final /* synthetic */ EnumC6050mU1[] Q;

    static {
        EnumC6050mU1 enumC6050mU1 = new EnumC6050mU1("Ltr", 0);
        O = enumC6050mU1;
        EnumC6050mU1 enumC6050mU2 = new EnumC6050mU1("Rtl", 1);
        P = enumC6050mU2;
        Q = new EnumC6050mU1[]{enumC6050mU1, enumC6050mU2};
    }

    public static EnumC6050mU1 valueOf(String str) {
        return (EnumC6050mU1) Enum.valueOf(EnumC6050mU1.class, str);
    }

    public static EnumC6050mU1[] values() {
        return (EnumC6050mU1[]) Q.clone();
    }
}
