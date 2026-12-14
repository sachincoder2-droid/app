package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 CV1[], still in use, count: 1, list:
  (r0v1 CV1[]) from 0x0054: CONSTRUCTOR (r0v1 CV1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class CV1 {
    Q("maya", "Maya"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("friday", "Friday"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("jarvis", "Jarvis"),
    /* JADX INFO: Fake field, exist only in values array */
    EF3("venom", "Venom"),
    /* JADX INFO: Fake field, exist only in values array */
    EF4("ultron", "Ultron"),
    R("", "");

    public static final /* synthetic */ C5954m70 T;
    public final String O;
    public final String P;

    static {
        T = new C5954m70(cv1Arr);
    }

    public CV1(String str, String str2) {
        super(str, i);
        this.O = str;
        this.P = str2;
    }

    public static CV1 valueOf(String str) {
        return (CV1) Enum.valueOf(CV1.class, str);
    }

    public static CV1[] values() {
        return (CV1[]) S.clone();
    }
}
