package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Dg[], still in use, count: 1, list:
  (r0v1 Dg[]) from 0x002c: CONSTRUCTOR (r0v1 Dg[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: Dg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0338Dg {
    HELP_NOT_PRIVATE("help"),
    OWNER_ONLY("owner"),
    WAKE_OFF("off");

    public static final C0675Gm0 P = new C0675Gm0(19);
    public static final /* synthetic */ C5954m70 U;
    public final String O;

    static {
        U = new C5954m70(new EnumC0338Dg[]{r0, r1, r2});
    }

    public EnumC0338Dg(String str) {
        super(str, i);
        this.O = str;
    }

    public static EnumC0338Dg valueOf(String str) {
        return (EnumC0338Dg) Enum.valueOf(EnumC0338Dg.class, str);
    }

    public static EnumC0338Dg[] values() {
        return (EnumC0338Dg[]) T.clone();
    }
}
