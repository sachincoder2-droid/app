package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class SW {
    public static final LQ1 a;
    public static final LQ1 b;
    public static final LQ1 c;
    public static final LQ1 d;
    public static final LQ1 e;

    static {
        MQ1 mq1 = MQ1.DOT_MATCHES_ALL;
        a = new LQ1("<a[^>]+class=\"result__a\"[^>]*href=\"([^\"]+)\"[^>]*>(.*?)</a>", mq1);
        b = new LQ1("<a[^>]+href=\"([^\"]+)\"[^>]*class=['\"]result-link['\"][^>]*>(.*?)</a>", mq1);
        c = new LQ1("class=\"result__snippet\"[^>]*>(.*?)</a>", mq1);
        d = new LQ1("class=['\"]result-snippet['\"][^>]*>(.*?)</td>", mq1);
        e = new LQ1("<[^>]+>");
    }

    public static String a(String str) {
        return AbstractC5868ln2.s0(Pattern.compile("\\s+").matcher(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(e.g(str, ""), "&amp;", "&", false), "&quot;", "\"", false), "&#39;", "'", false), "&#x27;", "'", false), "&lt;", "<", false), "&gt;", ">", false), "&nbsp;", " ", false)).replaceAll(" ")).toString();
    }
}
