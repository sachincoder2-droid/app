package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PU0 {
    public static final C0014Ad a = new C0014Ad(Float.POSITIVE_INFINITY);
    public static final C0118Bd b = new C0118Bd(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final C0222Cd c = new C0222Cd(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final C0326Dd d = new C0326Dd(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final C0014Ad e = new C0014Ad(Float.NEGATIVE_INFINITY);
    public static final C0118Bd f = new C0118Bd(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final C0222Cd g = new C0222Cd(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final C0326Dd h = new C0326Dd(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static C2505Yc a(float f2) {
        return new C2505Yc(Float.valueOf(f2), VJ2.a, Float.valueOf(0.01f), 8);
    }

    public static final void b(C7811t32 c7811t32, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(605522716);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(c7811t32) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(jn) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = new C2836aU();
                c7639sQ.l0(objQ);
            }
            C2836aU c2836aU = (C2836aU) objQ;
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new C3371cU(c2836aU, 1);
                c7639sQ.l0(objQ2);
            }
            XV.b(c2836aU, (InterfaceC0035Ai0) objQ2, new C5891lt1(16, c2836aU, c7811t32), null, false, jn, c7639sQ, ((i2 << 12) & 458752) | 54, 24);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(c7811t32, jn, i, 17);
        }
    }

    public static final void c(C4901iA2 c4901iA2, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1985516685);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(c4901iA2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(jn) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = new C2836aU();
                c7639sQ.l0(objQ);
            }
            C2836aU c2836aU = (C2836aU) objQ;
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new C3371cU(c2836aU, 0);
                c7639sQ.l0(objQ2);
            }
            XV.b(c2836aU, (InterfaceC0035Ai0) objQ2, new C2080Tz2(3, c4901iA2, c2836aU), null, c4901iA2.j(), jn, c7639sQ, ((i2 << 12) & 458752) | 54, 8);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(c4901iA2, jn, i, 16);
        }
    }

    public static Object d(Object obj, Map map) {
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static LinkedHashMap e(C5911ly1... c5911ly1Arr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f(c5911ly1Arr.length));
        i(linkedHashMap, c5911ly1Arr);
        return linkedHashMap;
    }

    public static int f(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        return i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : Reader.READ_DONE;
    }

    public static Map g(C5911ly1... c5911ly1Arr) {
        if (c5911ly1Arr.length <= 0) {
            return R50.O;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(f(c5911ly1Arr.length));
        i(linkedHashMap, c5911ly1Arr);
        return linkedHashMap;
    }

    public static Map h(Object obj, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.remove(obj);
        int size = linkedHashMap.size();
        if (size == 0) {
            return R50.O;
        }
        if (size != 1) {
            return linkedHashMap;
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }

    public static final void i(HashMap map, C5911ly1[] c5911ly1Arr) {
        for (C5911ly1 c5911ly1 : c5911ly1Arr) {
            map.put(c5911ly1.O, c5911ly1.P);
        }
    }

    public static String j(InterfaceC2300Wc2 interfaceC2300Wc2) {
        if (interfaceC2300Wc2 instanceof C1884Sc2) {
            return ((C1884Sc2) interfaceC2300Wc2).a;
        }
        if (interfaceC2300Wc2 instanceof C2092Uc2) {
            return ((C2092Uc2) interfaceC2300Wc2).a;
        }
        if (interfaceC2300Wc2 instanceof C2196Vc2) {
            return ((C2196Vc2) interfaceC2300Wc2).a;
        }
        if (interfaceC2300Wc2 instanceof C1988Tc2) {
            return String.valueOf(((C1988Tc2) interfaceC2300Wc2).a);
        }
        throw new C6288nN();
    }

    public static Map k(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return R50.O;
        }
        if (size == 1) {
            C5911ly1 c5911ly1 = (C5911ly1) arrayList.get(0);
            return Collections.singletonMap(c5911ly1.O, c5911ly1.P);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(f(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C5911ly1 c5911ly2 = (C5911ly1) it.next();
            linkedHashMap.put(c5911ly2.O, c5911ly2.P);
        }
        return linkedHashMap;
    }

    public static Map l(Map map) {
        int size = map.size();
        if (size == 0) {
            return R50.O;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }
}
