package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class N73 {
    public static C6986pz0 a;

    public static ArrayList a(String str) {
        if (str == null) {
            str = "";
        }
        List listD0 = AbstractC5868ln2.d0(str, new char[]{':'}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static final C6986pz0 b() {
        C6986pz0 c6986pz0 = a;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Favorite", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        C0724Gy1 c0724Gy1C = AbstractC1329Mu.c(13.35f, 20.13f);
        c0724Gy1C.d(-0.76f, 0.69f, -1.93f, 0.69f, -2.69f, -0.01f);
        c0724Gy1C.h(-0.11f, -0.1f);
        c0724Gy1C.c(5.3f, 15.27f, 1.87f, 12.16f, 2.0f, 8.28f);
        c0724Gy1C.d(0.06f, -1.7f, 0.93f, -3.33f, 2.34f, -4.29f);
        c0724Gy1C.d(2.64f, -1.8f, 5.9f, -0.96f, 7.66f, 1.1f);
        c0724Gy1C.d(1.76f, -2.06f, 5.02f, -2.91f, 7.66f, -1.1f);
        c0724Gy1C.d(1.41f, 0.96f, 2.28f, 2.59f, 2.34f, 4.29f);
        c0724Gy1C.d(0.14f, 3.88f, -3.3f, 6.99f, -8.55f, 11.76f);
        c0724Gy1C.h(-0.1f, 0.09f);
        c0724Gy1C.b();
        C6450nz0.a(c6450nz0, c0724Gy1C.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        a = c6986pz0B;
        return c6986pz0B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(AbstractC2902ai1 abstractC2902ai1, InterfaceC0035Ai0 interfaceC0035Ai0) {
        C0480Ep1 c0480Ep1 = abstractC2902ai1.U;
        if (c0480Ep1 == null) {
            c0480Ep1 = new C0480Ep1((InterfaceC0376Dp1) abstractC2902ai1);
            abstractC2902ai1.U = c0480Ep1;
        }
        ((C6608oa) S03.i(abstractC2902ai1)).getSnapshotObserver().a(c0480Ep1, C0880Il1.h0, interfaceC0035Ai0);
    }

    public static String d(String str, String str2, String str3) {
        ArrayList arrayListA = a(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListA) {
            String str4 = (String) obj;
            if (!AbstractC8011tn2.n(str4, str2) && !AbstractC8011tn2.n(str4, str3)) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.Q(AbstractC6552oM.d0(str2, arrayList), ":", null, null, null, 62);
    }

    public static String e(String str, String str2, String str3) {
        ArrayList arrayListA = a(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListA) {
            String str4 = (String) obj;
            if (!AbstractC8011tn2.n(str4, str2) && !AbstractC8011tn2.n(str4, str3)) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.Q(arrayList, ":", null, null, null, 62);
    }
}
