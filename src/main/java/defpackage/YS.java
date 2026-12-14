package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 YS[], still in use, count: 1, list:
  (r0v1 YS[]) from 0x005c: CONSTRUCTOR (r0v1 YS[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class YS {
    R("post", "Post"),
    S("reel_script", "Reel script"),
    T("carousel", "Carousel"),
    U("story", "Story"),
    V("blog_brief", "Blog brief"),
    W("email", "Email");

    public static final C7191qj1 Q = new C7191qj1(24);
    public static final /* synthetic */ C5954m70 Y;
    public final String O;
    public final String P;

    static {
        Y = new C5954m70(new YS[]{r0, r1, r2, r3, r4, r5});
    }

    public YS(String str, String str2) {
        super(str, i);
        this.O = str;
        this.P = str2;
    }

    public static YS valueOf(String str) {
        return (YS) Enum.valueOf(YS.class, str);
    }

    public static YS[] values() {
        return (YS[]) X.clone();
    }
}
