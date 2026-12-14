package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 wK1[], still in use, count: 1, list:
  (r0v1 wK1[]) from 0x0036: CONSTRUCTOR (r0v1 wK1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: wK1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8689wK1 {
    ONLINE("online"),
    PLAYING("playing"),
    /* JADX INFO: Fake field, exist only in values array */
    OFFLINE("offline"),
    UNKNOWN("");

    public static final C7781sx0 P = new C7781sx0();
    public static final /* synthetic */ C5954m70 U;
    public final String O;

    static {
        U = new C5954m70(new EnumC8689wK1[]{r0, r1, r2, r3});
    }

    public EnumC8689wK1(String str) {
        super(str, i);
        this.O = str;
    }

    public static EnumC8689wK1 valueOf(String str) {
        return (EnumC8689wK1) Enum.valueOf(EnumC8689wK1.class, str);
    }

    public static EnumC8689wK1[] values() {
        return (EnumC8689wK1[]) T.clone();
    }
}
