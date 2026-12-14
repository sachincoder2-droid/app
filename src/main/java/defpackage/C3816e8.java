package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: e8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3816e8 {
    public final int a;
    public final String b;
    public final Map c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public C3816e8(int i, String str, Map map) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        this.a = i;
        this.b = str;
        this.c = map;
        List list = AbstractC3014b8.a;
        boolean z5 = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                CharSequence charSequence = (CharSequence) this.c.get((String) it.next());
                if (!(!(charSequence == null || charSequence.length() == 0))) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
            break;
        }
        this.d = z;
        List list2 = AbstractC3014b8.b;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = true;
                    break;
                }
                CharSequence charSequence2 = (CharSequence) this.c.get((String) it2.next());
                if (!(!(charSequence2 == null || charSequence2.length() == 0))) {
                    z2 = false;
                    break;
                }
            }
        } else {
            z2 = true;
            break;
        }
        this.e = z2;
        List list3 = AbstractC3014b8.c;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it3 = list3.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z3 = true;
                    break;
                }
                CharSequence charSequence3 = (CharSequence) this.c.get((String) it3.next());
                if (!(!(charSequence3 == null || charSequence3.length() == 0))) {
                    z3 = false;
                    break;
                }
            }
        } else {
            z3 = true;
            break;
        }
        this.f = z3;
        List list4 = AbstractC3014b8.d;
        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
            Iterator it4 = list4.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    z4 = true;
                    break;
                }
                CharSequence charSequence4 = (CharSequence) this.c.get((String) it4.next());
                if (!(!(charSequence4 == null || charSequence4.length() == 0))) {
                    z4 = false;
                    break;
                }
            }
        } else {
            z4 = true;
            break;
        }
        this.g = z4;
        List list5 = AbstractC3014b8.e;
        if ((list5 instanceof Collection) && list5.isEmpty()) {
            z5 = true;
        } else {
            Iterator it5 = list5.iterator();
            while (it5.hasNext()) {
                CharSequence charSequence5 = (CharSequence) this.c.get((String) it5.next());
                if (!(!(charSequence5 == null || charSequence5.length() == 0))) {
                }
            }
            z5 = true;
        }
        this.h = z5;
    }

    public final String a(String str, C5911ly1... c5911ly1Arr) {
        C5911ly1 c5911ly1;
        String strSubstring;
        String strB = b(str);
        if (c5911ly1Arr.length == 0) {
            return strB;
        }
        StringBuilder sb = new StringBuilder(strB.length() + 64);
        int i = 0;
        while (i < strB.length()) {
            int iL = AbstractC5868ln2.L(strB, "<<", i, false, 4);
            if (iL < 0) {
                sb.append((CharSequence) strB, i, strB.length());
                break;
            }
            int i2 = iL + 2;
            int iL2 = AbstractC5868ln2.L(strB, ">>", i2, false, 4);
            if (iL2 < 0) {
                sb.append((CharSequence) strB, i, strB.length());
                break;
            }
            sb.append((CharSequence) strB, i, iL);
            String strSubstring2 = strB.substring(i2, iL2);
            int length = c5911ly1Arr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    c5911ly1 = null;
                    break;
                }
                c5911ly1 = c5911ly1Arr[i3];
                if (AbstractC2894ag3.b(c5911ly1.O, strSubstring2)) {
                    break;
                }
                i3++;
            }
            if (c5911ly1 == null || (strSubstring = (String) c5911ly1.P) == null) {
                strSubstring = strB.substring(iL, iL2 + 2);
            }
            sb.append(strSubstring);
            i = iL2 + 2;
        }
        return sb.toString();
    }

    public final String b(String str) {
        String str2 = (String) this.c.get(str);
        if (str2 != null) {
            return str2;
        }
        throw new IllegalStateException(AbstractC6079mb1.e("agentic rule '", str, "' is not loaded"));
    }

    public final String toString() {
        return "AgenticRules(v" + this.a + "/" + this.b + ", " + this.c.size() + " entries)";
    }
}
