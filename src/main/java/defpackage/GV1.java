package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 GV1[], still in use, count: 1, list:
  (r0v1 GV1[]) from 0x0044: CONSTRUCTOR (r0v1 GV1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class GV1 {
    /* JADX INFO: Fake field, exist only in values array */
    NEWS("news"),
    /* JADX INFO: Fake field, exist only in values array */
    QUESTION("question"),
    /* JADX INFO: Fake field, exist only in values array */
    REMINDER("reminder"),
    /* JADX INFO: Fake field, exist only in values array */
    JOB_DONE("job_done"),
    /* JADX INFO: Fake field, exist only in values array */
    CALL_BACK("call_back"),
    /* JADX INFO: Fake field, exist only in values array */
    CUSTOMER("customer");

    public static final /* synthetic */ C5954m70 Q;
    public final String O;

    static {
        Q = new C5954m70(gv1Arr);
    }

    public GV1(String str) {
        super(str, i);
        this.O = str;
    }

    public static GV1 valueOf(String str) {
        return (GV1) Enum.valueOf(GV1.class, str);
    }

    public static GV1[] values() {
        return (GV1[]) P.clone();
    }
}
