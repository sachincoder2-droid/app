package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 v92[], still in use, count: 1, list:
  (r0v1 v92[]) from 0x01a6: CONSTRUCTOR (r0v1 v92[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: v92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8377v92 {
    Q("CHESS_MOVE", true),
    R("CHESS_CAPTURE", false),
    S("CHESS_CASTLE", false),
    T("CHESS_CHECK", false),
    U("DICE_ROLL", false),
    V("DICE_SIX", false),
    W("TOKEN_STEP", true),
    X("LUDO_CUT", false),
    Y("TOKEN_HOME", false),
    Z("SNAKE_BITE", false),
    a0("LADDER_CLIMB", false),
    b0("CARROM_STRIKE", false),
    c0("CARROM_CLACK", true),
    d0("CARROM_WALL", true),
    e0("CARROM_POCKET", false),
    f0("QUEEN_POCKET", false),
    g0("FOUL", false),
    h0("WIN", false),
    i0("LOSE", false),
    j0("DRAW", false),
    k0("MATCH_FOUND", false),
    l0("TURN_PING", false),
    m0("MSG_POP", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF15("BUTTON_TAP", false),
    n0("COUNT_TICK", false),
    o0("COUNT_GO", false);

    public static final /* synthetic */ C5954m70 q0;
    public final int O;
    public final boolean P;

    static {
        q0 = new C5954m70(enumC8377v92Arr);
    }

    public EnumC8377v92(String str, boolean z) {
        super(str, i);
        this.O = i;
        this.P = z;
    }

    public static EnumC8377v92 valueOf(String str) {
        return (EnumC8377v92) Enum.valueOf(EnumC8377v92.class, str);
    }

    public static EnumC8377v92[] values() {
        return (EnumC8377v92[]) p0.clone();
    }
}
