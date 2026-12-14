package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qE2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7059qE2 {
    public static final EnumC7059qE2 O;
    public static final EnumC7059qE2 P;
    public static final EnumC7059qE2 Q;
    public static final EnumC7059qE2 R;
    public static final /* synthetic */ EnumC7059qE2[] S;

    static {
        EnumC7059qE2 enumC7059qE2 = new EnumC7059qE2("SPENT", 0);
        O = enumC7059qE2;
        EnumC7059qE2 enumC7059qE3 = new EnumC7059qE2("REFUSED", 1);
        P = enumC7059qE3;
        EnumC7059qE2 enumC7059qE4 = new EnumC7059qE2("DROPPED", 2);
        Q = enumC7059qE4;
        EnumC7059qE2 enumC7059qE5 = new EnumC7059qE2("UNREACHABLE", 3);
        R = enumC7059qE5;
        S = new EnumC7059qE2[]{enumC7059qE2, enumC7059qE3, enumC7059qE4, enumC7059qE5};
    }

    public static EnumC7059qE2 valueOf(String str) {
        return (EnumC7059qE2) Enum.valueOf(EnumC7059qE2.class, str);
    }

    public static EnumC7059qE2[] values() {
        return (EnumC7059qE2[]) S.clone();
    }
}
