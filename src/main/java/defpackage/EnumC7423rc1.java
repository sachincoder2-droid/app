package defpackage;

import com.getmaya.android.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 rc1[], still in use, count: 1, list:
  (r0v2 rc1[]) from 0x0052: CONSTRUCTOR (r0v2 rc1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: rc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7423rc1 {
    T(R.string.shell_theme_surface_flat_blurb, "FLAT", "flat"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0(R.string.shell_theme_surface_glass_blurb, "GLASS", "glass"),
    U(R.string.shell_theme_surface_soft_blurb, "SOFT", "soft"),
    V(R.string.shell_theme_surface_clay_blurb, "CLAY", "clay");

    public static final C8128uE0 R;
    public static final EnumC7423rc1 S;
    public static final /* synthetic */ C5954m70 X;
    public final String O;
    public final int P;
    public final int Q;

    static {
        EnumC7423rc1 enumC7423rc1 = V;
        X = new C5954m70(enumC7423rc1Arr);
        R = new C8128uE0();
        S = enumC7423rc1;
    }

    public EnumC7423rc1(int i, String str, String str2) {
        super(str, i);
        this.O = str2;
        this.P = i;
        this.Q = i;
    }

    public static EnumC7423rc1 valueOf(String str) {
        return (EnumC7423rc1) Enum.valueOf(EnumC7423rc1.class, str);
    }

    public static EnumC7423rc1[] values() {
        return (EnumC7423rc1[]) W.clone();
    }
}
