package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 wD2[], still in use, count: 1, list:
  (r0v1 wD2[]) from 0x0047: CONSTRUCTOR (r0v1 wD2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: wD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8662wD2 {
    SCREEN_ON("screen_on"),
    MOTION("motion"),
    UNPLUGGED("unplugged"),
    WRONG_VOICE("wrong_voice"),
    UNLOCKED("unlocked");

    public static final C6718oz0 P = new C6718oz0();
    public static final /* synthetic */ C5954m70 W;
    public final String O;

    static {
        W = new C5954m70(new EnumC8662wD2[]{r0, r1, r2, r3, r4});
    }

    public EnumC8662wD2(String str) {
        super(str, i);
        this.O = str;
    }

    public static EnumC8662wD2 valueOf(String str) {
        return (EnumC8662wD2) Enum.valueOf(EnumC8662wD2.class, str);
    }

    public static EnumC8662wD2[] values() {
        return (EnumC8662wD2[]) V.clone();
    }
}
