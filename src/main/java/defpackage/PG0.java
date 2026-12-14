package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 PG0[], still in use, count: 1, list:
  (r0v1 PG0[]) from 0x0044: CONSTRUCTOR (r0v1 PG0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class PG0 {
    BUY("Hire / buy - service page aur ads ke liye"),
    LOCAL("Local - Google Business Profile aur city pages ke liye"),
    LEARN("Sawaal / how-to - blog, reels aur FAQ ke liye"),
    COMPARE("Compare / review - comparison aur testimonial content ke liye"),
    OTHER("Related");

    public static final /* synthetic */ C5954m70 V;
    public final String O;

    static {
        V = new C5954m70(pg0Arr);
    }

    public PG0(String str) {
        super(str, i);
        this.O = str;
    }

    public static PG0 valueOf(String str) {
        return (PG0) Enum.valueOf(PG0.class, str);
    }

    public static PG0[] values() {
        return (PG0[]) U.clone();
    }
}
