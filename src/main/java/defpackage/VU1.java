package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 VU1[], still in use, count: 1, list:
  (r0v1 VU1[]) from 0x0050: CONSTRUCTOR (r0v1 VU1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class VU1 {
    CENTRE("centre"),
    ACTION("action"),
    SIDE_FLICK("side_flick"),
    MID_START("mid_start"),
    RIGHT_DRAG("right_drag"),
    FULL_SLOW("full_slow");

    public static final C8128uE0 P = new C8128uE0();
    public static final /* synthetic */ C5954m70 X;
    public final String O;

    static {
        X = new C5954m70(new VU1[]{r0, r1, r2, r3, r4, r5});
    }

    public VU1(String str) {
        super(str, i);
        this.O = str;
    }

    public static VU1 valueOf(String str) {
        return (VU1) Enum.valueOf(VU1.class, str);
    }

    public static VU1[] values() {
        return (VU1[]) W.clone();
    }
}
