package defpackage;

/* JADX INFO: renamed from: mG0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5993mG0 {
    public static final LQ1 a = new LQ1("\\bAIza[0-9A-Za-z_-]{6,}|\\bAQ\\.[0-9A-Za-z_.-]{8,}");
    public static final LQ1 b = new LQ1("(api_key[:=])[^\\s'\"]+", MQ1.IGNORE_CASE);

    public static String a(String str) {
        if (!AbstractC5868ln2.x(str, "AIza", false) && !AbstractC5868ln2.x(str, "AQ.", false) && !AbstractC5868ln2.x(str, "api_key", true)) {
            return str;
        }
        return a.f(b.f(str, C0283Cs0.n0), C0283Cs0.m0);
    }
}
