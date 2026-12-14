package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3093bR0 {
    public static final EnumC3093bR0 O;
    public static final EnumC3093bR0 P;
    public static final EnumC3093bR0 Q;
    public static final /* synthetic */ EnumC3093bR0[] R;

    static {
        EnumC3093bR0 enumC3093bR0 = new EnumC3093bR0("OPEN", 0);
        O = enumC3093bR0;
        EnumC3093bR0 enumC3093bR1 = new EnumC3093bR0("PRIVATE", 1);
        P = enumC3093bR1;
        EnumC3093bR0 enumC3093bR2 = new EnumC3093bR0("PRIVATE_UI", 2);
        Q = enumC3093bR2;
        R = new EnumC3093bR0[]{enumC3093bR0, enumC3093bR1, enumC3093bR2};
    }

    public static EnumC3093bR0 valueOf(String str) {
        return (EnumC3093bR0) Enum.valueOf(EnumC3093bR0.class, str);
    }

    public static EnumC3093bR0[] values() {
        return (EnumC3093bR0[]) R.clone();
    }
}
