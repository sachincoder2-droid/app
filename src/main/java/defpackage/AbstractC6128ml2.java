package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ml2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6128ml2 {
    public static final C0985Jl2 a = C0985Jl2.a;
    public static final List b = AbstractC6820pM.i(100, 10, 20, 15, 5);

    public static C5592kl2 a(String str, String str2, String str3, InterfaceC0139Bi0 interfaceC0139Bi0) {
        if (str2.length() > 0) {
            C0881Il2 c0881Il2 = C5592kl2.c;
            C5592kl2 c5592kl2C = B53.c(str, (List) interfaceC0139Bi0.k(new C1884Sc2(str2)));
            if (c5592kl2C.a()) {
                return c5592kl2C;
            }
        }
        C0881Il2 c0881Il3 = C5592kl2.c;
        return B53.c(str, (List) interfaceC0139Bi0.k(new C2196Vc2(str3)));
    }

    public static C5592kl2 b(String str) {
        C8930xD2 c8930xD2 = C8930xD2.a;
        String strD = C8930xD2.d(str);
        if (AbstractC8011tn2.o(strD)) {
            strD = "Boss";
        }
        return a(strD.concat(", tumhare phone ko kisi ne haath lagaya hai."), AbstractC5868ln2.s0(str).toString(), "Boss", C0653Gg2.g0);
    }

    public static C5592kl2 c(String str) {
        a.getClass();
        return str != null ? e(C0985Jl2.s, new C5911ly1("name", new C1884Sc2(str))) : e(C0985Jl2.t, new C5911ly1[0]);
    }

    public static C5592kl2 d(int i, String str) {
        String str2;
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() <= 0 || AbstractC5868ln2.x(string, "maya", true)) {
            string = null;
        }
        String str3 = "Hello";
        if (4 <= i && i < 12) {
            str2 = "Good morning";
        } else if (12 > i || i >= 17) {
            str2 = (17 > i || i >= 21) ? "Hello" : "Good evening";
        } else {
            str2 = "Good afternoon";
        }
        String strK = string != null ? AbstractC7055qD2.k(str2, ", ", string, "!") : str2.concat("!");
        if (4 <= i && i < 12) {
            str3 = "Good morning";
        } else if (12 <= i && i < 17) {
            str3 = "Good afternoon";
        } else if (17 <= i && i < 21) {
            str3 = "Good evening";
        }
        C2196Vc2 c2196Vc2 = new C2196Vc2(str3);
        String string2 = AbstractC5868ln2.s0(str).toString();
        C0881Il2 c0881Il2 = C5592kl2.c;
        a.getClass();
        C5592kl2 c5592kl2C = B53.c(strK, Collections.singletonList(new AD1(C0985Jl2.X, PU0.g(new C5911ly1("greet", c2196Vc2), new C5911ly1("name", new C1884Sc2(string2))))));
        return c5592kl2C.a() ? c5592kl2C : B53.c(strK, Collections.singletonList(new AD1(C0985Jl2.W, Collections.singletonMap("greet", c2196Vc2))));
    }

    public static C5592kl2 e(C0881Il2 c0881Il2, C5911ly1... c5911ly1Arr) {
        C0881Il2 c0881Il3 = C5592kl2.c;
        List listSingletonList = Collections.singletonList(new AD1(c0881Il2, PU0.g((C5911ly1[]) Arrays.copyOf(c5911ly1Arr, c5911ly1Arr.length))));
        String strE = B53.e(listSingletonList);
        return strE == null ? B53.d("") : new C5592kl2(strE, listSingletonList);
    }

    public static ArrayList f(List list) {
        ArrayList arrayList = new ArrayList();
        a.getClass();
        Iterator it = AbstractC6820pM.i(C0985Jl2.b, C0985Jl2.c, C0985Jl2.d, C0985Jl2.e, C0985Jl2.f, C0985Jl2.g).iterator();
        while (it.hasNext()) {
            arrayList.add(e((C0881Il2) it.next(), new C5911ly1[0]));
        }
        List list2 = b;
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(e(C0985Jl2.r, new C5911ly1("n", new C1988Tc2(((Number) it2.next()).intValue()))));
        }
        Iterator it3 = AbstractC6820pM.i(C0985Jl2.h, C0985Jl2.i, C0985Jl2.j, C0985Jl2.k, C0985Jl2.l, C0985Jl2.m).iterator();
        while (it3.hasNext()) {
            arrayList.add(e((C0881Il2) it3.next(), new C5911ly1[0]));
        }
        int i = 95;
        int iE = AbstractC3157bf3.e(95, 25, -5);
        if (iE <= 95) {
            while (true) {
                if (!list2.contains(Integer.valueOf(i))) {
                    arrayList.add(e(C0985Jl2.r, new C5911ly1("n", new C1988Tc2(i))));
                }
                if (i == iE) {
                    break;
                }
                i -= 5;
            }
        }
        arrayList.add(e(C0985Jl2.t, new C5911ly1[0]));
        arrayList.add(e(C0985Jl2.v, new C5911ly1[0]));
        arrayList.add(e(C0985Jl2.u, new C5911ly1[0]));
        Iterator it4 = AbstractC6552oM.C(list).iterator();
        while (it4.hasNext()) {
            arrayList.add(c((String) it4.next()));
        }
        for (int i2 = 99; i2 > 0; i2--) {
            if (i2 % 5 != 0) {
                arrayList.add(e(C0985Jl2.r, new C5911ly1("n", new C1988Tc2(i2))));
            }
        }
        return arrayList;
    }
}
