package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: aF2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2779aF2 {
    public static final EnumC2779aF2 O;
    public static final EnumC2779aF2 P;
    public static final EnumC2779aF2 Q;
    public static final /* synthetic */ EnumC2779aF2[] R;

    static {
        EnumC2779aF2 enumC2779aF2 = new EnumC2779aF2("ContinueTraversal", 0);
        O = enumC2779aF2;
        EnumC2779aF2 enumC2779aF3 = new EnumC2779aF2("SkipSubtreeAndContinueTraversal", 1);
        P = enumC2779aF3;
        EnumC2779aF2 enumC2779aF4 = new EnumC2779aF2("CancelTraversal", 2);
        Q = enumC2779aF4;
        R = new EnumC2779aF2[]{enumC2779aF2, enumC2779aF3, enumC2779aF4};
    }

    public static EnumC2779aF2 valueOf(String str) {
        return (EnumC2779aF2) Enum.valueOf(EnumC2779aF2.class, str);
    }

    public static EnumC2779aF2[] values() {
        return (EnumC2779aF2[]) R.clone();
    }
}
