package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: tJ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7881tJ1 {
    public static final EnumC7881tJ1 O;
    public static final EnumC7881tJ1 P;
    public static final EnumC7881tJ1 Q;
    public static final /* synthetic */ EnumC7881tJ1[] R;

    static {
        EnumC7881tJ1 enumC7881tJ1 = new EnumC7881tJ1("Initial", 0);
        O = enumC7881tJ1;
        EnumC7881tJ1 enumC7881tJ2 = new EnumC7881tJ1("Main", 1);
        P = enumC7881tJ2;
        EnumC7881tJ1 enumC7881tJ3 = new EnumC7881tJ1("Final", 2);
        Q = enumC7881tJ3;
        R = new EnumC7881tJ1[]{enumC7881tJ1, enumC7881tJ2, enumC7881tJ3};
    }

    public static EnumC7881tJ1 valueOf(String str) {
        return (EnumC7881tJ1) Enum.valueOf(EnumC7881tJ1.class, str);
    }

    public static EnumC7881tJ1[] values() {
        return (EnumC7881tJ1[]) R.clone();
    }
}
