package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: sT1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7653sT1 {
    public static final LQ1 a = new LQ1("\\{\\s*([^\\{\\}\\n]{1,48}?)\\s*\\}");
    public static final LQ1 b = new LQ1("<\\s*([^<>\\n]{1,48}?)\\s*>");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (r1.equals("weekday") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (r1.equals("maheena") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        if (r1.equals("दिनांक") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        if (r1.equals("today") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        if (r1.equals("samay") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r1.equals("month") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
    
        if (r1.equals("dates") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0072, code lost:
    
        if (r1.equals("waqt") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007d, code lost:
    
        if (r1.equals("time") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0087, code lost:
    
        if (r1.equals("date") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0092, code lost:
    
        if (r1.equals("समय") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a1, code lost:
    
        if (r1.equals("दिन") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ab, code lost:
    
        if (r1.equals("din") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b4, code lost:
    
        if (r1.equals("day") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c0, code lost:
    
        if (r1.equals("aaj") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ca, code lost:
    
        if (r1.equals("tarikh") != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d3, code lost:
    
        if (r1.equals("aaj_ki_date") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00dc, code lost:
    
        if (r1.equals("mahina") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00e5, code lost:
    
        if (r1.equals("dinank") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r1.equals("todays_date") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00ef, code lost:
    
        if (r1.equals("tareekh") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00f9, code lost:
    
        if (r1.equals("महीना") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0106, code lost:
    
        if (r1.equals("तारीख") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x010c, code lost:
    
        return defpackage.EnumC7118qT1.O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:?, code lost:
    
        return defpackage.EnumC7118qT1.P;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:?, code lost:
    
        return defpackage.EnumC7118qT1.Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:?, code lost:
    
        return defpackage.EnumC7118qT1.R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        if (r1.equals("abhi_ka_time") == false) goto L79;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.EnumC7118qT1 a(java.lang.String r1) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC7653sT1.a(java.lang.String):qT1");
    }

    public static C7385rT1 b(Map map, Map map2, String str) {
        Set<Map.Entry> setEntrySet = map.entrySet();
        int iF = PU0.f(AbstractC7088qM.r(setEntrySet, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(d((String) entry.getKey()), AbstractC5868ln2.s0((String) entry.getValue()).toString());
        }
        LQ1 lq1 = a;
        if (!lq1.a(str)) {
            lq1 = b;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        return new C7385rT1(lq1.f(str, new C7081qK0(linkedHashMap, linkedHashMap2, map2, 26)), AbstractC6552oM.q0(linkedHashMap2.values()));
    }

    public static boolean c(C9529zT1 c9529zT1, String str) {
        String strD = d(str);
        if (strD.length() == 0) {
            return false;
        }
        List listI = AbstractC6820pM.i(c9529zT1.b, c9529zT1.a, c9529zT1.c);
        ArrayList<String> arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(d((String) it.next()));
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (AbstractC2894ag3.b((String) it2.next(), strD)) {
                    return true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        for (String str2 : arrayList) {
            if (AbstractC5868ln2.x(str2, strD, false) || AbstractC5868ln2.x(strD, str2, false)) {
                return strD.length() >= 3;
            }
        }
        return false;
    }

    public static String d(String str) {
        return AbstractC5868ln2.t0(AbstractC2951au1.g("[^\\p{L}\\p{N}\\p{M}]+", AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), "_"), '_');
    }

    public static List e(String str) {
        LQ1 lq1 = a;
        if (!lq1.a(str)) {
            lq1 = b;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1083Kk0 c1083Kk0 = new C1083Kk0(LQ1.c(lq1, str));
        while (c1083Kk0.hasNext()) {
            String string = AbstractC5868ln2.s0((String) ((C6333nY0) ((C6869pY0) c1083Kk0.next()).a()).get(1)).toString();
            if (string.length() != 0) {
                linkedHashMap.putIfAbsent(d(string), string);
            }
        }
        return AbstractC6552oM.q0(linkedHashMap.values());
    }

    public static String f(String str) {
        String strP0 = AbstractC5868ln2.p0(48, AbstractC5868ln2.t0(AbstractC2951au1.g("[^a-z0-9ऀ-ॿ]+", AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), "-"), '-'));
        return strP0.length() == 0 ? "report" : strP0;
    }
}
