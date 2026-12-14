package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 GW1[], still in use, count: 1, list:
  (r0v1 GW1[]) from 0x0038: CONSTRUCTOR (r0v1 GW1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class GW1 {
    PLAYING("playing"),
    OVER("over"),
    ABORTED("aborted"),
    LOBBY("lobby");

    public static final C0715Gw0 P = new C0715Gw0(11);
    public static final /* synthetic */ C5954m70 V;
    public final String O;

    static {
        V = new C5954m70(new GW1[]{r0, r1, r2, r3});
    }

    public GW1(String str) {
        super(str, i);
        this.O = str;
    }

    public static GW1 valueOf(String str) {
        return (GW1) Enum.valueOf(GW1.class, str);
    }

    public static GW1[] values() {
        return (GW1[]) U.clone();
    }
}
