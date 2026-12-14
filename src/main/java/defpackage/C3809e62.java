package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: e62, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3809e62 {
    public static final /* synthetic */ InterfaceC2777aF0[] a;

    static {
        C7357rM1 c7357rM1 = new C7357rM1(C2377Ww.O, C3809e62.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        DQ1.a.getClass();
        a = new InterfaceC2777aF0[]{c7357rM1};
    }

    public static final C1563Pa1 a(C3809e62 c3809e62, Context context) {
        C1563Pa1 c1563Pa1;
        c3809e62.getClass();
        C2798aK1 c2798aK1 = S72.h;
        InterfaceC2777aF0 interfaceC2777aF0 = a[0];
        c2798aK1.getClass();
        C1563Pa1 c1563Pa2 = c2798aK1.f;
        if (c1563Pa2 != null) {
            return c1563Pa2;
        }
        synchronized (c2798aK1.e) {
            try {
                if (c2798aK1.f == null) {
                    Context applicationContext = context.getApplicationContext();
                    InterfaceC4446gV gd0 = c2798aK1.b;
                    List list = (List) c2798aK1.c.k(applicationContext);
                    WU wu = c2798aK1.d;
                    C5343jq1 c5343jq1 = new C5343jq1(AbstractC1362Nc0.a, new K4(13, new C5806la1(24, applicationContext, c2798aK1)));
                    if (gd0 == null) {
                        gd0 = new GD0(5);
                    }
                    c2798aK1.f = new C1563Pa1(new C1563Pa1(new PW(c5343jq1, Collections.singletonList(new C5252jW(list, null)), gd0, wu), 3), 3);
                }
                c1563Pa1 = c2798aK1.f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1563Pa1;
    }

    public static String b(String str) {
        String strH = h(str);
        if (AbstractC8011tn2.o(strH) || S72.N0.e(h(strH))) {
            return null;
        }
        if (AbstractC5868ln2.y(strH, '@')) {
            return "That is an email address, not an API key. Create a key in Google AI Studio — it starts with \"AQ.\" (older keys with \"AIza\").";
        }
        for (int i = 0; i < strH.length(); i++) {
            char cCharAt = strH.charAt(i);
            if (cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t') {
                return "That is a whole block of text, not a key. Paste only the key itself — one line, starting with \"AQ.\" (or \"AIza\" for older keys).";
            }
        }
        if (AbstractC5868ln2.y(strH, ' ')) {
            return "An API key has no spaces in it. Copy and paste the whole key — it starts with \"AQ.\" (older keys with \"AIza\").";
        }
        if (AbstractC8011tn2.u(strH, "AIza", false) || AbstractC8011tn2.u(strH, "AQ.", false)) {
            return AbstractC8011tn2.u(strH, "AIza", false) ? AbstractC1329Mu.g("That key is incomplete — \"AIza\" needs 35 more characters after it (39 in total). This one has ", strH.length(), ".") : "That key's format is not right. Copy it again from AI Studio.";
        }
        return "That does not look like an API key. It needs to be the key from Google, not your name or any other text — it starts with \"AQ.\" (older keys with \"AIza\").";
    }

    public static String c(String str) {
        Object next;
        String str2;
        Iterator it = S72.R0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((C4714hV) next).a, str));
        C4714hV c4714hV = (C4714hV) next;
        return (c4714hV == null || (str2 = c4714hV.b) == null) ? "+".concat(str) : str2;
    }

    public static ArrayList e() {
        List<UB1> list = AbstractC4640hC1.a;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        for (UB1 ub1 : list) {
            arrayList.add(new C5911ly1(ub1.a.O, ub1.b));
        }
        return arrayList;
    }

    public static boolean f(String str) {
        if (!AbstractC8011tn2.o(str)) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if ('!' <= cCharAt && cCharAt < 127) {
                }
            }
            return true;
        }
        return false;
    }

    public static QH0 g(String str) {
        Object next;
        Iterator it = S72.S0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((QH0) next).a, str));
        QH0 qh0 = (QH0) next;
        return qh0 == null ? (QH0) AbstractC6552oM.I(S72.S0) : qh0;
    }

    public static String h(String str) {
        String strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '\"', '\'', '`');
        C6869pY0 c6869pY0B = LQ1.b(S72.N0, strT0);
        return c6869pY0B != null ? AbstractC5868ln2.v0(c6869pY0B.a.group(), '.') : strT0;
    }

    public static String i(String str) {
        String string;
        return AbstractC2894ag3.b((str == null || (string = AbstractC5868ln2.s0(str).toString()) == null) ? null : string.toLowerCase(Locale.ROOT), "female") ? "female" : "male";
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        if (r9 != 3) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        if (r9 != 3) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return "Aoede";
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return "Charon";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String j(defpackage.C4205fb1 r9, defpackage.EnumC4104fC1 r10) {
        /*
            java.util.List r0 = defpackage.BM2.a
            int r0 = r10.ordinal()
            r1 = 3
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L20
            if (r0 == r3) goto L1d
            if (r0 == r2) goto L1a
            if (r0 != r1) goto L14
            java.lang.String r9 = r9.g
            goto L22
        L14:
            nN r9 = new nN
            r9.<init>()
            throw r9
        L1a:
            java.lang.String r9 = r9.f
            goto L22
        L1d:
            java.lang.String r9 = r9.e
            goto L22
        L20:
            java.lang.String r9 = r9.d
        L22:
            YO2 r9 = defpackage.BM2.a(r9)
            java.lang.String r0 = "Kore"
            java.lang.String r4 = "Algenib"
            java.lang.String r5 = "Charon"
            java.lang.String r6 = "Aoede"
            if (r9 != 0) goto L40
            int r9 = r10.ordinal()
            if (r9 == r3) goto L57
            if (r9 == r2) goto L3e
            if (r9 == r1) goto L3c
        L3a:
            r0 = r6
            goto L57
        L3c:
            r0 = r5
            goto L57
        L3e:
            r0 = r4
            goto L57
        L40:
            boolean r7 = defpackage.AbstractC4640hC1.b(r10)
            boolean r8 = r9.c
            if (r8 != r7) goto L4c
            java.lang.String r9 = r9.a
            r0 = r9
            goto L57
        L4c:
            int r9 = r10.ordinal()
            if (r9 == r3) goto L57
            if (r9 == r2) goto L3e
            if (r9 == r1) goto L3c
            goto L3a
        L57:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3809e62.j(fb1, fC1):java.lang.String");
    }

    public final S72 d(Context context) {
        S72 s72 = S72.W0;
        if (s72 == null) {
            synchronized (this) {
                s72 = S72.W0;
                if (s72 == null) {
                    s72 = new S72(context.getApplicationContext());
                    S72.W0 = s72;
                }
            }
        }
        return s72;
    }
}
