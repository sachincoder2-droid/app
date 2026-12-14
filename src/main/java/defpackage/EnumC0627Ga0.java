package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 Ga0[], still in use, count: 1, list:
  (r0v2 Ga0[]) from 0x0037: CONSTRUCTOR (r0v2 Ga0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: Ga0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0627Ga0 {
    R("EVERY_TIME", "every"),
    S("ONE_MIN", "1m"),
    T("FIVE_MIN", "5m");

    public static final C7191qj1 Q = new C7191qj1(27);
    public static final /* synthetic */ C5954m70 V;
    public final String O;
    public final long P;

    static {
        V = new C5954m70(new EnumC0627Ga0[]{r6, r0, r1});
    }

    public EnumC0627Ga0(String str, String str2) {
        super(str, i);
        this.O = str2;
        this.P = j;
    }

    public static EnumC0627Ga0 valueOf(String str) {
        return (EnumC0627Ga0) Enum.valueOf(EnumC0627Ga0.class, str);
    }

    public static EnumC0627Ga0[] values() {
        return (EnumC0627Ga0[]) U.clone();
    }
}
