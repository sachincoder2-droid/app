package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 gB[], still in use, count: 1, list:
  (r0v2 gB[]) from 0x0049: CONSTRUCTOR (r0v2 gB[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: gB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4366gB {
    EASY("easy", 24, 500L, 320, 110),
    MEDIUM("medium", 70, 1200L, 110, 50),
    HARD("hard", 220, 2500L, 25, 15);

    public static final C8289uq0 T = new C8289uq0();
    public static final /* synthetic */ C5954m70 Y;
    public final String O;
    public final int P;
    public final long Q;
    public final int R;
    public final int S;

    static {
        Y = new C5954m70(new EnumC4366gB[]{r9, r0, r1});
    }

    public EnumC4366gB(String str, int i, long j, int i2, int i3) {
        super(str, i);
        this.O = str;
        this.P = i;
        this.Q = j;
        this.R = i2;
        this.S = i3;
    }

    public static EnumC4366gB valueOf(String str) {
        return (EnumC4366gB) Enum.valueOf(EnumC4366gB.class, str);
    }

    public static EnumC4366gB[] values() {
        return (EnumC4366gB[]) X.clone();
    }
}
