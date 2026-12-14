package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ZR0[], still in use, count: 1, list:
  (r0v1 ZR0[]) from 0x0041: CONSTRUCTOR (r0v1 ZR0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class ZR0 {
    RED('R', "red"),
    GREEN('G', "green"),
    YELLOW('Y', "yellow"),
    BLUE('B', "blue");

    public static final C7781sx0 Q = new C7781sx0();
    public static final /* synthetic */ C5954m70 W;
    public final char O;
    public final String P;

    static {
        W = new C5954m70(new ZR0[]{r0, r1, r2, r3});
    }

    public ZR0(char c, String str) {
        super(str, i);
        this.O = c;
        this.P = str;
    }

    public static ZR0 valueOf(String str) {
        return (ZR0) Enum.valueOf(ZR0.class, str);
    }

    public static ZR0[] values() {
        return (ZR0[]) V.clone();
    }
}
