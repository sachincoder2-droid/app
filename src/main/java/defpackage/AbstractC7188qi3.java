package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: qi3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7188qi3 {
    public static C6986pz0 a;

    public static final C6986pz0 a() {
        C6986pz0 c6986pz0 = a;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Shield", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        C0724Gy1 c0724Gy1D = NK.d(11.3f, 2.26f, -6.0f, 2.25f);
        c0724Gy1D.c(4.52f, 4.81f, 4.0f, 5.55f, 4.0f, 6.39f);
        c0724Gy1D.m(4.7f);
        c0724Gy1D.d(0.0f, 4.83f, 3.13f, 9.37f, 7.43f, 10.75f);
        c0724Gy1D.d(0.37f, 0.12f, 0.77f, 0.12f, 1.14f, 0.0f);
        c0724Gy1D.d(4.3f, -1.38f, 7.43f, -5.91f, 7.43f, -10.75f);
        c0724Gy1D.m(-4.7f);
        c0724Gy1D.d(0.0f, -0.83f, -0.52f, -1.58f, -1.3f, -1.87f);
        c0724Gy1D.h(-6.0f, -2.25f);
        c0724Gy1D.c(12.25f, 2.09f, 11.75f, 2.09f, 11.3f, 2.26f);
        c0724Gy1D.b();
        C6450nz0.a(c6450nz0, c0724Gy1D.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        a = c6986pz0B;
        return c6986pz0B;
    }

    public static String b(String str) {
        List listS = AbstractC5868ln2.S(str);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listS, 10));
        Iterator it = listS.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return AbstractC6552oM.Q(arrayList2, " / ", null, null, null, 62);
    }

    public static void c(StringBuilder sb, String str, String str2) {
        String strB = b(str2);
        if (strB.length() > 0) {
            AbstractC0707Gu0.p(sb, "- ", str, ": ", strB);
            sb.append('\n');
        }
    }

    public static String d(String str, List list) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(b(str));
        sb.append('\n');
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            XS xs = (XS) obj;
            sb.append("## ");
            sb.append(i2);
            sb.append(". ");
            sb.append(xs.c.P);
            sb.append(" - ");
            sb.append(xs.d.P);
            String str2 = xs.m;
            if (!AbstractC8011tn2.o(str2)) {
                sb.append(" (");
                sb.append(b(str2));
                sb.append(')');
            }
            sb.append('\n');
            c(sb, "Title", xs.e);
            c(sb, "Hook", xs.f);
            for (GY1 gy1 : xs.l) {
                String str3 = gy1.b;
                String str4 = gy1.c;
                String strConcat = AbstractC8011tn2.o(str4) ? "" : "Text: ".concat(str4);
                String str5 = gy1.d;
                List listI = AbstractC6820pM.i(str3, strConcat, AbstractC8011tn2.o(str5) ? "" : "VO: ".concat(str5));
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listI) {
                    if (!AbstractC8011tn2.o((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                String strQ = AbstractC6552oM.Q(arrayList, " / ", null, null, null, 62);
                String str6 = gy1.a;
                c(sb, AbstractC8011tn2.o(str6) ? "Scene" : "Scene ".concat(str6), strQ);
            }
            int i3 = 0;
            for (Object obj3 : xs.k) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                C9568zc2 c9568zc2 = (C9568zc2) obj3;
                String strJ = AbstractC6494o8.j("Slide ", i4);
                boolean zO = AbstractC8011tn2.o(c9568zc2.b);
                String string = c9568zc2.a;
                if (!zO) {
                    StringBuilder sbI = AbstractC6079mb1.i(string, " - ");
                    sbI.append(c9568zc2.b);
                    string = sbI.toString();
                }
                c(sb, strJ, string);
                i3 = i4;
            }
            c(sb, "Caption", xs.g);
            c(sb, "Body", AbstractC5868ln2.p0(600, xs.j));
            c(sb, "CTA", xs.i);
            if (!xs.h.isEmpty()) {
                c(sb, "Hashtags", AbstractC6552oM.Q(xs.h, " ", null, null, null, 62));
            }
            i = i2;
        }
        sb.append("---\n## Note\n- ");
        sb.append("Ye AI suggestion hai - approve karne ke baad hi schedule ya publish hoga.");
        sb.append('\n');
        return sb.toString();
    }
}
