package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v0 yk0, still in use, count: 1, list:
  (r6v0 yk0) from 0x003c: SPUT (r6v0 yk0) yk0.R yk0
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
/* JADX INFO: renamed from: yk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9337yk0 {
    /* JADX INFO: Fake field, exist only in values array */
    EF6("FLASH_LITE_38", "gemini-3.8-flash-lite-tts", true),
    /* JADX INFO: Fake field, exist only in values array */
    EF24("FLASH_38", "gemini-3.8-flash-tts", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF38("FLASH_31", "gemini-3.1-flash-tts-preview", true),
    /* JADX INFO: Fake field, exist only in values array */
    EF51("FLASH_25", "gemini-2.5-flash-preview-tts", false);

    public static final EnumC9337yk0 R;
    public final String O;
    public final boolean P;
    public final boolean Q;

    static {
        R = enumC9337yk0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnumC9337yk0(String str, String str2, boolean z) {
        super(str, i);
        boolean z2 = (i & 4) != 0;
        z = (i & 8) != 0 ? false : z;
        this.O = str2;
        this.P = z2;
        this.Q = z;
    }

    public static EnumC9337yk0 valueOf(String str) {
        return (EnumC9337yk0) Enum.valueOf(EnumC9337yk0.class, str);
    }

    public static EnumC9337yk0[] values() {
        return (EnumC9337yk0[]) S.clone();
    }
}
