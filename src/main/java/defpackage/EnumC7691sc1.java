package defpackage;

import com.getmaya.android.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v2 sc1[], still in use, count: 1, list:
  (r1v2 sc1[]) from 0x0054: CONSTRUCTOR (r1v2 sc1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: sc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7691sc1 {
    /* JADX INFO: Fake field, exist only in values array */
    COMPACT("compact", "Compact", 0.92f, R.string.shell_theme_scale_compact),
    /* JADX INFO: Fake field, exist only in values array */
    NORMAL("normal", "Default", 1.0f, R.string.shell_theme_scale_normal),
    /* JADX INFO: Fake field, exist only in values array */
    LARGE("large", "Large", 1.1f, R.string.shell_theme_scale_large),
    /* JADX INFO: Fake field, exist only in values array */
    LARGER("larger", "Larger", 1.22f, R.string.shell_theme_scale_larger);

    public static final UF0 S = new UF0(3);
    public static final EnumC7691sc1 T = new EnumC7691sc1("normal", "Default", 1.0f, R.string.shell_theme_scale_normal);
    public static final /* synthetic */ C5954m70 V;
    public final String O;
    public final String P;
    public final float Q;
    public final int R;

    static {
        V = new C5954m70(new EnumC7691sc1[]{r7, r0, new EnumC7691sc1("large", "Large", 1.1f, R.string.shell_theme_scale_large), new EnumC7691sc1("larger", "Larger", 1.22f, R.string.shell_theme_scale_larger)});
    }

    public EnumC7691sc1(String str, String str2, float f, int i) {
        super(str, i);
        this.O = str;
        this.P = str2;
        this.Q = f;
        this.R = i;
    }

    public static EnumC7691sc1 valueOf(String str) {
        return (EnumC7691sc1) Enum.valueOf(EnumC7691sc1.class, str);
    }

    public static EnumC7691sc1[] values() {
        return (EnumC7691sc1[]) U.clone();
    }
}
