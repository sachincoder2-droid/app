package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ig3 {
    public static final String a(I i, Set set, C4105fC2 c4105fC2) throws Throwable {
        return i.k(c4105fC2) + (set.contains(c4105fC2.a) ? "  [PEHLE SE HAI: seedha call karo, run_tool nahi]" : "");
    }

    public static float b(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = (((((f3 * f6) + ((f2 * f5) + (f * f4))) - (f4 * f5)) - (f2 * f3)) - (f * f6)) * 0.5f;
        return f7 < 0.0f ? -f7 : f7;
    }

    public static List c(int i, String str) {
        Integer numF = f(str);
        if (numF == null) {
            return Q50.O;
        }
        int iIntValue = numF.intValue();
        int i2 = 32 - AbstractC9316yf3.i(i, 24, 30);
        int i3 = 1 << i2;
        int i4 = ((-1) << i2) & iIntValue;
        ZB0 zb0O = AbstractC9316yf3.o(1, i3 - 1);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
        YB0 it = zb0O.iterator();
        while (it.Q) {
            arrayList.add(Integer.valueOf(it.a() + i4));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Number) obj).intValue() != iIntValue) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            int iIntValue2 = ((Number) it2.next()).intValue();
            arrayList3.add(((iIntValue2 >>> 24) & 255) + "." + ((iIntValue2 >>> 16) & 255) + "." + ((iIntValue2 >>> 8) & 255) + "." + (iIntValue2 & 255));
        }
        return arrayList3;
    }

    public static float d(float f, float f2, float f3, float f4) {
        return (f * f4) - (f2 * f3);
    }

    public static SV2 e(Context context) {
        Object nu1;
        List listM0;
        try {
            nu1 = context.getApplicationContext().getSharedPreferences("maya_barge_words_only", 0).getString("state", null);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str = (String) nu1;
        if (str == null || AbstractC8011tn2.o(str)) {
            return null;
        }
        List listD0 = AbstractC5868ln2.d0(str, new char[]{';'}, 0, 6);
        if (listD0.size() != 8 || !AbstractC2894ag3.b(listD0.get(0), "1")) {
            return null;
        }
        try {
            if (((CharSequence) listD0.get(7)).length() == 0) {
                listM0 = Q50.O;
            } else {
                List listD1 = AbstractC5868ln2.d0((CharSequence) listD0.get(7), new char[]{','}, 0, 6);
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD1, 10));
                Iterator it = listD1.iterator();
                while (it.hasNext()) {
                    List listD2 = AbstractC5868ln2.d0((String) it.next(), new char[]{'.'}, 0, 6);
                    if (listD2.size() != 3) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    arrayList.add(new RV2(Integer.parseInt((String) listD2.get(0)), Integer.parseInt((String) listD2.get(1)), AbstractC2894ag3.b(listD2.get(2), "1")));
                }
                listM0 = AbstractC6552oM.m0(6, arrayList);
            }
            List list = listM0;
            boolean zB = AbstractC2894ag3.b(listD0.get(1), "1");
            long j = Long.parseLong((String) listD0.get(2));
            int i = Integer.parseInt((String) listD0.get(3));
            int i2 = i < 0 ? 0 : i;
            int i3 = Integer.parseInt((String) listD0.get(4));
            int i4 = i3 < 0 ? 0 : i3;
            float f = AbstractC2894ag3.b(listD0.get(5), "-") ? Float.NaN : Float.parseFloat((String) listD0.get(5));
            int i5 = Integer.parseInt((String) listD0.get(6));
            return new SV2(zB, j, i2, i4, f, i5 < 0 ? 0 : i5, list);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Integer f(String str) {
        int iIntValue;
        int i = 0;
        List<String> listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(str).toString(), new char[]{'.'}, 0, 6);
        if (listD0.size() != 4) {
            return null;
        }
        for (String str2 : listD0) {
            Integer numJ = AbstractC7743sn2.j(10, str2);
            if (numJ == null || (iIntValue = numJ.intValue()) < 0 || iIntValue >= 256 || str2.length() > 3) {
                return null;
            }
            i = (i << 8) | iIntValue;
        }
        return Integer.valueOf(i);
    }
}
