package defpackage;

import java.util.Set;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 xG2[], still in use, count: 1, list:
  (r0v1 xG2[]) from 0x0051: CONSTRUCTOR (r0v1 xG2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: xG2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8942xG2 {
    HINGLISH("hi-Latn"),
    ENGLISH("en"),
    HINDI("hi"),
    BANGLA("bn"),
    URDU("ur"),
    NEPALI("ne");

    public static final C8128uE0 P = new C8128uE0();
    public static final Set Q = B52.i("bho", "bgc", "raj", "mwr", "awa", "mag", "mai", "hne", "bns", "gbm", "kfy");
    public static final /* synthetic */ C5954m70 Y;
    public final String O;

    static {
        Y = new C5954m70(new EnumC8942xG2[]{r0, r1, r2, r3, r4, r5});
    }

    public EnumC8942xG2(String str) {
        super(str, i);
        this.O = str;
    }

    public static EnumC8942xG2 valueOf(String str) {
        return (EnumC8942xG2) Enum.valueOf(EnumC8942xG2.class, str);
    }

    public static EnumC8942xG2[] values() {
        return (EnumC8942xG2[]) X.clone();
    }
}
