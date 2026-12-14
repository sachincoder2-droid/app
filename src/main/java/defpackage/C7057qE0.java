package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: qE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7057qE0 implements InterfaceC0160Bn1, InterfaceC9205yF1, LL1, InterfaceC7659sV, EN, V43 {
    public final /* synthetic */ int O;

    public /* synthetic */ C7057qE0(int i) {
        this.O = i;
    }

    public static Typeface i(String str, C1794Rg0 c1794Rg0, int i) {
        if (C1378Ng0.a(i, 0) && AbstractC2894ag3.b(c1794Rg0, C1794Rg0.S) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), c1794Rg0.O, C1378Ng0.a(i, 1));
    }

    public static ArrayList j(String str) {
        Object nu1;
        try {
            nu1 = new JSONObject(str).getJSONArray("entries");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONArray jSONArray = (JSONArray) nu1;
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                long jOptLong = jSONObjectOptJSONObject.optLong("at");
                String strOptString = jSONObjectOptJSONObject.optString("outcome");
                if (jOptLong > 0 && strOptString.length() != 0) {
                    arrayList.add(new C8283uo2(jSONObjectOptJSONObject.optLong("id", jOptLong), jOptLong, jSONObjectOptJSONObject.optString("chat"), jSONObjectOptJSONObject.optString("kind"), jSONObjectOptJSONObject.optBoolean("owner"), jSONObjectOptJSONObject.optString("note"), strOptString));
                }
            }
        }
        return arrayList;
    }

    public static C0516Ey1 m(String str, boolean z) {
        C1849Ru c1849Ru = AbstractC3240c.a;
        C0702Gt c0702Gt = new C0702Gt();
        c0702Gt.v0(str);
        return AbstractC3240c.d(c0702Gt, z);
    }

    public static C0516Ey1 t(File file) {
        String str = C0516Ey1.P;
        return m(file.toString(), false);
    }

    public static YQ2 u(String str) {
        Object lowerCase;
        Object next;
        String str2;
        String string;
        C5954m70 c5954m70 = YQ2.V;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        do {
            lowerCase = null;
            if (c2974b0K.hasNext()) {
                next = c2974b0K.next();
                str2 = ((YQ2) next).O;
                if (str != null && (string = AbstractC5868ln2.s0(str).toString()) != null) {
                    lowerCase = string.toLowerCase(Locale.ROOT);
                }
            }
            return (YQ2) lowerCase;
        } while (!AbstractC2894ag3.b(str2, lowerCase));
        lowerCase = next;
        return (YQ2) lowerCase;
    }

    public static List v(List list, long j) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (j - ((C8283uo2) obj).b <= 604800000) {
                arrayList.add(obj);
            }
        }
        return arrayList.size() <= 500 ? arrayList : AbstractC6552oM.q0(arrayList.subList(arrayList.size() - 500, arrayList.size()));
    }

    public static int x(String str, boolean z) {
        String string;
        String string2;
        Object next;
        String str2;
        boolean z2;
        AbstractC4811hr c3472cr;
        boolean zO;
        char cCharAt;
        String string3;
        String string4;
        LQ1 lq1 = AbstractC8194uU2.a;
        ArrayList arrayList = new ArrayList();
        String strReplace = AbstractC8011tn2.r(str, "\r\n", "\n", false).replace('\r', '\n');
        for (int i = 0; i < 3; i++) {
            C6869pY0 c6869pY0A = AbstractC3697dg3.a(Pattern.compile("\\\\sqrt\\s*\\{([^{}]*)\\}").matcher(strReplace), 0, strReplace);
            if (c6869pY0A == null) {
                string3 = strReplace.toString();
            } else {
                int length = strReplace.length();
                StringBuilder sb = new StringBuilder(length);
                int i2 = 0;
                do {
                    sb.append((CharSequence) strReplace, i2, c6869pY0A.b().O);
                    sb.append((CharSequence) ("√(" + c6869pY0A.a().get(1) + ")"));
                    i2 = c6869pY0A.b().P + 1;
                    c6869pY0A = c6869pY0A.c();
                    if (i2 >= length) {
                        break;
                    }
                } while (c6869pY0A != null);
                if (i2 < length) {
                    sb.append((CharSequence) strReplace, i2, length);
                }
                string3 = sb.toString();
            }
            C6869pY0 c6869pY0A2 = AbstractC3697dg3.a(Pattern.compile("\\\\(?:text|mathrm|mathbf|mathit|operatorname)\\s*\\{([^{}]*)\\}").matcher(string3), 0, string3);
            if (c6869pY0A2 == null) {
                string4 = string3.toString();
            } else {
                int length2 = string3.length();
                StringBuilder sb2 = new StringBuilder(length2);
                int i3 = 0;
                do {
                    sb2.append((CharSequence) string3, i3, c6869pY0A2.b().O);
                    sb2.append((CharSequence) c6869pY0A2.a().get(1));
                    i3 = c6869pY0A2.b().P + 1;
                    c6869pY0A2 = c6869pY0A2.c();
                    if (i3 >= length2) {
                        break;
                    }
                } while (c6869pY0A2 != null);
                if (i3 < length2) {
                    sb2.append((CharSequence) string3, i3, length2);
                }
                string4 = sb2.toString();
            }
            C6869pY0 c6869pY0A3 = AbstractC3697dg3.a(Pattern.compile("\\\\[dt]?frac\\s*\\{([^{}]*)\\}\\s*\\{([^{}]*)\\}").matcher(string4), 0, string4);
            if (c6869pY0A3 == null) {
                strReplace = string4.toString();
            } else {
                int length3 = string4.length();
                StringBuilder sb3 = new StringBuilder(length3);
                int i4 = 0;
                do {
                    sb3.append((CharSequence) string4, i4, c6869pY0A3.b().O);
                    sb3.append((CharSequence) ("(" + c6869pY0A3.a().get(1) + ")/(" + c6869pY0A3.a().get(2) + ")"));
                    i4 = c6869pY0A3.b().P + 1;
                    c6869pY0A3 = c6869pY0A3.c();
                    if (i4 >= length3) {
                        break;
                    }
                } while (c6869pY0A3 != null);
                if (i4 < length3) {
                    sb3.append((CharSequence) string4, i4, length3);
                }
                strReplace = sb3.toString();
            }
        }
        C6869pY0 c6869pY0A4 = AbstractC3697dg3.a(Pattern.compile("([_^])\\s*\\{([^{}]*)\\}").matcher(strReplace), 0, strReplace);
        if (c6869pY0A4 == null) {
            string = strReplace.toString();
        } else {
            int length4 = strReplace.length();
            StringBuilder sb4 = new StringBuilder(length4);
            int i5 = 0;
            do {
                sb4.append((CharSequence) strReplace, i5, c6869pY0A4.b().O);
                Object obj = c6869pY0A4.a().get(1);
                Object obj2 = c6869pY0A4.a().get(2);
                StringBuilder sb5 = new StringBuilder();
                sb5.append(obj);
                sb5.append(obj2);
                sb4.append((CharSequence) sb5.toString());
                i5 = c6869pY0A4.b().P + 1;
                c6869pY0A4 = c6869pY0A4.c();
                if (i5 >= length4) {
                    break;
                }
            } while (c6869pY0A4 != null);
            if (i5 < length4) {
                sb4.append((CharSequence) strReplace, i5, length4);
            }
            string = sb4.toString();
        }
        for (C5911ly1 c5911ly1 : AbstractC8194uU2.e) {
            string = AbstractC8011tn2.r(string, (String) c5911ly1.O, (String) c5911ly1.P, false);
        }
        String str3 = "";
        String strR = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(string, "\\[", "", false), "\\]", "", false), "\\(", "", false), "\\)", "", false), "\\{", "{", false), "\\}", "}", false), "\\%", "%", false), "\\&", "&", false), "\\_", "_", false), "\\#", "#", false);
        StringBuilder sb6 = new StringBuilder(strR.length());
        int iE = 0;
        while (iE < strR.length()) {
            if (strR.charAt(iE) != '\\') {
                iE = AbstractC3708dj.e(strR, iE, sb6, iE, 1);
            } else {
                int i6 = iE;
                while (i6 < strR.length() && strR.charAt(i6) == '\\') {
                    i6++;
                }
                char cCharAt2 = i6 < strR.length() ? strR.charAt(i6) : ' ';
                if (cCharAt2 == 'n' || cCharAt2 == 't') {
                    iE = i6 + 1;
                    int i7 = iE;
                    while (i7 < strR.length() && (('a' <= (cCharAt = strR.charAt(i7)) && cCharAt < '{') || ('A' <= cCharAt && cCharAt < '['))) {
                        i7++;
                    }
                    String strSubstring = strR.substring(i6, i7);
                    if (strSubstring.length() <= 1 || !AbstractC8194uU2.d.contains(strSubstring)) {
                        sb6.append(cCharAt2 == 'n' ? '\n' : ' ');
                    } else {
                        sb6.append('\\');
                        sb6.append(strSubstring);
                        iE = i7;
                    }
                } else {
                    sb6.append((CharSequence) strR, iE, i6);
                    iE = i6;
                }
            }
        }
        String strR2 = AbstractC8011tn2.r(Pattern.compile("<br\\s*/?>", C7324rE0.i(2)).matcher(sb6.toString()).replaceAll("\n"), "\\\\", "\n", false);
        C6869pY0 c6869pY0A5 = AbstractC3697dg3.a(Pattern.compile("\\\\([a-zA-Z]+)").matcher(strR2), 0, strR2);
        if (c6869pY0A5 == null) {
            string2 = strR2.toString();
        } else {
            int length5 = strR2.length();
            StringBuilder sb7 = new StringBuilder(length5);
            int i8 = 0;
            do {
                sb7.append((CharSequence) strR2, i8, c6869pY0A5.b().O);
                sb7.append((CharSequence) c6869pY0A5.a().get(1));
                i8 = c6869pY0A5.b().P + 1;
                c6869pY0A5 = c6869pY0A5.c();
                if (i8 >= length5) {
                    break;
                }
            } while (c6869pY0A5 != null);
            if (i8 < length5) {
                sb7.append((CharSequence) strR2, i8, length5);
            }
            string2 = sb7.toString();
        }
        Iterator it = AbstractC5868ln2.d0(string2, new char[]{'\n'}, 0, 6).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String string5 = AbstractC5868ln2.s0((String) it.next()).toString();
            if (string5.length() != 0) {
                if (string5.equals("---") || string5.equals("***") || string5.equals("___")) {
                    z2 = false;
                    c3472cr = C3205br.a;
                } else {
                    if (AbstractC8011tn2.u(string5, "###", false)) {
                        c3472cr = new C3739dr(AbstractC8194uU2.b(3, string5), false);
                    } else if (AbstractC8011tn2.u(string5, "##", false)) {
                        c3472cr = new C3739dr(AbstractC8194uU2.b(2, string5), false);
                    } else if (AbstractC8011tn2.u(string5, "#", false)) {
                        c3472cr = new C3739dr(AbstractC8194uU2.b(1, string5), true);
                    } else if (AbstractC8011tn2.u(string5, "- ", false)) {
                        c3472cr = new C2937ar(AbstractC8194uU2.a(AbstractC5868ln2.X("- ", string5)));
                    } else if (AbstractC8011tn2.u(string5, "* ", false)) {
                        c3472cr = new C2937ar(AbstractC8194uU2.a(AbstractC5868ln2.X("* ", string5)));
                    } else {
                        if (AbstractC8011tn2.u(string5, "• ", false)) {
                            c3472cr = new C2937ar(AbstractC8194uU2.a(AbstractC5868ln2.X("• ", string5)));
                        } else {
                            LQ1 lq2 = AbstractC8194uU2.c;
                            if (lq2.e(string5)) {
                                c3472cr = new C2937ar(AbstractC8194uU2.a((String) ((C6333nY0) AbstractC3697dg3.a(lq2.O.matcher(string5), 0, string5).a()).get(1)));
                            } else {
                                LQ1 lq3 = AbstractC8194uU2.b;
                                if (lq3.e(string5)) {
                                    List listD0 = AbstractC5868ln2.d0((String) ((C6333nY0) AbstractC3697dg3.a(lq3.O.matcher(string5), 0, string5).a()).get(1), new char[]{'|'}, 2, 2);
                                    String strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.s0((String) listD0.get(0)).toString(), '\"');
                                    String str4 = (String) AbstractC6552oM.L(1, listD0);
                                    String string6 = str4 != null ? AbstractC5868ln2.s0(str4).toString() : null;
                                    if (string6 == null) {
                                        string6 = "";
                                    }
                                    c3472cr = new C4007er(strT0, AbstractC2951au1.g("\\s+", AbstractC5868ln2.s0(strT0).toString().toLowerCase(Locale.ROOT), " "), AbstractC8194uU2.a(string6));
                                } else {
                                    LQ1 lq4 = AbstractC8194uU2.a;
                                    if (lq4.e(string5)) {
                                        C6869pY0 c6869pY0A6 = AbstractC3697dg3.a(lq4.O.matcher(string5), 0, string5);
                                        z2 = false;
                                        c3472cr = new C4275fr(((String) ((C6333nY0) c6869pY0A6.a()).get(1)).toLowerCase(Locale.ROOT), AbstractC8194uU2.a(AbstractC5868ln2.t0(AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0A6.a()).get(2)).toString(), '\"')));
                                    } else {
                                        z2 = false;
                                        c3472cr = AbstractC5868ln2.f0(string5, '$') ? new C3472cr(AbstractC8194uU2.a(AbstractC5868ln2.s0(AbstractC5868ln2.t0(string5, '$')).toString())) : new C4543gr(AbstractC8194uU2.a(string5));
                                    }
                                }
                            }
                        }
                        z2 = false;
                    }
                    z2 = false;
                }
                if (c3472cr instanceof C4543gr) {
                    zO = AbstractC8011tn2.o(((C4543gr) c3472cr).a);
                } else if (c3472cr instanceof C2937ar) {
                    zO = AbstractC8011tn2.o(((C2937ar) c3472cr).a);
                } else if (c3472cr instanceof C3739dr) {
                    zO = AbstractC8011tn2.o(((C3739dr) c3472cr).a);
                } else if (c3472cr instanceof C3472cr) {
                    zO = AbstractC8011tn2.o(((C3472cr) c3472cr).a);
                } else {
                    zO = c3472cr instanceof C4007er ? AbstractC8011tn2.o(((C4007er) c3472cr).a) : z2;
                }
                if (!zO) {
                    arrayList.add(c3472cr);
                }
            }
        }
        int i9 = 0;
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if ((((AbstractC4811hr) it2.next()) instanceof C4007er) && (i9 = i9 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        int i10 = i9;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!(((AbstractC4811hr) obj3) instanceof C4007er)) {
                arrayList2.add(obj3);
            }
        }
        if (z) {
            arrayList2 = AbstractC6552oM.c0(arrayList2, ((C8730wU2) MayaForegroundService.g7.getValue()).b);
        }
        LQ1 lq5 = AbstractC8194uU2.a;
        Iterator it3 = arrayList2.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
            AbstractC4811hr abstractC4811hr = (AbstractC4811hr) next;
            if ((abstractC4811hr instanceof C3739dr) && ((C3739dr) abstractC4811hr).b) {
                break;
            }
        }
        C3739dr c3739dr = next instanceof C3739dr ? (C3739dr) next : null;
        if (c3739dr != null && (str2 = c3739dr.a) != null) {
            str3 = str2;
        }
        if (AbstractC8011tn2.o(str3)) {
            str3 = ((C8730wU2) MayaForegroundService.g7.getValue()).a;
        }
        C2544Yl2 c2544Yl2 = MayaForegroundService.g7;
        C8730wU2 c8730wU2 = new C8730wU2(str3, arrayList2);
        c2544Yl2.getClass();
        c2544Yl2.j(null, c8730wU2);
        C2544Yl2 c2544Yl3 = MayaForegroundService.e7;
        Boolean bool = Boolean.TRUE;
        c2544Yl3.getClass();
        c2544Yl3.j(null, bool);
        return i10;
    }

    @Override // defpackage.InterfaceC0160Bn1
    public void a(HI0 hi0, long j, C2250Vq0 c2250Vq0, boolean z, boolean z2) {
        hi0.w(j, c2250Vq0, z, z2);
    }

    @Override // defpackage.LL1
    public void b(int i, Serializable serializable) {
    }

    @Override // defpackage.InterfaceC9205yF1
    public Typeface c(int i, C1794Rg0 c1794Rg0) {
        return i(null, c1794Rg0, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r8v0, types: [ai1] */
    /* JADX WARN: Type inference failed for: r8v1, types: [ai1] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [ai1] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // defpackage.InterfaceC0160Bn1
    public boolean d(AbstractC2902ai1 abstractC2902ai1) {
        ?? c8266uk1 = 0;
        while (true) {
            int i = 0;
            if (abstractC2902ai1 == 0) {
                return false;
            }
            if (abstractC2902ai1 instanceof CJ1) {
                ((CJ1) abstractC2902ai1).x0();
            } else if ((abstractC2902ai1.Q & 16) != 0 && (abstractC2902ai1 instanceof AbstractC5260jY)) {
                AbstractC2902ai1 abstractC2902ai2 = ((AbstractC5260jY) abstractC2902ai1).c0;
                c8266uk1 = c8266uk1;
                abstractC2902ai1 = abstractC2902ai1;
                while (abstractC2902ai2 != null) {
                    if ((abstractC2902ai2.Q & 16) != 0) {
                        i++;
                        c8266uk1 = c8266uk1;
                        if (i == 1) {
                            abstractC2902ai1 = abstractC2902ai2;
                        } else {
                            if (c8266uk1 == 0) {
                                c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                            }
                            if (abstractC2902ai1 != 0) {
                                c8266uk1.c(abstractC2902ai1);
                                abstractC2902ai1 = 0;
                            }
                            c8266uk1.c(abstractC2902ai2);
                        }
                    }
                    abstractC2902ai2 = abstractC2902ai2.T;
                    c8266uk1 = c8266uk1;
                    abstractC2902ai1 = abstractC2902ai1;
                }
                if (i == 1) {
                }
            }
            abstractC2902ai1 = S03.b(c8266uk1);
        }
    }

    @Override // defpackage.InterfaceC0160Bn1
    public int e() {
        return 16;
    }

    @Override // defpackage.InterfaceC9205yF1
    public Typeface f(C1290Mk0 c1290Mk0, C1794Rg0 c1794Rg0, int i) {
        return i(c1290Mk0.T, c1794Rg0, i);
    }

    @Override // defpackage.InterfaceC0160Bn1
    public boolean g(HI0 hi0) {
        return true;
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        switch (this.O) {
            case TYPE_SINT32_VALUE:
                return new C5694l83((C4771hh1) c8890x5.b(C4771hh1.class));
            default:
                return new C3933ea2((Context) c8890x5.b(Context.class));
        }
    }

    public C2801aL0 k(Context context) {
        C2801aL0 c2801aL0 = C2801aL0.j;
        if (c2801aL0 == null) {
            synchronized (this) {
                c2801aL0 = C2801aL0.j;
                if (c2801aL0 == null) {
                    c2801aL0 = new C2801aL0(context.getApplicationContext());
                    C2801aL0.j = c2801aL0;
                }
            }
        }
        return c2801aL0;
    }

    public C3907eU0 l(Context context) {
        C3907eU0 c3907eU0 = C3907eU0.i;
        if (c3907eU0 == null) {
            synchronized (this) {
                c3907eU0 = C3907eU0.i;
                if (c3907eU0 == null) {
                    c3907eU0 = new C3907eU0(context.getApplicationContext());
                    C3907eU0.i = c3907eU0;
                }
            }
        }
        return c3907eU0;
    }

    public C8981xQ1 n(Context context) {
        C8981xQ1 c8981xQ1 = C8981xQ1.g;
        if (c8981xQ1 == null) {
            synchronized (this) {
                c8981xQ1 = C8981xQ1.g;
                if (c8981xQ1 == null) {
                    c8981xQ1 = new C8981xQ1(context.getApplicationContext());
                    C8981xQ1.g = c8981xQ1;
                }
            }
        }
        return c8981xQ1;
    }

    public C0853Ie2 o(Context context) {
        C0853Ie2 c0853Ie2 = C0853Ie2.K;
        if (c0853Ie2 == null) {
            synchronized (this) {
                c0853Ie2 = C0853Ie2.K;
                if (c0853Ie2 == null) {
                    c0853Ie2 = new C0853Ie2(context.getApplicationContext());
                    C0853Ie2.K = c0853Ie2;
                }
            }
        }
        return c0853Ie2;
    }

    public C8819wo2 p(Context context) {
        C8819wo2 c8819wo2 = C8819wo2.g;
        if (c8819wo2 == null) {
            synchronized (this) {
                c8819wo2 = C8819wo2.g;
                if (c8819wo2 == null) {
                    c8819wo2 = new C8819wo2(new File(context.getApplicationContext().getFilesDir(), "support_log.json"));
                    C8819wo2.g = c8819wo2;
                }
            }
        }
        return c8819wo2;
    }

    @Override // defpackage.V43
    public C8626w53 q(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    public C1852Ru2 r(Context context) {
        C1852Ru2 c1852Ru2 = C1852Ru2.j;
        if (c1852Ru2 == null) {
            synchronized (this) {
                c1852Ru2 = C1852Ru2.j;
                if (c1852Ru2 == null) {
                    c1852Ru2 = new C1852Ru2(context);
                    C1852Ru2.j = c1852Ru2;
                }
            }
        }
        return c1852Ru2;
    }

    public WD2 s(Context context) {
        WD2 wd2 = WD2.j;
        if (wd2 == null) {
            synchronized (this) {
                wd2 = WD2.j;
                if (wd2 == null) {
                    wd2 = new WD2(context.getApplicationContext());
                    WD2.j = wd2;
                }
            }
        }
        return wd2;
    }

    @Override // defpackage.V43
    public boolean w(Class cls) {
        return false;
    }
}
