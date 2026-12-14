package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 NK0[], still in use, count: 1, list:
  (r0v1 NK0[]) from 0x005d: CONSTRUCTOR (r0v1 NK0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class NK0 {
    R("new", "New"),
    S("contacted", "Contacted"),
    T("qualified", "Qualified"),
    U("proposal", "Proposal"),
    V("won", "Won"),
    W("lost", "Lost");

    public static final GD0 Q = new GD0(1);
    public static final /* synthetic */ C5954m70 Y;
    public final String O;
    public final String P;

    static {
        Y = new C5954m70(new NK0[]{r0, r1, r2, r3, r4, r5});
    }

    public NK0(String str, String str2) {
        super(str, i);
        this.O = str;
        this.P = str2;
    }

    public static NK0 valueOf(String str) {
        return (NK0) Enum.valueOf(NK0.class, str);
    }

    public static NK0[] values() {
        return (NK0[]) X.clone();
    }

    public final boolean a() {
        return this == V || this == W;
    }
}
