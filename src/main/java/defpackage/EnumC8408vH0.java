package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 vH0[], still in use, count: 1, list:
  (r0v2 vH0[]) from 0x0091: CONSTRUCTOR (r0v2 vH0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: vH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8408vH0 {
    REACH("Reach", 0, false),
    IMPRESSIONS("Impressions", 1, false),
    ENGAGEMENT("Engagement", 2, false),
    SESSIONS("Website sessions", 3, false),
    LEADS("Leads", 4, false),
    CONVERSIONS("Conversions", 5, false),
    SPEND("Ad spend", 6, true),
    REVENUE("Revenue", 7, true);

    public static final C0715Gw0 R = new C0715Gw0(1);
    public static final /* synthetic */ C5954m70 b0;
    public final String O;
    public final String P;
    public final boolean Q;

    static {
        b0 = new C5954m70(new EnumC8408vH0[]{r6, r1, r2, r3, r4, r5, r7, r14});
    }

    public EnumC8408vH0(String str, int i, boolean z) {
        super(str, i);
        this.O = str;
        this.P = str;
        this.Q = z;
    }

    public static EnumC8408vH0 valueOf(String str) {
        return (EnumC8408vH0) Enum.valueOf(EnumC8408vH0.class, str);
    }

    public static EnumC8408vH0[] values() {
        return (EnumC8408vH0[]) a0.clone();
    }
}
