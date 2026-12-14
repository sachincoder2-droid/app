package defpackage;

import com.getmaya.android.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 d11[], still in use, count: 1, list:
  (r0v2 d11[]) from 0x004a: CONSTRUCTOR (r0v2 d11[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: d11, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3516d11 {
    /* JADX INFO: Fake field, exist only in values array */
    EF6(R.string.shell_theme_corners_sharp, "SHARP", "sharp"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0(R.string.shell_theme_corners_soft, "SOFT", "soft"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1(R.string.shell_theme_corners_rounded, "ROUNDED", "rounded"),
    /* JADX INFO: Fake field, exist only in values array */
    EF63(R.string.shell_theme_corners_pillow, "PILLOW", "pillow");

    public static final C7781sx0 R = new C7781sx0();
    public static final EnumC3516d11 S = new EnumC3516d11(R.string.shell_theme_corners_rounded, "ROUNDED", "rounded");
    public static final /* synthetic */ C5954m70 U;
    public final String O;
    public final float P;
    public final int Q;

    static {
        U = new C5954m70(new EnumC3516d11[]{r6, r0, r1, new EnumC3516d11(R.string.shell_theme_corners_pillow, "PILLOW", "pillow")});
    }

    public EnumC3516d11(int i, String str, String str2) {
        super(str, i);
        this.O = str2;
        this.P = f;
        this.Q = i;
    }

    public static EnumC3516d11 valueOf(String str) {
        return (EnumC3516d11) Enum.valueOf(EnumC3516d11.class, str);
    }

    public static EnumC3516d11[] values() {
        return (EnumC3516d11[]) T.clone();
    }
}
