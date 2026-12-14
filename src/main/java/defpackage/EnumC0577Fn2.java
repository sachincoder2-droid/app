package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Fn2[], still in use, count: 1, list:
  (r0v1 Fn2[]) from 0x0028: CONSTRUCTOR (r0v1 Fn2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: Fn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0577Fn2 {
    BEST_FIRST("failover"),
    /* JADX INFO: Fake field, exist only in values array */
    RANKED("ranked"),
    /* JADX INFO: Fake field, exist only in values array */
    PARALLEL("parallel");

    public static final C6718oz0 P = new C6718oz0();
    public static final EnumC0577Fn2 Q = new EnumC0577Fn2("ranked");
    public static final /* synthetic */ C5954m70 T;
    public final String O;

    static {
        T = new C5954m70(new EnumC0577Fn2[]{r0, r1, new EnumC0577Fn2("parallel")});
    }

    public EnumC0577Fn2(String str) {
        super(str, i);
        this.O = str;
    }

    public static EnumC0577Fn2 valueOf(String str) {
        return (EnumC0577Fn2) Enum.valueOf(EnumC0577Fn2.class, str);
    }

    public static EnumC0577Fn2[] values() {
        return (EnumC0577Fn2[]) S.clone();
    }
}
