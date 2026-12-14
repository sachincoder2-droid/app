package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: cj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3441cj0 {
    public static final EnumC3441cj0 O;
    public static final EnumC3441cj0 P;
    public static final EnumC3441cj0 Q;
    public static final EnumC3441cj0 R;
    public static final EnumC3441cj0 S;
    public static final /* synthetic */ EnumC3441cj0[] T;

    static {
        EnumC3441cj0 enumC3441cj0 = new EnumC3441cj0("NO_PERMISSION", 0);
        O = enumC3441cj0;
        EnumC3441cj0 enumC3441cj1 = new EnumC3441cj0("NO_MODEL", 1);
        P = enumC3441cj1;
        EnumC3441cj0 enumC3441cj2 = new EnumC3441cj0("NO_FACES_SAVED", 2);
        Q = enumC3441cj2;
        EnumC3441cj0 enumC3441cj3 = new EnumC3441cj0("LOW_BATTERY", 3);
        R = enumC3441cj3;
        EnumC3441cj0 enumC3441cj4 = new EnumC3441cj0("CANCELLED", 4);
        S = enumC3441cj4;
        T = new EnumC3441cj0[]{enumC3441cj0, enumC3441cj1, enumC3441cj2, enumC3441cj3, enumC3441cj4};
    }

    public static EnumC3441cj0 valueOf(String str) {
        return (EnumC3441cj0) Enum.valueOf(EnumC3441cj0.class, str);
    }

    public static EnumC3441cj0[] values() {
        return (EnumC3441cj0[]) T.clone();
    }
}
