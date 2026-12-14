package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 tD2[], still in use, count: 1, list:
  (r0v1 tD2[]) from 0x0030: CONSTRUCTOR (r0v1 tD2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: tD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7858tD2 {
    /* JADX INFO: Fake field, exist only in values array */
    LOW(3.0f, "low"),
    MEDIUM(1.4f, "medium"),
    /* JADX INFO: Fake field, exist only in values array */
    HIGH(0.6f, "high");

    public static final C7781sx0 Q = new C7781sx0();
    public static final /* synthetic */ C5954m70 T;
    public final String O;
    public final float P;

    static {
        T = new C5954m70(new EnumC7858tD2[]{r0, r1, new EnumC7858tD2(0.6f, "high")});
    }

    public EnumC7858tD2(float f, String str) {
        super(str, i);
        this.O = str;
        this.P = f;
    }

    public static EnumC7858tD2 valueOf(String str) {
        return (EnumC7858tD2) Enum.valueOf(EnumC7858tD2.class, str);
    }

    public static EnumC7858tD2[] values() {
        return (EnumC7858tD2[]) S.clone();
    }
}
