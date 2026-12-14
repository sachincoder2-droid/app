package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 YQ2[], still in use, count: 1, list:
  (r0v1 YQ2[]) from 0x0038: CONSTRUCTOR (r0v1 YQ2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class YQ2 {
    SCREEN_TEXT("screen_text"),
    APP_OPENS("app_opens"),
    NOTIFICATION("notification"),
    SCREEN_CHANGE("screen_change");

    public static final C7057qE0 P = new C7057qE0(16);
    public static final /* synthetic */ C5954m70 V;
    public final String O;

    static {
        V = new C5954m70(new YQ2[]{r0, r1, r2, r3});
    }

    public YQ2(String str) {
        super(str, i);
        this.O = str;
    }

    public static YQ2 valueOf(String str) {
        return (YQ2) Enum.valueOf(YQ2.class, str);
    }

    public static YQ2[] values() {
        return (YQ2[]) U.clone();
    }
}
