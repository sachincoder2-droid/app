package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: iV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4982iV {
    public static final FU0 a;
    public static final Map b;

    static {
        FU0 fu0 = new FU0();
        a(fu0, "91", "india", "indiya", "bharat", "bhaarat", "hindustan", "hindusthan");
        a(fu0, "977", "nepal");
        a(fu0, "880", "bangladesh", "bangaladesh", "bangladeshi");
        a(fu0, "92", "pakistan");
        a(fu0, "94", "srilanka", "shrilanka", "shreelanka", "lanka");
        a(fu0, "975", "bhutan", "bhootan");
        a(fu0, "960", "maldives", "maldive", "maladeev", "maldiv");
        a(fu0, "93", "afghanistan", "afaganistan");
        a(fu0, "971", "uae", "dubai", "dubee", "dubaee", "emirates", "ameerat", "abudhabi", "sharjah");
        a(fu0, "966", "saudi", "soodee", "saudia", "ksa", "riyadh");
        a(fu0, "1", "america", "amerika", "amareeka", "amrika", "usa", "canada", "kanada");
        a(fu0, "44", "uk", "england", "inglaind", "inglend", "britain", "london", "landan");
        a = fu0.b();
        b = PU0.g(new C5911ly1("sri lanka", "94"), new C5911ly1("shri lanka", "94"), new C5911ly1("abu dhabi", "971"), new C5911ly1("united states", "1"), new C5911ly1("united kingdom", "44"), new C5911ly1("saudi arabia", "966"), new C5911ly1("great britain", "44"));
    }

    public static final void a(FU0 fu0, String str, String... strArr) {
        for (String str2 : strArr) {
            fu0.put(str2, str);
        }
    }
}
