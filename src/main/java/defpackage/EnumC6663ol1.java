package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ol1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6663ol1 {
    public static final EnumC6663ol1 O;
    public static final EnumC6663ol1 P;
    public static final EnumC6663ol1 Q;
    public static final EnumC6663ol1 R;
    public static final /* synthetic */ EnumC6663ol1[] S;

    static {
        EnumC6663ol1 enumC6663ol1 = new EnumC6663ol1("OFF", 0);
        O = enumC6663ol1;
        EnumC6663ol1 enumC6663ol2 = new EnumC6663ol1("OPEN", 1);
        P = enumC6663ol2;
        EnumC6663ol1 enumC6663ol3 = new EnumC6663ol1("ENGAGED", 2);
        Q = enumC6663ol3;
        EnumC6663ol1 enumC6663ol4 = new EnumC6663ol1("WAITING", 3);
        R = enumC6663ol4;
        S = new EnumC6663ol1[]{enumC6663ol1, enumC6663ol2, enumC6663ol3, enumC6663ol4};
    }

    public static EnumC6663ol1 valueOf(String str) {
        return (EnumC6663ol1) Enum.valueOf(EnumC6663ol1.class, str);
    }

    public static EnumC6663ol1[] values() {
        return (EnumC6663ol1[]) S.clone();
    }
}
