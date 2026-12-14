package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 gT[], still in use, count: 1, list:
  (r0v1 gT[]) from 0x007a: CONSTRUCTOR (r0v1 gT[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: gT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4438gT {
    R("instagram", "Instagram"),
    S("facebook", "Facebook"),
    T("linkedin", "LinkedIn"),
    U("x", "X"),
    V("whatsapp", "WhatsApp"),
    W("youtube", "YouTube"),
    X("website", "Website"),
    Y("email", "Email");

    public static final H53 Q = new H53(24);
    public static final /* synthetic */ C5954m70 a0;
    public final String O;
    public final String P;

    static {
        a0 = new C5954m70(new EnumC4438gT[]{r0, r1, r2, r3, r4, r5, r6, r7});
    }

    public EnumC4438gT(String str, String str2) {
        super(str, i);
        this.O = str;
        this.P = str2;
    }

    public static EnumC4438gT valueOf(String str) {
        return (EnumC4438gT) Enum.valueOf(EnumC4438gT.class, str);
    }

    public static EnumC4438gT[] values() {
        return (EnumC4438gT[]) Z.clone();
    }
}
