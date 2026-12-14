package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 aF1[], still in use, count: 1, list:
  (r0v1 aF1[]) from 0x0024: CONSTRUCTOR (r0v1 aF1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: aF1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2778aF1 {
    R("com.instagram.android", "Instagram"),
    S("com.facebook.katana", "Facebook");

    public static final GD0 Q = new GD0(7);
    public static final /* synthetic */ C5954m70 U;
    public final String O;
    public final String P;

    static {
        U = new C5954m70(new EnumC2778aF1[]{r0, r1});
    }

    public EnumC2778aF1(String str, String str2) {
        super(str, i);
        this.O = str;
        this.P = str2;
    }

    public static EnumC2778aF1 valueOf(String str) {
        return (EnumC2778aF1) Enum.valueOf(EnumC2778aF1.class, str);
    }

    public static EnumC2778aF1[] values() {
        return (EnumC2778aF1[]) T.clone();
    }
}
