package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: Sl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1919Sl1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C2127Ul1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1919Sl1(C2127Ul1 c2127Ul1, int i) {
        super(0);
        this.P = i;
        this.Q = c2127Ul1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        List list;
        switch (this.P) {
            case 0:
                C5911ly1 c5911ly1 = (C5911ly1) this.Q.h.getValue();
                return (c5911ly1 == null || (list = (List) c5911ly1.O) == null) ? new ArrayList() : list;
            case 1:
                String str = this.Q.a;
                if (str == null || Uri.parse(str).getFragment() == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                String fragment = Uri.parse(str).getFragment();
                StringBuilder sb = new StringBuilder();
                C2127Ul1.a(fragment, sb, arrayList);
                return new C5911ly1(arrayList, sb.toString());
            case 2:
                String str2 = (String) this.Q.j.getValue();
                if (str2 != null) {
                    return Pattern.compile(str2, 2);
                }
                return null;
            case 3:
                C5911ly1 c5911ly2 = (C5911ly1) this.Q.h.getValue();
                if (c5911ly2 != null) {
                    return (String) c5911ly2.P;
                }
                return null;
            case 4:
                String str3 = this.Q.a;
                return Boolean.valueOf((str3 == null || Uri.parse(str3).getQuery() == null) ? false : true);
            case 5:
                this.Q.getClass();
                return null;
            case 6:
                String str4 = this.Q.c;
                if (str4 != null) {
                    return Pattern.compile(str4, 2);
                }
                return null;
            default:
                C2127Ul1 c2127Ul1 = this.Q;
                c2127Ul1.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (((Boolean) c2127Ul1.e.getValue()).booleanValue()) {
                    String str5 = c2127Ul1.a;
                    Uri uri = Uri.parse(str5);
                    for (String str6 : uri.getQueryParameterNames()) {
                        StringBuilder sb2 = new StringBuilder();
                        List<String> queryParameters = uri.getQueryParameters(str6);
                        if (queryParameters.size() > 1) {
                            throw new IllegalArgumentException(AbstractC6079mb1.f("Query parameter ", str6, " must only be present once in ", str5, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                        }
                        String str7 = (String) AbstractC6552oM.K(queryParameters);
                        if (str7 == null) {
                            c2127Ul1.g = true;
                            str7 = str6;
                        }
                        Matcher matcher = C2127Ul1.n.matcher(str7);
                        C1815Rl1 c1815Rl1 = new C1815Rl1();
                        int iEnd = 0;
                        while (matcher.find()) {
                            c1815Rl1.b.add(matcher.group(1));
                            sb2.append(Pattern.quote(str7.substring(iEnd, matcher.start())));
                            sb2.append("(.+?)?");
                            iEnd = matcher.end();
                        }
                        if (iEnd < str7.length()) {
                            sb2.append(Pattern.quote(str7.substring(iEnd)));
                        }
                        c1815Rl1.a = AbstractC8011tn2.r(sb2.toString(), ".*", "\\E.*\\Q", false);
                        linkedHashMap.put(str6, c1815Rl1);
                    }
                }
                return linkedHashMap;
        }
    }
}
