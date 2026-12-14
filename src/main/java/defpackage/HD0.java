package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 HD0[], still in use, count: 1, list:
  (r0v1 HD0[]) from 0x006a: CONSTRUCTOR (r0v1 HD0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class HD0 {
    R("", false),
    S("ringing", false),
    T("not_reached", false),
    U("accepted", true),
    V("declined", true),
    W("expired", true),
    /* JADX INFO: Fake field, exist only in values array */
    EF9("cancelled", true),
    X("", true);

    public static final GD0 Q = new GD0(0);
    public static final /* synthetic */ C5954m70 Z;
    public final String O;
    public final boolean P;

    static {
        Z = new C5954m70(new HD0[]{r0, r1, r4, r6, r7, r8, r9, r10});
    }

    public HD0(String str, boolean z) {
        super(str, i);
        this.O = str;
        this.P = z;
    }

    public static HD0 valueOf(String str) {
        return (HD0) Enum.valueOf(HD0.class, str);
    }

    public static HD0[] values() {
        return (HD0[]) Y.clone();
    }
}
