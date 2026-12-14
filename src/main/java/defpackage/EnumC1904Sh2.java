package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 Sh2[], still in use, count: 1, list:
  (r0v2 Sh2[]) from 0x0043: CONSTRUCTOR (r0v2 Sh2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: Sh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1904Sh2 {
    INSTAGRAM("Instagram", 0, false),
    /* JADX INFO: Fake field, exist only in values array */
    INSTAGRAM_LITE("Instagram Lite", 1, true),
    /* JADX INFO: Fake field, exist only in values array */
    FACEBOOK("Facebook", 2, false),
    /* JADX INFO: Fake field, exist only in values array */
    FACEBOOK_LITE("Facebook Lite", 3, true);

    public static final /* synthetic */ C5954m70 T;
    public final String O;
    public final String P;
    public final boolean Q;

    static {
        T = new C5954m70(enumC1904Sh2Arr);
    }

    public EnumC1904Sh2(String str, int i, boolean z) {
        super(str, i);
        this.O = str;
        this.P = str;
        this.Q = z;
    }

    public static EnumC1904Sh2 valueOf(String str) {
        return (EnumC1904Sh2) Enum.valueOf(EnumC1904Sh2.class, str);
    }

    public static EnumC1904Sh2[] values() {
        return (EnumC1904Sh2[]) S.clone();
    }
}
