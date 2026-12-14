package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: xk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9071xk2 {
    public static final EnumC9071xk2 O;
    public static final EnumC9071xk2 P;
    public static final /* synthetic */ EnumC9071xk2[] Q;

    static {
        EnumC9071xk2 enumC9071xk2 = new EnumC9071xk2("CLOCK", 0);
        O = enumC9071xk2;
        EnumC9071xk2 enumC9071xk3 = new EnumC9071xk2("AFTER", 1);
        P = enumC9071xk3;
        Q = new EnumC9071xk2[]{enumC9071xk2, enumC9071xk3};
    }

    public static EnumC9071xk2 valueOf(String str) {
        return (EnumC9071xk2) Enum.valueOf(EnumC9071xk2.class, str);
    }

    public static EnumC9071xk2[] values() {
        return (EnumC9071xk2[]) Q.clone();
    }
}
