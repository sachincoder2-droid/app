package defpackage;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: jt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5354jt0 {
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final List f;
    public final List g;
    public final String h;
    public final String i;
    public final boolean j;

    public C5354jt0(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.g = arrayList2;
        this.h = str5;
        this.i = str6;
        this.j = AbstractC2894ag3.b(str, "https");
    }

    public final String a() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return str.substring(AbstractC5868ln2.K(str, ':', length, false, 4) + 1, AbstractC5868ln2.K(str, '@', 0, false, 6));
    }

    public final String b() {
        int length = this.a.length() + 3;
        String str = this.i;
        int iK = AbstractC5868ln2.K(str, '/', length, false, 4);
        return str.substring(iK, AbstractC5471kJ2.f(iK, str.length(), str, "?#"));
    }

    public final ArrayList c() {
        int length = this.a.length() + 3;
        String str = this.i;
        int iK = AbstractC5868ln2.K(str, '/', length, false, 4);
        int iF = AbstractC5471kJ2.f(iK, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iK < iF) {
            int i = iK + 1;
            int iG = AbstractC5471kJ2.g(str, '/', i, iF);
            arrayList.add(str.substring(i, iG));
            iK = iG;
        }
        return arrayList;
    }

    public final String d() {
        if (this.g == null) {
            return null;
        }
        String str = this.i;
        int iK = AbstractC5868ln2.K(str, '?', 0, false, 6) + 1;
        return str.substring(iK, AbstractC5471kJ2.g(str, '#', iK, str.length()));
    }

    public final String e() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return str.substring(length, AbstractC5471kJ2.f(length, str.length(), str, ":@"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C5354jt0) && AbstractC2894ag3.b(((C5354jt0) obj).i, this.i);
    }

    public final String f() {
        C5086it0 c5086it0;
        try {
            c5086it0 = new C5086it0();
            c5086it0.c(this, "/...");
        } catch (IllegalArgumentException unused) {
            c5086it0 = null;
        }
        c5086it0.b = C8770wd3.s("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        c5086it0.c = C8770wd3.s("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        return c5086it0.a().i;
    }

    public final URI g() {
        String strSubstring;
        C5086it0 c5086it0 = new C5086it0();
        String str = this.a;
        c5086it0.a = str;
        c5086it0.b = e();
        c5086it0.c = a();
        c5086it0.d = this.d;
        int i = str.equals("http") ? 80 : str.equals("https") ? 443 : -1;
        int i2 = this.e;
        c5086it0.e = i2 != i ? i2 : -1;
        ArrayList arrayList = c5086it0.f;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        c5086it0.g = strD != null ? C8770wd3.g0(C8770wd3.s(strD, 0, 0, " \"'<>#", true, false, true, false, 211)) : null;
        if (this.h == null) {
            strSubstring = null;
        } else {
            String str2 = this.i;
            strSubstring = str2.substring(AbstractC5868ln2.K(str2, '#', 0, false, 6) + 1);
        }
        c5086it0.h = strSubstring;
        String str3 = c5086it0.d;
        c5086it0.d = str3 != null ? AbstractC2951au1.g("[\"<>^`{|}]", str3, "") : null;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.set(i3, C8770wd3.s((String) arrayList.get(i3), 0, 0, "[]", true, true, false, false, 227));
        }
        ArrayList arrayList2 = c5086it0.g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                String str4 = (String) arrayList2.get(i4);
                arrayList2.set(i4, str4 != null ? C8770wd3.s(str4, 0, 0, "\\^`{|}", true, true, true, false, 195) : null);
            }
        }
        String str5 = c5086it0.h;
        c5086it0.h = str5 != null ? C8770wd3.s(str5, 0, 0, " \"#<>\\^`{|}", true, true, false, true, 163) : null;
        String string = c5086it0.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                return URI.create(Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").matcher(string).replaceAll(""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final String toString() {
        return this.i;
    }
}
