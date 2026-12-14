package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'R' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: Yn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2550Yn0 {
    public static final EnumC2550Yn0 R;
    public static final EnumC2550Yn0 S;
    public static final EnumC2550Yn0 T;
    public static final EnumC2550Yn0 U;
    public static final EnumC2550Yn0 V;
    public static final /* synthetic */ EnumC2550Yn0[] W;
    public final float O;
    public final float P;
    public final ZA2 Q;

    static {
        float f = AbstractC0039Aj0.a;
        float f2 = AbstractC0039Aj0.g;
        float f3 = AbstractC0039Aj0.h;
        ZA2 za2 = AbstractC0143Bj0.a;
        EnumC2550Yn0 enumC2550Yn0 = new EnumC2550Yn0("TOP", 0, f2, f3, AbstractC0143Bj0.m);
        R = enumC2550Yn0;
        EnumC2550Yn0 enumC2550Yn1 = new EnumC2550Yn0("CHAT", 1, AbstractC0039Aj0.G0, AbstractC0039Aj0.H0, AbstractC0143Bj0.q);
        S = enumC2550Yn1;
        EnumC2550Yn0 enumC2550Yn2 = new EnumC2550Yn0("FRIEND", 2, AbstractC0039Aj0.T, AbstractC0039Aj0.U, AbstractC0143Bj0.j);
        T = enumC2550Yn2;
        EnumC2550Yn0 enumC2550Yn3 = new EnumC2550Yn0("RADAR", 3, AbstractC0039Aj0.g0, AbstractC0039Aj0.h0, AbstractC0143Bj0.d);
        U = enumC2550Yn3;
        EnumC2550Yn0 enumC2550Yn4 = new EnumC2550Yn0("VERSUS", 4, AbstractC0039Aj0.s0, AbstractC0039Aj0.t0, AbstractC0143Bj0.c);
        V = enumC2550Yn4;
        W = new EnumC2550Yn0[]{enumC2550Yn0, enumC2550Yn1, enumC2550Yn2, enumC2550Yn3, enumC2550Yn4};
    }

    public EnumC2550Yn0(String str, int i, float f, float f2, ZA2 za2) {
        super(str, i);
        this.O = f;
        this.P = f2;
        this.Q = za2;
    }

    public static EnumC2550Yn0 valueOf(String str) {
        return (EnumC2550Yn0) Enum.valueOf(EnumC2550Yn0.class, str);
    }

    public static EnumC2550Yn0[] values() {
        return (EnumC2550Yn0[]) W.clone();
    }
}
