package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ni1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6382ni1 {
    public static final EnumC6382ni1 O;
    public static final EnumC6382ni1 P;
    public static final EnumC6382ni1 Q;
    public static final EnumC6382ni1 R;
    public static final /* synthetic */ EnumC6382ni1[] S;

    static {
        EnumC6382ni1 enumC6382ni1 = new EnumC6382ni1("LOVING", 0);
        O = enumC6382ni1;
        EnumC6382ni1 enumC6382ni2 = new EnumC6382ni1("HAPPY", 1);
        P = enumC6382ni2;
        EnumC6382ni1 enumC6382ni3 = new EnumC6382ni1("ANGRY", 2);
        Q = enumC6382ni3;
        EnumC6382ni1 enumC6382ni4 = new EnumC6382ni1("SULKY", 3);
        R = enumC6382ni4;
        S = new EnumC6382ni1[]{enumC6382ni1, enumC6382ni2, enumC6382ni3, enumC6382ni4};
    }

    public static EnumC6382ni1 valueOf(String str) {
        return (EnumC6382ni1) Enum.valueOf(EnumC6382ni1.class, str);
    }

    public static EnumC6382ni1[] values() {
        return (EnumC6382ni1[]) S.clone();
    }
}
