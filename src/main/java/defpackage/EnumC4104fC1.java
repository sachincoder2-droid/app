package defpackage;

import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 fC1[], still in use, count: 1, list:
  (r2v3 fC1[]) from 0x0039: CONSTRUCTOR (r2v3 fC1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: fC1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4104fC1 {
    MAYA("maya"),
    FRIDAY("friday"),
    VENOM("venom"),
    JARVIS("jarvis");

    public static final C8128uE0 P;
    public static final Map Q;
    public static final /* synthetic */ C5954m70 W;
    public final String O;

    static {
        EnumC4104fC1 enumC4104fC1 = MAYA;
        EnumC4104fC1 enumC4104fC2 = FRIDAY;
        W = new C5954m70(enumC4104fC1Arr);
        P = new C8128uE0();
        Q = PU0.g(new C5911ly1("gf_maya", enumC4104fC1), new C5911ly1("pro_maya", enumC4104fC2));
    }

    public EnumC4104fC1(String str) {
        super(str, i);
        this.O = str;
    }

    public static EnumC4104fC1 valueOf(String str) {
        return (EnumC4104fC1) Enum.valueOf(EnumC4104fC1.class, str);
    }

    public static EnumC4104fC1[] values() {
        return (EnumC4104fC1[]) V.clone();
    }
}
