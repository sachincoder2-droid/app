package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ri1[], still in use, count: 1, list:
  (r0v1 ri1[]) from 0x002e: CONSTRUCTOR (r0v1 ri1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: ri1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7453ri1 {
    R(12, "MORNING"),
    S(10, "EARLY"),
    T(24, "FIRST_UNLOCK");

    public static final C7057qE0 Q = new C7057qE0(4);
    public static final /* synthetic */ C5954m70 V;
    public final int O;
    public final int P;

    static {
        V = new C5954m70(new EnumC7453ri1[]{r0, r1, r3});
    }

    public EnumC7453ri1(int i, String str) {
        super(str, i);
        this.O = i;
        this.P = i;
    }

    public static EnumC7453ri1 valueOf(String str) {
        return (EnumC7453ri1) Enum.valueOf(EnumC7453ri1.class, str);
    }

    public static EnumC7453ri1[] values() {
        return (EnumC7453ri1[]) U.clone();
    }
}
