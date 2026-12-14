package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: al1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2915al1 {
    public static final Map a = PU0.g(new C5911ly1("lead_generation", "n8nTemplateLeadGeneration"), new C5911ly1("seo_research", "n8nTemplateSeoResearch"), new C5911ly1("social_content", "n8nTemplateSocialContent"), new C5911ly1("email", "n8nTemplateEmail"), new C5911ly1("reporting", "n8nTemplateReporting"), new C5911ly1("review_management", "n8nTemplateReviewManagement"));

    public static Map a() {
        Set<Map.Entry> setEntrySet = a.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            C3302cC2 c3302cC2 = C3302cC2.a;
            String strC = C3302cC2.c(str2, new C5911ly1[0]);
            C5911ly1 c5911ly1 = strC != null ? new C5911ly1(str, strC) : null;
            if (c5911ly1 != null) {
                arrayList.add(c5911ly1);
            }
        }
        return PU0.k(arrayList);
    }

    public static boolean b(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return AbstractC5868ln2.x(lowerCase, "trigger", false) || AbstractC8011tn2.l(lowerCase, ".webhook", false) || AbstractC8011tn2.l(lowerCase, ".cron", false) || AbstractC8011tn2.l(lowerCase, ".formtrigger", false) || AbstractC8011tn2.l(lowerCase, ".start", false);
    }
}
