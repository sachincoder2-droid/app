package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: Ul1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2127Ul1 {
    public static final Pattern m = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");
    public static final Pattern n = Pattern.compile("\\{(.+?)\\}");
    public final String a;
    public final ArrayList b;
    public final String c;
    public final C3208br2 d;
    public final C3208br2 e;
    public final InterfaceC2793aJ0 f;
    public boolean g;
    public final InterfaceC2793aJ0 h;
    public final InterfaceC2793aJ0 i;
    public final InterfaceC2793aJ0 j;
    public final C3208br2 k;
    public final boolean l;

    public C2127Ul1(String str) {
        this.a = str;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.d = new C3208br2(new C1919Sl1(this, 6));
        this.e = new C3208br2(new C1919Sl1(this, 4));
        this.f = AbstractC3969eh3.a(new C1919Sl1(this, 7));
        this.h = AbstractC3969eh3.a(new C1919Sl1(this, 1));
        this.i = AbstractC3969eh3.a(new C1919Sl1(this, 0));
        this.j = AbstractC3969eh3.a(new C1919Sl1(this, 3));
        this.k = new C3208br2(new C1919Sl1(this, 2));
        new C3208br2(new C1919Sl1(this, 5));
        StringBuilder sb = new StringBuilder("^");
        if (!m.matcher(str).find()) {
            sb.append("http[s]?://");
        }
        Matcher matcher = Pattern.compile("(\\?|\\#|$)").matcher(str);
        matcher.find();
        a(str.substring(0, matcher.start()), sb, arrayList);
        this.l = (AbstractC5868ln2.x(sb, ".*", false) || AbstractC5868ln2.x(sb, "([^/]+?)", false)) ? false : true;
        sb.append("($|(\\?(.)*)|(\\#(.)*))");
        this.c = AbstractC8011tn2.r(sb.toString(), ".*", "\\E.*\\Q", false);
    }

    public static void a(String str, StringBuilder sb, ArrayList arrayList) {
        Matcher matcher = n.matcher(str);
        int iEnd = 0;
        while (matcher.find()) {
            arrayList.add(matcher.group(1));
            if (matcher.start() > iEnd) {
                sb.append(Pattern.quote(str.substring(iEnd, matcher.start())));
            }
            sb.append("([^/]+?)");
            iEnd = matcher.end();
        }
        if (iEnd < str.length()) {
            sb.append(Pattern.quote(str.substring(iEnd)));
        }
    }

    public final boolean b(Matcher matcher, Bundle bundle, Map map) {
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            String str = (String) obj;
            String strDecode = Uri.decode(matcher.group(i2));
            AbstractC9355yo2.m(map.get(str));
            try {
                bundle.putString(str, strDecode);
                arrayList2.add(UG2.a);
                i = i2;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    public final boolean c(Uri uri, Bundle bundle, Map map) {
        String query;
        for (Map.Entry entry : ((Map) this.f.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            C1815Rl1 c1815Rl1 = (C1815Rl1) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (this.g && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = Collections.singletonList(query);
            }
            if (queryParameters != null) {
                for (String str2 : queryParameters) {
                    String str3 = c1815Rl1.a;
                    Matcher matcher = str3 != null ? Pattern.compile(str3, 32).matcher(str2) : null;
                    int i = 0;
                    if (matcher == null || !matcher.matches()) {
                        return false;
                    }
                    Bundle bundle2 = new Bundle();
                    try {
                        ArrayList arrayList = c1815Rl1.b;
                        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                        for (Object obj : arrayList) {
                            int i2 = i + 1;
                            if (i < 0) {
                                AbstractC6820pM.q();
                                throw null;
                            }
                            String str4 = (String) obj;
                            String strGroup = matcher.group(i2);
                            if (strGroup == null) {
                                strGroup = "";
                            }
                            try {
                                AbstractC9355yo2.m(map.get(str4));
                                if (!bundle.containsKey(str4)) {
                                    if (!strGroup.equals('{' + str4 + '}')) {
                                        bundle2.putString(str4, strGroup);
                                    }
                                }
                                arrayList2.add(UG2.a);
                                i = i2;
                            } catch (IllegalArgumentException unused) {
                            }
                        }
                        bundle.putAll(bundle2);
                    } catch (IllegalArgumentException unused2) {
                    }
                }
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C2127Ul1)) {
            return false;
        }
        return AbstractC2894ag3.b(this.a, ((C2127Ul1) obj).a) && AbstractC2894ag3.b(null, null) && AbstractC2894ag3.b(null, null);
    }

    public final int hashCode() {
        String str = this.a;
        return (str != null ? str.hashCode() : 0) * 961;
    }
}
