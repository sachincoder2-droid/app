package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: gM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4410gM {
    public static final LQ1 b = new LQ1("^(<{7}|={7}|>{7})", MQ1.MULTILINE);
    public final Context a;

    public C4410gM(Context context) {
        this.a = context;
    }

    public static String g(C4410gM c4410gM, String str, String str2) {
        Object nu1;
        String strL;
        try {
            nu1 = new LQ1(str2, MQ1.IGNORE_CASE);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        LQ1 lq1 = (LQ1) nu1;
        ArrayList arrayList = new ArrayList();
        for (String str3 : h(c4410gM, str)) {
            if (XJ.c(str3) && (strL = c4410gM.l(str, str3)) != null) {
                int i = 0;
                for (Object obj : AbstractC5868ln2.e0(strL, new String[]{"\n"})) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    String str4 = (String) obj;
                    if (arrayList.size() < 40) {
                        if (lq1 != null ? lq1.a(str4) : AbstractC5868ln2.x(str4, str2, true)) {
                            arrayList.add(AbstractC1258Mc0.i(str3, i2, ":", ": ", AbstractC0094Ax.g(str4, 160)));
                        }
                    }
                    i = i2;
                }
            }
        }
        return arrayList.isEmpty() ? "koi match nahi mila." : AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62);
    }

    public static List h(C4410gM c4410gM, String str) {
        File fileD = c4410gM.d(str);
        if (!fileD.isDirectory()) {
            return Q50.O;
        }
        ArrayList arrayList = new ArrayList();
        C2090Uc0 c2090Uc0O = AbstractC3946ed0.o(fileD, 1);
        C8767wd0 c8767wd0 = new C8767wd0(Z42.f(new C2090Uc0(c2090Uc0O.a, c2090Uc0O.b, DG.l0, c2090Uc0O.d, c2090Uc0O.e, c2090Uc0O.f), DG.m0));
        while (c8767wd0.hasNext()) {
            File file = (File) c8767wd0.next();
            if (arrayList.size() < 60) {
                arrayList.add(AbstractC3946ed0.n(file, fileD).getPath().replace('\\', '/'));
            }
        }
        return AbstractC6552oM.j0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:76:0x01f6  */
    public final String a(C3064bK c3064bK) {
        Object next;
        boolean z;
        C0179Bs0 c0179Bs0;
        Object objPrevious;
        boolean zA;
        boolean z2;
        String str;
        Integer numJ;
        int iIntValue;
        String str2;
        Integer numJ2;
        int i = 6;
        LinkedHashMap linkedHashMapS = s(c3064bK.a);
        Iterator it = linkedHashMapS.keySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b((String) next, c3064bK.e));
        String strE = (String) next;
        if (strE == null) {
            Set set = XJ.a;
            strE = XJ.e(AbstractC6552oM.q0(linkedHashMapS.keySet()));
            if (strE == null) {
                return "";
            }
        }
        if (!XJ.b(strE)) {
            return "";
        }
        LQ1 lq1 = C0387Ds0.a;
        String str3 = (String) linkedHashMapS.get(strE);
        if (str3 == null) {
            return "";
        }
        String strC = C0387Ds0.c(str3, linkedHashMapS);
        ArrayList<C0179Bs0> arrayList = new ArrayList();
        String lowerCase = strC.toLowerCase(Locale.ROOT);
        if (!C0387Ds0.e.a(strC)) {
            arrayList.add(new C0179Bs0("no-viewport", "viewport meta tag missing - phone par sab chhota dikhega"));
        }
        MQ1 mq1 = MQ1.IGNORE_CASE;
        Iterator it2 = AbstractC6552oM.l0(Z42.p(Z42.f(Z42.k(LQ1.c(new LQ1("(?<![a-z-])width\\s*:\\s*([0-9][0-9][0-9]+)\\s*px", mq1), strC), C0283Cs0.Q), C0283Cs0.R)), 3).iterator();
        while (it2.hasNext()) {
            arrayList.add(new C0179Bs0("fixed-width", AbstractC1329Mu.g("fixed width: ", ((Number) it2.next()).intValue(), "px - max-width + % use karo")));
        }
        if (!AbstractC5868ln2.x(lowerCase, "@media", false)) {
            arrayList.add(new C0179Bs0("no-media-query", "koi @media breakpoint nahi hai"));
        }
        if (!AbstractC5868ln2.x(lowerCase, "flex", false) && !AbstractC5868ln2.x(lowerCase, "grid", false) && !AbstractC5868ln2.x(lowerCase, "%", false)) {
            arrayList.add(new C0179Bs0("no-fluid-layout", "layout flex/grid/% pe nahi hai - reflow nahi hoga"));
        }
        C1083Kk0 c1083Kk0 = new C1083Kk0(LQ1.c(new LQ1("font-size\\s*:\\s*([0-9]+)\\s*px", mq1), strC));
        while (true) {
            if (!c1083Kk0.hasNext()) {
                z = false;
                break;
            }
            Integer numJ3 = AbstractC7743sn2.j(10, (String) ((C6333nY0) ((C6869pY0) c1083Kk0.next()).a()).get(1));
            if ((numJ3 != null ? numJ3.intValue() : 99) < 12) {
                z = true;
                break;
            }
        }
        if (z) {
            arrayList.add(new C0179Bs0("tiny-text", "12px se chhota text hai - phone par padha nahi jayega"));
        }
        C1083Kk0 c1083Kk1 = new C1083Kk0(LQ1.c(C0387Ds0.h, strC));
        while (true) {
            if (!c1083Kk1.hasNext()) {
                c0179Bs0 = null;
                break;
            }
            C6869pY0 c6869pY0 = (C6869pY0) c1083Kk1.next();
            String str4 = (String) ((C6333nY0) c6869pY0.a()).get(1);
            String strJ0 = AbstractC5868ln2.j0(str4, '}', str4);
            int iO = AbstractC5868ln2.O(2, strJ0, "<style", true);
            if (iO >= 0) {
                String strSubstring = strJ0.substring(iO);
                strJ0 = AbstractC5868ln2.h0(strSubstring, '>', strSubstring);
            }
            if (AbstractC5868ln2.y(strJ0, '<')) {
                strJ0 = AbstractC5868ln2.j0(strJ0, '>', strJ0);
            }
            String string = AbstractC5868ln2.s0(AbstractC5868ln2.k0(strJ0, "*/")).toString();
            String str5 = (String) ((C6333nY0) c6869pY0.a()).get(2);
            if (string.length() != 0 && !AbstractC8011tn2.u(string, "@", false)) {
                List listD0 = AbstractC5868ln2.d0(string, new char[]{','}, 0, i);
                if (listD0.isEmpty()) {
                    z2 = true;
                    break;
                }
                Iterator it3 = listD0.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z2 = true;
                        break;
                    }
                    String string2 = AbstractC5868ln2.s0((String) it3.next()).toString();
                    if (AbstractC5868ln2.x(string2, "::", false)) {
                        zA = false;
                    } else {
                        char[] cArr = new char[i];
                        // fill-array-data instruction
                        cArr[0] = ' ';
                        cArr[1] = '>';
                        cArr[2] = '+';
                        cArr[3] = '~';
                        cArr[4] = '\t';
                        cArr[5] = '\n';
                        List listD1 = AbstractC5868ln2.d0(string2, cArr, 0, i);
                        ListIterator listIterator = listD1.listIterator(listD1.size());
                        do {
                            if (!listIterator.hasPrevious()) {
                                objPrevious = null;
                                break;
                            }
                            objPrevious = listIterator.previous();
                        } while (!(!AbstractC8011tn2.o((String) objPrevious)));
                        String str6 = (String) objPrevious;
                        if (str6 == null) {
                            zA = false;
                        } else {
                            zA = C0387Ds0.i.a(str6);
                        }
                    }
                    if (zA) {
                        z2 = false;
                        break;
                    }
                }
                if (z2) {
                    continue;
                } else {
                    C6869pY0 c6869pY0A = AbstractC3697dg3.a(C0387Ds0.a("(?:min-)?height").O.matcher(str5), 0, str5);
                    if (c6869pY0A != null && (str = (String) ((C6333nY0) c6869pY0A.a()).get(1)) != null && (numJ = AbstractC7743sn2.j(10, str)) != null) {
                        int iIntValue2 = numJ.intValue();
                        if (iIntValue2 < 28) {
                            C8767wd0 c8767wd0 = new C8767wd0(Z42.k(LQ1.c(C0387Ds0.a("padding-(?:top|bottom)"), str5), C0283Cs0.S));
                            int iIntValue3 = 0;
                            while (c8767wd0.hasNext()) {
                                iIntValue3 = ((Number) c8767wd0.next()).intValue() + iIntValue3;
                            }
                            Integer numValueOf = Integer.valueOf(iIntValue3);
                            if (!(iIntValue3 > 0)) {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                C6869pY0 c6869pY0A2 = AbstractC3697dg3.a(C0387Ds0.a("padding").O.matcher(str5), 0, str5);
                                iIntValue = (c6869pY0A2 == null || (str2 = (String) ((C6333nY0) c6869pY0A2.a()).get(1)) == null || (numJ2 = AbstractC7743sn2.j(10, str2)) == null) ? 0 : numJ2.intValue() * 2;
                            }
                            int i2 = iIntValue + iIntValue2;
                            if (i2 < 28) {
                                c0179Bs0 = new C0179Bs0("small-tap-target", AbstractC3708dj.l(AbstractC1329Mu.l("'", iIntValue2, AbstractC5868ln2.p0(40, string), "' ki height ", "px hai (padding ke saath "), i2, "px) - thumb ke liye 28px chahiye. Isi selector me min-height 28px do."));
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i = 6;
                }
            }
        }
        if (c0179Bs0 != null) {
            arrayList.add(c0179Bs0);
        }
        if (AbstractC5868ln2.x(lowerCase, "<img", false) && !AbstractC5868ln2.x(lowerCase, "max-width", false)) {
            arrayList.add(new C0179Bs0("img-overflow", "img ke liye max-width:100% nahi hai - image page se bahar niklegi"));
        }
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder("MOBILE CHECK - ye galtiyan mili hain, inhe theek karo:\n");
        for (C0179Bs0 c0179Bs1 : arrayList) {
            sb.append("- [");
            sb.append(c0179Bs1.a);
            sb.append("] ");
            sb.append(c0179Bs1.b);
            sb.append('\n');
        }
        return sb.toString();
    }

    public final File b(C3064bK c3064bK) {
        Object next;
        Object nu1;
        String str = c3064bK.a;
        LinkedHashMap linkedHashMapS = s(str);
        Iterator it = linkedHashMapS.keySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b((String) next, c3064bK.e));
        String strE = (String) next;
        if (strE == null) {
            Set set = XJ.a;
            strE = XJ.e(AbstractC6552oM.q0(linkedHashMapS.keySet()));
            if (strE == null) {
                return null;
            }
        }
        if (!XJ.b(strE)) {
            return null;
        }
        LQ1 lq1 = C0387Ds0.a;
        String str2 = (String) linkedHashMapS.get(strE);
        if (str2 == null) {
            return null;
        }
        String strC = C0387Ds0.c(str2, linkedHashMapS);
        File file = new File(j(str), "preview.html");
        try {
            AbstractC3946ed0.q(file, strC);
            nu1 = file;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (File) (nu1 instanceof NU1 ? null : nu1);
    }

    public final C3064bK c(String str, String str2) throws JSONException {
        String strG = XJ.g(str);
        C3064bK c3064bKI = i(strG);
        if (c3064bKI != null) {
            return c3064bKI;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = AbstractC5868ln2.s0(str).toString();
        C3064bK c3064bK = new C3064bK(jCurrentTimeMillis, jCurrentTimeMillis, strG, AbstractC8011tn2.o(string) ? strG : string, str2);
        d(strG).mkdirs();
        r(c3064bK);
        return c3064bK;
    }

    public final File d(String str) {
        File file = new File(this.a.getExternalFilesDir(null), "code");
        file.mkdirs();
        return new File(file, str);
    }

    public final C3064bK e(String str) {
        YL ylF = f(str);
        XL xl = ylF instanceof XL ? (XL) ylF : null;
        if (xl != null) {
            return xl.a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006a  */
    public final YL f(String str) {
        Object next;
        Object next2;
        Set set;
        Object hj;
        int i;
        int i2 = 1;
        List<C3064bK> listK = k();
        boolean zIsEmpty = listK.isEmpty();
        WL wl = WL.a;
        if (zIsEmpty) {
            return wl;
        }
        int iF = PU0.f(AbstractC7088qM.r(listK, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
        for (Object obj : listK) {
            linkedHashMap.put(((C3064bK) obj).a, obj);
        }
        Set set2 = IJ.a;
        ArrayList<EJ> arrayList = new ArrayList(AbstractC7088qM.r(listK, 10));
        for (C3064bK c3064bK : listK) {
            arrayList.add(new EJ(c3064bK.a, c3064bK.b));
        }
        boolean zIsEmpty2 = arrayList.isEmpty();
        GJ gj = GJ.b;
        if (zIsEmpty2) {
            hj = gj;
        } else {
            String string = AbstractC5868ln2.s0(str).toString();
            if (string.length() == 0) {
                hj = gj;
            } else {
                String strG = XJ.g(string);
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC2894ag3.b(((EJ) next).a, strG));
                EJ ej = (EJ) next;
                if (ej != null) {
                    hj = new HJ(ej.a, true);
                } else {
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!AbstractC8011tn2.n(AbstractC5868ln2.s0(((EJ) next2).b).toString(), string));
                    EJ ej2 = (EJ) next2;
                    if (ej2 != null) {
                        hj = new HJ(ej2.a, true);
                    } else {
                        char c = '-';
                        int i3 = 6;
                        List listD0 = AbstractC5868ln2.d0(strG, new char[]{'-'}, 0, 6);
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it3 = listD0.iterator();
                        while (true) {
                            boolean zHasNext = it3.hasNext();
                            set = IJ.a;
                            if (!zHasNext) {
                                break;
                            }
                            Object next3 = it3.next();
                            String str2 = (String) next3;
                            if (str2.length() >= 3 && !set.contains(str2) && !IJ.b.contains(str2)) {
                                arrayList2.add(next3);
                            }
                        }
                        List<String> listC = AbstractC6552oM.C(arrayList2);
                        if (listC.isEmpty()) {
                            hj = gj;
                        } else {
                            int iMax = Math.max(1, (listC.size() / 2) + 1);
                            ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                            for (EJ ej3 : arrayList) {
                                String str3 = ej3.a;
                                char[] cArr = new char[i2];
                                cArr[0] = c;
                                List listD1 = AbstractC5868ln2.d0(str3, cArr, 0, i3);
                                Set set3 = XJ.a;
                                String strG2 = XJ.g(ej3.b);
                                char[] cArr2 = new char[i2];
                                cArr2[0] = c;
                                ArrayList arrayListC0 = AbstractC6552oM.c0(AbstractC5868ln2.d0(strG2, cArr2, 0, i3), listD1);
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj2 : arrayListC0) {
                                    String str4 = (String) obj2;
                                    if (str4.length() >= 3 && !set.contains(str4)) {
                                        arrayList4.add(obj2);
                                    }
                                }
                                List listC2 = AbstractC6552oM.C(arrayList4);
                                if (listC.isEmpty()) {
                                    i = 0;
                                } else {
                                    i = 0;
                                    for (String str5 : listC) {
                                        if (!listC2.isEmpty()) {
                                            Iterator it4 = listC2.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    String str6 = (String) it4.next();
                                                    if (AbstractC2894ag3.b(str6, str5) || AbstractC8011tn2.u(str6, str5, false) || AbstractC8011tn2.u(str5, str6, false)) {
                                                        i++;
                                                        if (i < 0) {
                                                            AbstractC6820pM.p();
                                                            throw null;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                arrayList3.add(new C5911ly1(ej3, Integer.valueOf(i)));
                                i2 = 1;
                                c = '-';
                                i3 = 6;
                            }
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj3 : arrayList3) {
                                if (((Number) ((C5911ly1) obj3).P).intValue() >= iMax) {
                                    arrayList5.add(obj3);
                                }
                            }
                            List listK0 = AbstractC6552oM.k0(arrayList5, new C8751wa(23));
                            if (listK0.isEmpty()) {
                                hj = gj;
                            } else {
                                int iIntValue = ((Number) ((C5911ly1) AbstractC6552oM.I(listK0)).P).intValue();
                                ArrayList arrayList6 = new ArrayList();
                                for (Object obj4 : listK0) {
                                    if (((Number) ((C5911ly1) obj4).P).intValue() == iIntValue) {
                                        arrayList6.add(obj4);
                                    }
                                }
                                if (arrayList6.size() > 1) {
                                    ArrayList arrayList7 = new ArrayList(AbstractC7088qM.r(arrayList6, 10));
                                    Iterator it5 = arrayList6.iterator();
                                    while (it5.hasNext()) {
                                        arrayList7.add(((EJ) ((C5911ly1) it5.next()).O).a);
                                    }
                                    hj = new FJ(arrayList7);
                                } else {
                                    hj = new HJ(((EJ) ((C5911ly1) AbstractC6552oM.I(listK0)).O).a, false);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (hj instanceof HJ) {
            HJ hj2 = (HJ) hj;
            C3064bK c3064bK2 = (C3064bK) linkedHashMap.get(hj2.b);
            return c3064bK2 != null ? new XL(c3064bK2, hj2.c) : wl;
        }
        if (!(hj instanceof FJ)) {
            if (hj.equals(gj)) {
                return wl;
            }
            throw new C6288nN();
        }
        ArrayList arrayList8 = new ArrayList();
        Iterator it6 = ((FJ) hj).b.iterator();
        while (it6.hasNext()) {
            C3064bK c3064bK3 = (C3064bK) linkedHashMap.get((String) it6.next());
            if (c3064bK3 != null) {
                arrayList8.add(c3064bK3);
            }
        }
        return new VL(arrayList8);
    }

    public final C3064bK i(String str) {
        Object nu1;
        File file = new File(j(str), "project.json");
        if (!file.exists()) {
            return null;
        }
        try {
            nu1 = Ih3.e(new JSONObject(AbstractC3946ed0.m(file)));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (C3064bK) (nu1 instanceof NU1 ? null : nu1);
    }

    public final File j(String str) {
        File file = new File(d(str), ".maya");
        file.mkdirs();
        return file;
    }

    public final List k() {
        File[] fileArrListFiles;
        Context context = this.a;
        File file = new File(context.getExternalFilesDir(null), "websites");
        if (file.isDirectory() && (fileArrListFiles = file.listFiles(new TL(1))) != null) {
            for (File file2 : fileArrListFiles) {
                File file3 = new File(file2, "index.html");
                if (file3.isFile()) {
                    Set set = XJ.a;
                    String strG = XJ.g(file2.getName());
                    if (!new File(j(strG), "project.json").exists()) {
                        try {
                            d(strG).mkdirs();
                            AbstractC3946ed0.q(new File(d(strG), "index.html"), AbstractC3946ed0.m(file3));
                            long jLastModified = file3.lastModified();
                            Long lValueOf = Long.valueOf(jLastModified);
                            if (jLastModified <= 0) {
                                lValueOf = null;
                            }
                            long jLongValue = lValueOf != null ? lValueOf.longValue() : System.currentTimeMillis();
                            r(new C3064bK(jLongValue, jLongValue, strG, file2.getName().replace('-', ' '), "Purani website (Maya ke pehle version se)."));
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        }
        File file4 = new File(context.getExternalFilesDir(null), "code");
        file4.mkdirs();
        File[] fileArrListFiles2 = file4.listFiles(new TL(0));
        if (fileArrListFiles2 == null) {
            return Q50.O;
        }
        ArrayList arrayList = new ArrayList();
        for (File file5 : fileArrListFiles2) {
            C3064bK c3064bKI = i(file5.getName());
            if (c3064bKI != null) {
                arrayList.add(c3064bKI);
            }
        }
        return AbstractC6552oM.k0(arrayList, new C8751wa(24));
    }

    public final String l(String str, String str2) {
        InterfaceC3874eM interfaceC3874eMM = m(str, str2);
        C3072bM c3072bM = interfaceC3874eMM instanceof C3072bM ? (C3072bM) interfaceC3874eMM : null;
        if (c3072bM != null) {
            return c3072bM.a;
        }
        return null;
    }

    public final InterfaceC3874eM m(String str, String str2) {
        Object nu1;
        String strF = XJ.f(str2);
        ZL zl = ZL.a;
        if (strF == null) {
            return zl;
        }
        File file = new File(d(str), strF);
        if (!file.isFile()) {
            return zl;
        }
        if (!XJ.c(strF)) {
            return C2804aM.a;
        }
        long length = file.length();
        if (length > 400000) {
            return new C3339cM(length);
        }
        try {
            nu1 = new C3072bM(AbstractC3946ed0.m(file));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            String message = thA.getMessage();
            if (message == null) {
                message = thA.getClass().getSimpleName();
            }
            nu1 = new C3607dM(message);
        }
        return (InterfaceC3874eM) nu1;
    }

    public final String n(int i, int i2, String str, String str2) {
        String strL = l(str, str2);
        if (strL == null) {
            return null;
        }
        List listE0 = AbstractC5868ln2.e0(strL, new String[]{"\n"});
        int i3 = 0;
        int i4 = AbstractC9316yf3.i(i - 1, 0, Math.max(0, listE0.size() - 1));
        List listSubList = listE0.subList(i4, AbstractC9316yf3.i(i2, i4 + 1, listE0.size()));
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listSubList, 10));
        for (Object obj : listSubList) {
            int i5 = i3 + 1;
            if (i3 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            arrayList.add((i3 + i4 + 1) + ": " + ((String) obj));
            i3 = i5;
        }
        return AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62);
    }

    public final String o(String str, String str2, String str3) {
        LQ1 lq1 = b;
        int iE = Z42.e(LQ1.c(lq1, str3));
        String strL = l(str, str2);
        if (strL == null) {
            strL = "";
        }
        if (iE > Z42.e(LQ1.c(lq1, strL))) {
            return str2.concat(": is write se file me SEARCH/REPLACE marker (saat < ya = ya > wali line) BADH jaate. Block ke ANDAR dobara block mat likho - replace section me sirf asli code hona chahiye. (Marker HATANA allowed hai - jitne file me hain usse zyada mat banao.)");
        }
        if (str3.length() > 400000) {
            return AbstractC0707Gu0.l(str3.length(), str2, ": content bahut bada hai (", " characters, limit 400000). Chhoti files me todo.");
        }
        return h(this, str).size() >= 60 ? str2.concat(": is project me 60 se zyada file nahi ban sakti.") : str2.concat(": save nahi hui (storage ya path ka issue).");
    }

    public final ArrayList p(String str) {
        List listH = h(this, str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (XJ.c((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String strQ = q(str, (String) it.next());
            if (strQ != null) {
                arrayList2.add(strQ);
            }
        }
        return arrayList2;
    }

    public final String q(String str, String str2) {
        String strL;
        DJ dj;
        String strF = XJ.f(str2);
        if (strF == null || (strL = l(str, strF)) == null) {
            return null;
        }
        HE2 he2R = AbstractC5868ln2.R(strL);
        Iterator it = he2R.a.iterator();
        while (true) {
            if (it.hasNext()) {
                if (AbstractC8011tn2.u((String) he2R.b.k(it.next()), "<<<<<<<", false)) {
                    List<String> listE0 = AbstractC5868ln2.e0(AbstractC8011tn2.r(strL, "\r\n", "\n", false), new String[]{"\n"});
                    ArrayList arrayList = new ArrayList(listE0.size());
                    boolean z = false;
                    boolean z2 = false;
                    int i = 0;
                    int i2 = 0;
                    for (String str3 : listE0) {
                        if (AbstractC8011tn2.u(str3, "<<<<<<<", false)) {
                            if (z || z2) {
                                i++;
                            }
                            z = true;
                        } else if (z && AbstractC8011tn2.u(str3, "=======", false)) {
                            z2 = true;
                            z = false;
                        } else if (z2 && AbstractC8011tn2.u(str3, ">>>>>>>", false)) {
                            i++;
                        } else if (z2) {
                            arrayList.add(str3);
                        } else if (!z) {
                            if (AbstractC8011tn2.u(str3, "=======", false) || AbstractC8011tn2.u(str3, ">>>>>>>", false)) {
                                i2++;
                            } else {
                                arrayList.add(str3);
                            }
                        }
                        z2 = false;
                    }
                    if (z || z2) {
                        i++;
                    }
                    if (i != 0 || i2 != 0) {
                        dj = new DJ(AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62), i, i2);
                        break;
                    }
                }
            }
            dj = null;
            break;
        }
        if (dj == null || !u(str, strF, dj.a)) {
            return null;
        }
        StringBuilder sbI = AbstractC6079mb1.i(strF, ": ");
        int i3 = dj.b;
        if (i3 > 0) {
            sbI.append(i3);
            sbI.append(" leftover SEARCH/REPLACE block");
            if (i3 > 1) {
                sbI.append('s');
            }
            sbI.append(" collapsed (REPLACE half kept)");
        }
        int i4 = dj.c;
        if (i4 > 0) {
            if (i3 > 0) {
                sbI.append(", ");
            }
            sbI.append(i4);
            sbI.append(" stray marker line");
            if (i4 > 1) {
                sbI.append('s');
            }
            sbI.append(" removed");
        }
        return sbI.toString();
    }

    public final void r(C3064bK c3064bK) throws JSONException {
        List list = c3064bK.l;
        C3064bK c3064bKA = list.size() <= 40 ? c3064bK : C3064bK.a(c3064bK, null, null, null, 0L, null, null, null, null, AbstractC6552oM.m0(40, list), null, 6143);
        String str = c3064bK.a;
        j(str);
        File file = new File(j(str), "project.json");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("slug", c3064bKA.a);
        jSONObject.put("name", c3064bKA.b);
        jSONObject.put("brief", c3064bKA.c);
        jSONObject.put("kind", c3064bKA.d);
        jSONObject.put("entry", c3064bKA.e);
        jSONObject.put("createdAt", c3064bKA.f);
        jSONObject.put("updatedAt", c3064bKA.g);
        jSONObject.put("githubRepo", c3064bKA.h);
        jSONObject.put("githubUrl", c3064bKA.i);
        jSONObject.put("siteName", c3064bKA.j);
        jSONObject.put("siteUrl", c3064bKA.k);
        JSONArray jSONArray = new JSONArray();
        for (C2796aK c2796aK : c3064bKA.l) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("at", c2796aK.a);
            jSONObject2.put("request", c2796aK.b);
            jSONObject2.put("summary", c2796aK.c);
            jSONObject2.put("ok", c2796aK.d);
            jSONObject2.put("filesTouched", c2796aK.e);
            jSONObject2.put("turns", c2796aK.f);
            jSONObject2.put("brainNote", c2796aK.g);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("revisions", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        for (ZJ zj : c3064bKA.m) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("at", zj.a);
            jSONObject3.put("liked", zj.b);
            jSONObject3.put("text", zj.c);
            jSONArray2.put(jSONObject3);
        }
        jSONObject.put("feedback", jSONArray2);
        AbstractC3946ed0.q(file, jSONObject.toString(2));
    }

    public final LinkedHashMap s(String str) {
        String strL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long length = 0;
        for (String str2 : h(this, str)) {
            if (XJ.c(str2) && (strL = l(str, str2)) != null) {
                length += (long) strL.length();
                if (length > 1200000) {
                    break;
                }
                linkedHashMap.put(str2, strL);
            }
        }
        return linkedHashMap;
    }

    public final ArrayList t() {
        Object nu1;
        YJ yj;
        List<C3064bK> listK = k();
        ArrayList arrayList = new ArrayList();
        for (C3064bK c3064bK : listK) {
            try {
                MK mk = new MK(new File(j(c3064bK.a), "session.json"));
                synchronized (mk.b) {
                    try {
                        nu1 = mk.d();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                nu1 = new NU1(th2);
            }
            C4142fM c4142fM = null;
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            LK lk = (LK) nu1;
            if (lk != null && (yj = lk.g) != null && !yj.f()) {
                c4142fM = new C4142fM(c3064bK, yj, (yj.f() || AbstractC2894ag3.b(lk.h, "user")) ? false : true);
            }
            if (c4142fM != null) {
                arrayList.add(c4142fM);
            }
        }
        return arrayList;
    }

    public final boolean u(String str, String str2, String str3) {
        Object nu1;
        String strF = XJ.f(str2);
        if (strF == null || str3.length() > 400000) {
            return false;
        }
        String strL = l(str, strF);
        if (strL == null) {
            strL = "";
        }
        LQ1 lq1 = b;
        if (Z42.e(LQ1.c(lq1, str3)) > Z42.e(LQ1.c(lq1, strL))) {
            return false;
        }
        if (h(this, str).size() >= 60 && l(str, strF) == null) {
            return false;
        }
        File file = new File(d(str), strF);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        try {
            AbstractC3946ed0.q(file, str3);
            nu1 = Boolean.TRUE;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }
}
