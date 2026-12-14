package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: wg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8784wg2 {
    public static final LQ1 a = new LQ1("[\\s\\-_&.,'+]+");
    public static final LQ1 b = new LQ1("sa+n?p");
    public static final LQ1 c = new LQ1("s(ee|i)d?h?i");

    public static boolean a(String str) {
        String strG = a.g(str.toLowerCase(Locale.ROOT), "");
        if (strG.equals("snakes") || AbstractC5868ln2.x(strG, "snake", false) || AbstractC5868ln2.x(strG, "साँप", false) || AbstractC5868ln2.x(strG, "सांप", false) || AbstractC5868ln2.x(strG, "सीढ़ी", false) || AbstractC5868ln2.x(strG, "सीढी", false)) {
            return true;
        }
        return b.a(strG) && c.a(strG);
    }

    public static Integer b(FW1 fw1) {
        ArrayList arrayList = new ArrayList();
        List list = fw1.c;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer numD = d(((C8201uW1) it.next()).c);
            if (numD != null) {
                arrayList.add(numD);
            }
        }
        Set setT0 = AbstractC6552oM.t0(arrayList);
        int size = list.size();
        if (2 > size || size >= 5 || !setT0.equals(AbstractC6552oM.t0(AbstractC9316yf3.o(0, size)))) {
            return null;
        }
        return Integer.valueOf(size);
    }

    public static Integer c(String str) {
        Object nu1;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null) {
            return null;
        }
        Object objOpt = jSONObject.opt("roll");
        Number number = objOpt instanceof Number ? (Number) objOpt : null;
        if (number == null) {
            return null;
        }
        double dDoubleValue = number.doubleValue();
        if (dDoubleValue != Math.floor(dDoubleValue)) {
            return null;
        }
        int i = (int) dDoubleValue;
        Integer numValueOf = Integer.valueOf(i);
        if (1 > i || i >= 7) {
            return null;
        }
        return numValueOf;
    }

    public static Integer d(String str) {
        int iIntValue;
        Integer numJ = AbstractC7743sn2.j(10, AbstractC5868ln2.s0(str).toString());
        if (numJ == null || (iIntValue = numJ.intValue()) < 0 || iIntValue >= 4) {
            return null;
        }
        return numJ;
    }
}
