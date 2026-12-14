package defpackage;

import android.graphics.Typeface;
import com.getmaya.android.R;
import java.util.HashMap;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 g11[], still in use, count: 1, list:
  (r0v2 g11[]) from 0x007b: CONSTRUCTOR (r0v2 g11[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: g11, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4319g11 {
    T(R.string.shell_theme_font_nunito_blurb, "NUNITO", "nunito"),
    U(R.string.shell_theme_font_inter_blurb, "INTER", "inter"),
    V(R.string.shell_theme_font_system_blurb, "SYSTEM", "system"),
    W(R.string.shell_theme_font_serif_blurb, "SERIF", "serif"),
    X(R.string.shell_theme_font_mono_blurb, "MONO", "mono"),
    Y(R.string.shell_theme_font_cursive_blurb, "CURSIVE", "cursive");

    public static final C6718oz0 R;
    public static final EnumC4319g11 S;
    public static final /* synthetic */ C5954m70 a0;
    public final String O;
    public final int P;
    public final int Q;

    static {
        EnumC4319g11 enumC4319g11 = T;
        a0 = new C5954m70(enumC4319g11Arr);
        R = new C6718oz0();
        S = enumC4319g11;
    }

    public EnumC4319g11(int i, String str, String str2) {
        super(str, i);
        this.O = str2;
        this.P = i;
        this.Q = i;
    }

    public static EnumC4319g11 valueOf(String str) {
        return (EnumC4319g11) Enum.valueOf(EnumC4319g11.class, str);
    }

    public static EnumC4319g11[] values() {
        return (EnumC4319g11[]) Z.clone();
    }

    public final AbstractC7442rg0 a() {
        AbstractC7442rg0 abstractC7442rg0;
        synchronized (C0443Eg0.a) {
            try {
                HashMap map = C0443Eg0.c;
                Object fp0 = map.get(this);
                if (fp0 == null) {
                    int iOrdinal = ordinal();
                    if (iOrdinal == 0) {
                        fp0 = AbstractC7959tc1.a;
                    } else if (iOrdinal == 1) {
                        fp0 = AbstractC7959tc1.b;
                    } else if (iOrdinal != 2) {
                        Typeface typefaceA = C0443Eg0.a(this);
                        if (typefaceA != null) {
                            fp0 = new FP0(new LS1(typefaceA));
                        } else {
                            fp0 = (AbstractC7442rg0) C0443Eg0.b.get(this);
                            if (fp0 == null) {
                                fp0 = AbstractC7442rg0.O;
                            }
                        }
                    } else {
                        fp0 = AbstractC7442rg0.O;
                    }
                    map.put(this, fp0);
                }
                abstractC7442rg0 = (AbstractC7442rg0) fp0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC7442rg0;
    }
}
