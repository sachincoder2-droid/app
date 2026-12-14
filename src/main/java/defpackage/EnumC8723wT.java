package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 wT[], still in use, count: 1, list:
  (r0v1 wT[]) from 0x004e: CONSTRUCTOR (r0v1 wT[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: wT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8723wT {
    R("draft", "Draft"),
    S("review", "Review"),
    T("approved", "Approved"),
    U("scheduled", "Scheduled"),
    V("published", "Published");

    public static final C0675Gm0 Q = new C0675Gm0(25);
    public static final /* synthetic */ C5954m70 X;
    public final String O;
    public final String P;

    static {
        X = new C5954m70(new EnumC8723wT[]{r0, r1, r2, r3, r4});
    }

    public EnumC8723wT(String str, String str2) {
        super(str, i);
        this.O = str;
        this.P = str2;
    }

    public static EnumC8723wT valueOf(String str) {
        return (EnumC8723wT) Enum.valueOf(EnumC8723wT.class, str);
    }

    public static EnumC8723wT[] values() {
        return (EnumC8723wT[]) W.clone();
    }
}
