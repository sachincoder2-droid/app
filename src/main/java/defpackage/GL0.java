package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class GL0 {
    public static final LQ1 a = new LQ1("</?\\s*[｜|]\\s*DSML\\s*[｜|][^>\\n]*>");
    public static final LQ1 b = new LQ1("(?:=\")?[A-Za-z_][A-Za-z0-9_]*\"\\s+string=\"(?:true|false)\">(?:\\-?[0-9]+(?:\\.[0-9]+)?)?");

    public static String a(String str) {
        if (!AbstractC5868ln2.x(str, "string=\"", false) && !AbstractC5868ln2.x(str, "DSML", false)) {
            return str;
        }
        return b.g(a.g(str, ""), "");
    }
}
