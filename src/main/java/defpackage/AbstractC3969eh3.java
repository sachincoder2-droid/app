package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: eh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3969eh3 {
    public static InterfaceC2793aJ0 a(InterfaceC0035Ai0 interfaceC0035Ai0) {
        int iC = AbstractC0094Ax.C(3);
        if (iC == 0) {
            return new C3208br2(interfaceC0035Ai0);
        }
        C6536oI c6536oI = C6536oI.m0;
        if (iC == 1) {
            FX1 fx1 = new FX1();
            fx1.O = interfaceC0035Ai0;
            fx1.P = c6536oI;
            return fx1;
        }
        if (iC != 2) {
            throw new C6288nN();
        }
        TH2 th2 = new TH2();
        th2.O = interfaceC0035Ai0;
        th2.P = c6536oI;
        return th2;
    }

    public static C3208br2 b(InterfaceC0035Ai0 interfaceC0035Ai0) {
        return new C3208br2(interfaceC0035Ai0);
    }

    public static boolean c(String str, String str2) {
        ArrayList arrayListD = d(str);
        ArrayList arrayListD2 = d(str2);
        if (arrayListD.isEmpty() || arrayListD2.isEmpty()) {
            return false;
        }
        if (arrayListD.equals(arrayListD2)) {
            return true;
        }
        if (arrayListD.size() >= arrayListD2.size() ? AbstractC6552oM.l0(arrayListD, arrayListD2.size()).equals(arrayListD2) : AbstractC6552oM.l0(arrayListD2, arrayListD.size()).equals(arrayListD)) {
            return true;
        }
        List listQ = AbstractC8538vl1.q(str);
        List listQ2 = AbstractC8538vl1.q(str2);
        if (listQ.isEmpty() || listQ2.isEmpty()) {
            return false;
        }
        List list = listQ.size() <= listQ2.size() ? listQ : listQ2;
        if (listQ.size() <= listQ2.size()) {
            listQ = listQ2;
        }
        Iterator it = list.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((C8270ul1) it.next()).c.length();
        }
        if (length < 3) {
            return false;
        }
        Iterable iterableE = AbstractC6820pM.e(list);
        if ((iterableE instanceof Collection) && ((Collection) iterableE).isEmpty()) {
            return false;
        }
        YB0 it2 = iterableE.iterator();
        while (it2.Q) {
            int iA = it2.a();
            if (((C8270ul1) list.get(iA)).d != ((C8270ul1) listQ.get(iA)).d) {
                return AbstractC8538vl1.i(list, listQ);
            }
        }
        return false;
    }

    public static ArrayList d(String str) {
        List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), new char[]{' ', '\t', '\n'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static int e(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static long f(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }
}
