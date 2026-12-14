package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class Gf3 {
    public static C6986pz0 a;
    public static C6986pz0 b;

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    public static ArrayList a(ArrayList arrayList) {
        C7638sP2 c7638sP2;
        Float fD;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            int i3 = i2;
            for (int size2 = arrayList.size(); i3 < size2; size2 = size2) {
                C7370rP2 c7370rP2 = (C7370rP2) arrayList.get(i);
                C7370rP2 c7370rP3 = (C7370rP2) arrayList.get(i3);
                C7638sP2 c7638sP3 = null;
                if (!AbstractC2894ag3.b(c7370rP2.a, c7370rP3.a) && AbstractC2894ag3.b(c7370rP2.e, c7370rP3.e)) {
                    List list = c7370rP2.f;
                    List list2 = c7370rP3.f;
                    Float fD2 = d(list, list2);
                    C5911ly1 c5911ly1 = (fD2 == null || (fD = d(list2, list)) == null) ? null : new C5911ly1(fD2, fD);
                    if (c5911ly1 != null) {
                        float fFloatValue = ((Number) c5911ly1.O).floatValue();
                        float fFloatValue2 = ((Number) c5911ly1.P).floatValue();
                        if (fFloatValue >= 0.7999f && fFloatValue2 >= 0.7999f) {
                            long j = c7370rP2.g;
                            if (j > 0) {
                                long j2 = c7370rP3.g;
                                if (j2 <= 0 || j == j2) {
                                    if (i <= i3) {
                                        c7638sP2 = new C7638sP2(c7370rP2, c7370rP3, fFloatValue, fFloatValue2);
                                    } else {
                                        c7638sP2 = new C7638sP2(c7370rP3, c7370rP2, fFloatValue2, fFloatValue);
                                    }
                                } else if (j < j2) {
                                    c7638sP2 = new C7638sP2(c7370rP2, c7370rP3, fFloatValue, fFloatValue2);
                                } else {
                                    c7638sP2 = new C7638sP2(c7370rP3, c7370rP2, fFloatValue2, fFloatValue);
                                }
                                c7638sP3 = c7638sP2;
                            } else {
                                if (i <= i3) {
                                    c7638sP2 = new C7638sP2(c7370rP2, c7370rP3, fFloatValue, fFloatValue2);
                                } else {
                                    c7638sP2 = new C7638sP2(c7370rP3, c7370rP2, fFloatValue2, fFloatValue);
                                }
                                c7638sP3 = c7638sP2;
                            }
                        }
                    }
                }
                if (c7638sP3 != null) {
                    arrayList2.add(c7638sP3);
                }
                i3++;
                i2 = i2;
            }
            i = i2;
        }
        return arrayList2;
    }

    public static C7638sP2 b(ArrayList arrayList, String str, String str2, ArrayList arrayList2) {
        Float fD;
        C7370rP2 c7370rP2 = new C7370rP2("", str2, "", 0, str, arrayList, 0L);
        Iterator it = arrayList2.iterator();
        C7638sP2 c7638sP2 = null;
        while (it.hasNext()) {
            C7370rP2 c7370rP3 = (C7370rP2) it.next();
            if (!c(c7370rP3.b, str2) && AbstractC2894ag3.b(c7370rP3.e, str)) {
                List list = c7370rP3.f;
                Float fD2 = d(arrayList, list);
                C5911ly1 c5911ly1 = (fD2 == null || (fD = d(list, arrayList)) == null) ? null : new C5911ly1(fD2, fD);
                if (c5911ly1 != null) {
                    float fFloatValue = ((Number) c5911ly1.O).floatValue();
                    float fFloatValue2 = ((Number) c5911ly1.P).floatValue();
                    if (fFloatValue >= 0.7999f && fFloatValue2 >= 0.7999f) {
                        C7638sP2 c7638sP3 = new C7638sP2(c7370rP3, c7370rP2, fFloatValue2, fFloatValue);
                        if (c7638sP2 == null || c7638sP3.b() > c7638sP2.b()) {
                            c7638sP2 = c7638sP3;
                        }
                    }
                }
            }
        }
        return c7638sP2;
    }

    public static boolean c(String str, String str2) {
        return AbstractC8011tn2.n(AbstractC5868ln2.s0(str).toString(), AbstractC5868ln2.s0(str2).toString()) && (AbstractC8011tn2.o(str) ^ true);
    }

    public static Float d(List list, List list2) {
        int i;
        if (!list.isEmpty() && !list2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                float[] fArr = (float[]) next;
                if (((fArr.length == 0 ? 1 : 0) ^ 1) != 0 && !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((float[]) it2.next()).length == fArr.length) {
                            arrayList.add(next);
                            break;
                        }
                    }
                }
            }
            if (!arrayList.isEmpty() && arrayList.size() >= Math.min(2, list.size())) {
                if (!arrayList.isEmpty()) {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (C6536oI.y((float[]) it3.next(), list2, 0.6f) && (i = i + 1) < 0) {
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                }
                return Float.valueOf(i / arrayList.size());
            }
        }
        return null;
    }

    public static final int e(int i) {
        int i2 = 306783378 & i;
        int i3 = 613566756 & i;
        return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
    }
}
