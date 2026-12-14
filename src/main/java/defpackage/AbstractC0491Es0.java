package defpackage;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: Es0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0491Es0 {
    public static final List a = AbstractC6820pM.i(new C5911ly1("&amp;", "&"), new C5911ly1("&lt;", "<"), new C5911ly1("&gt;", ">"), new C5911ly1("&quot;", "\""), new C5911ly1("&#39;", "'"), new C5911ly1("&apos;", "'"), new C5911ly1("&nbsp;", " "), new C5911ly1("&ndash;", "-"), new C5911ly1("&mdash;", "-"), new C5911ly1("&rsquo;", "'"), new C5911ly1("&lsquo;", "'"), new C5911ly1("&ldquo;", "\""), new C5911ly1("&rdquo;", "\""), new C5911ly1("&hellip;", "..."), new C5911ly1("&#8211;", "-"), new C5911ly1("&#8217;", "'"));
    public static final List b = AbstractC6820pM.i("mailto:", "tel:", "javascript:", "whatsapp:", "sms:", "data:", "intent:");

    public static String a(String str) {
        List listD0 = AbstractC5868ln2.d0(str.replace('\n', ' ').replace('\r', ' ').replace('\t', ' ').replace((char) 160, ' '), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
    }

    public static String b(String str) {
        if (!AbstractC5868ln2.y(str, '&')) {
            return str;
        }
        for (C5911ly1 c5911ly1 : a) {
            str = AbstractC8011tn2.r(str, (String) c5911ly1.O, (String) c5911ly1.P, false);
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0217  */
    /* JADX WARN: Code duplicated, block: B:103:0x021e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0224  */
    /* JADX WARN: Code duplicated, block: B:111:0x0243  */
    /* JADX WARN: Code duplicated, block: B:114:0x024e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0274  */
    /* JADX WARN: Code duplicated, block: B:121:0x0283 A[LOOP:2: B:117:0x0272->B:121:0x0283, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x0291  */
    /* JADX WARN: Code duplicated, block: B:127:0x02a3 A[DONT_INVERT, LOOP:4: B:127:0x02a3->B:134:0x02be, LOOP_START, PHI: r6 r14
  0x02a3: PHI (r6v41 java.util.ArrayList) = (r6v7 java.util.ArrayList), (r6v59 java.util.ArrayList) binds: [B:126:0x02a1, B:134:0x02be] A[DONT_GENERATE, DONT_INLINE]
  0x02a3: PHI (r14v12 int) = (r14v6 int), (r14v18 int) binds: [B:126:0x02a1, B:134:0x02be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:128:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:130:0x02af  */
    /* JADX WARN: Code duplicated, block: B:133:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:170:0x033f  */
    /* JADX WARN: Code duplicated, block: B:177:0x035a  */
    /* JADX WARN: Code duplicated, block: B:185:0x0376  */
    /* JADX WARN: Code duplicated, block: B:230:0x048a  */
    /* JADX WARN: Code duplicated, block: B:304:0x05c9 A[PHI: r5
  0x05c9: PHI (r5v35 java.net.URI) = (r5v22 java.net.URI), (r5v23 java.net.URI), (r5v36 java.net.URI) binds: [B:302:0x05c6, B:299:0x05bd, B:197:0x03db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:306:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:310:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:453:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x0490 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:468:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:491:0x03b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:506:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:516:0x028c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:517:0x028f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:524:0x02c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:525:0x02c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0188  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x01be  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:91:0x0200  */
    /* JADX WARN: Code duplicated, block: B:97:0x0210  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:138:0x02c7
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public static defpackage.C2487Xx1 c(java.lang.String r52, java.lang.String r53) {
        /*
            Method dump skipped, instruction units count: 2326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC0491Es0.c(java.lang.String, java.lang.String):Xx1");
    }

    public static final void d(C5766lQ1 c5766lQ1, C4696hQ1 c4696hQ1, C5766lQ1 c5766lQ2, StringBuilder sb, String str) {
        if (AbstractC8011tn2.o(str)) {
            return;
        }
        StringBuilder sb2 = (StringBuilder) c5766lQ1.O;
        if (sb2 != null) {
            sb2.append(str);
        }
        if (c4696hQ1.O || AbstractC2894ag3.b(c5766lQ2.O, "title") || sb.length() >= 8000) {
            return;
        }
        sb.append(str);
        sb.append(' ');
    }

    public static String e(URI uri, String str) {
        Object nu1;
        String scheme;
        Object nu2;
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0 || AbstractC8011tn2.u(string, "#", false)) {
            return null;
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        List list = b;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC8011tn2.u(lowerCase, (String) it.next(), false)) {
                    return null;
                }
            }
        }
        try {
            nu1 = uri == null ? new URI(string) : uri.resolve(AbstractC8011tn2.r(string, " ", "%20", false));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        URI uri2 = (URI) nu1;
        if (uri2 == null || (scheme = uri2.getScheme()) == null) {
            return null;
        }
        String lowerCase2 = scheme.toLowerCase(Locale.ROOT);
        if (!lowerCase2.equals("http") && !lowerCase2.equals("https")) {
            return null;
        }
        try {
            nu2 = new URI(uri2.getScheme(), uri2.getAuthority(), uri2.getPath(), uri2.getQuery(), null).toString();
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        return (String) (nu2 instanceof NU1 ? null : nu2);
    }

    public static int f(int i, String str) {
        char c = 0;
        for (int i2 = i + 1; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (c != 0) {
                if (cCharAt == c) {
                    c = 0;
                }
            } else if (cCharAt == '\"' || cCharAt == '\'') {
                c = cCharAt;
            } else if (cCharAt == '>') {
                return i2;
            }
        }
        return -1;
    }
}
