package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: renamed from: Ds0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0387Ds0 {
    public static final LQ1 a;
    public static final LQ1 b;
    public static final LQ1 c;
    public static final LQ1 d;
    public static final LQ1 e;
    public static final LQ1 f;
    public static final LQ1 g;
    public static final LQ1 h;
    public static final LQ1 i;
    public static final LQ1 j;

    static {
        MQ1 mq1 = MQ1.IGNORE_CASE;
        a = new LQ1("<link\\b[^>]*>", mq1);
        b = new LQ1("<script\\b[^>]*\\bsrc\\s*=\\s*[\"']([^\"']+)[\"'][^>]*>\\s*</script\\s*>", mq1);
        c = new LQ1("\\bhref\\s*=\\s*[\"']([^\"']+)[\"']", mq1);
        d = new LQ1("\\brel\\s*=\\s*[\"']?stylesheet\\b", mq1);
        e = new LQ1("<meta\\b[^>]*\\bname\\s*=\\s*[\"']viewport[\"']", mq1);
        f = new LQ1("<meta\\b[^>]*\\bcharset", mq1);
        g = new LQ1("<head\\b[^>]*>", mq1);
        h = new LQ1("([^\\{\\}]+)\\{([^\\{\\}]*)\\}");
        i = new LQ1("(^|[\\s,>+~])(button|a)\\b|\\.(btn|button|nav-toggle|menu-toggle|hamburger|burger|cta|link|tab|chip|fab)\\b|role\\s*=\\s*[\"']?button", mq1);
        j = new LQ1("<html\\b[^>]*>", mq1);
    }

    public static LQ1 a(String str) {
        return new LQ1(AbstractC6079mb1.e("(?:^|[;\\{\\s])", str, "\\s*:\\s*([0-9]+)\\s*px"), MQ1.IGNORE_CASE);
    }

    public static final boolean b(String str) {
        return AbstractC8011tn2.u(str, "http://", true) || AbstractC8011tn2.u(str, "https://", true) || AbstractC8011tn2.u(str, "//", false) || AbstractC8011tn2.u(str, "data:", true);
    }

    public static String c(String str, LinkedHashMap linkedHashMap) {
        String strF = b.f(a.f(str, new C7823t6(linkedHashMap, 1)), new C7823t6(linkedHashMap, 2));
        boolean z = !e.a(strF);
        boolean z2 = !f.a(strF);
        if (!z && !z2) {
            return strF;
        }
        StringBuilder sb = new StringBuilder();
        if (z2) {
            sb.append("\n    <meta charset=\"utf-8\">");
        }
        if (z) {
            sb.append("\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">");
        }
        String string = sb.toString();
        C6869pY0 c6869pY0B = LQ1.b(g, strF);
        if (c6869pY0B != null) {
            return NK.g(strF.substring(0, c6869pY0B.b().P + 1), string, strF.substring(c6869pY0B.b().P + 1));
        }
        C6869pY0 c6869pY0B2 = LQ1.b(j, strF);
        return c6869pY0B2 != null ? AbstractC1258Mc0.k(strF.substring(0, c6869pY0B2.b().P + 1), "\n<head>", string, "\n</head>", strF.substring(c6869pY0B2.b().P + 1)) : AbstractC1258Mc0.j("<head>", string, "\n</head>\n", strF);
    }
}
