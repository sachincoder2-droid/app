package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: mQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6035mQ2 {
    public static final EnumC6035mQ2 O;
    public static final /* synthetic */ EnumC6035mQ2[] P;

    static {
        EnumC6035mQ2 enumC6035mQ2 = new EnumC6035mQ2("FULL", 0);
        O = enumC6035mQ2;
        P = new EnumC6035mQ2[]{enumC6035mQ2, new EnumC6035mQ2("ONESHOT", 1)};
    }

    public static EnumC6035mQ2 valueOf(String str) {
        return (EnumC6035mQ2) Enum.valueOf(EnumC6035mQ2.class, str);
    }

    public static EnumC6035mQ2[] values() {
        return (EnumC6035mQ2[]) P.clone();
    }
}
