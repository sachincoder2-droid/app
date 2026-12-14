package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class MD2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ long S;
    public final /* synthetic */ FD2 T;
    public final /* synthetic */ ND2 U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MD2(long j, FD2 fd2, ND2 nd2, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = j;
        this.T = fd2;
        this.U = nd2;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((MD2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new MD2(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        List listD;
        Object obj2;
        String strE;
        Gg3.i(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.S;
        long j2 = j == Long.MAX_VALUE ? 0L : jCurrentTimeMillis - j;
        FD2 fd2 = this.T;
        fd2.getClass();
        synchronized (FD2.d) {
            listD = fd2.d();
        }
        ArrayList<ED2> arrayList = new ArrayList();
        for (Object obj3 : listD) {
            if (((ED2) obj3).a >= j2) {
                arrayList.add(obj3);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        for (ED2 ed2 : arrayList) {
            arrayList2.add(new C8394vD2(ed2.h, ed2.a, ed2.g));
        }
        List listD2 = AbstractC4857i13.d((Context) this.U.e);
        ArrayList<C8124uD0> arrayList3 = new ArrayList();
        for (Object obj4 : listD2) {
            C8124uD0 c8124uD0 = (C8124uD0) obj4;
            if (c8124uD0.b >= j2 && !AbstractC2894ag3.b(c8124uD0.e, "watchman")) {
                arrayList3.add(obj4);
            }
        }
        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
        for (C8124uD0 c8124uD1 : arrayList3) {
            long j3 = c8124uD1.b;
            String str = c8124uD1.d;
            List listSingletonList = Collections.singletonList(str);
            ArrayList arrayList5 = new ArrayList();
            for (Object obj5 : listSingletonList) {
                if (!AbstractC8011tn2.o((String) obj5)) {
                    arrayList5.add(obj5);
                }
            }
            arrayList4.add(new C8394vD2(AbstractC8011tn2.o(str) ? 1 : 0, j3, arrayList5));
        }
        C8930xD2 c8930xD2 = C8930xD2.a;
        ArrayList arrayListC0 = AbstractC6552oM.c0(arrayList4, arrayList2);
        TimeZone timeZone = TimeZone.getDefault();
        boolean zIsEmpty = arrayListC0.isEmpty();
        String str2 = this.V;
        if (zIsEmpty) {
            return str2.concat(" phone ko kisi aur ne haath nahi lagaya — jab tak touch guard ya face lock dekh raha tha.");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = AbstractC6552oM.k0(arrayListC0, new O92(16)).iterator();
        while (it.hasNext()) {
            for (String str3 : C8930xD2.g((C8394vD2) it.next())) {
                Integer num = (Integer) linkedHashMap.get(str3);
                if (num == null) {
                    num = 0;
                }
                linkedHashMap.put(str3, Integer.valueOf(num.intValue() + 1));
            }
        }
        String str4 = str2 + " " + arrayListC0.size() + " baar phone ko haath lagaya gaya: " + AbstractC6552oM.Q(linkedHashMap.entrySet(), ", ", null, null, C2288Vz2.g0, 30) + ".";
        Iterator it2 = arrayListC0.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            if (it2.hasNext()) {
                long j4 = ((C8394vD2) next).a;
                do {
                    Object next2 = it2.next();
                    long j5 = ((C8394vD2) next2).a;
                    if (j4 < j5) {
                        next = next2;
                        j4 = j5;
                    }
                } while (it2.hasNext());
            }
            obj2 = next;
        } else {
            obj2 = null;
        }
        C8394vD2 c8394vD2 = (C8394vD2) obj2;
        long jA = C8930xD2.a(jCurrentTimeMillis, timeZone);
        long j6 = c8394vD2.a;
        int iA = (int) ((jA - C8930xD2.a(j6, timeZone)) / 86400000);
        if (iA <= 0) {
            strE = "aaj";
        } else if (iA == 1) {
            strE = "kal";
        } else if (iA == 2) {
            strE = "parson";
        } else if (iA < 7) {
            strE = iA + " din pehle, " + C8930xD2.e(j6, timeZone, "EEE");
        } else {
            strE = C8930xD2.e(j6, timeZone, "d MMM");
        }
        StringBuilder sbC = AbstractC2868ab2.c(str4, " Aakhri baar ", NK.g(strE, " ", C8930xD2.e(j6, timeZone, "h:mm a")), " (", AbstractC6552oM.Q(C8930xD2.g(c8394vD2), ", ", null, null, null, 62));
        sbC.append(").");
        return sbC.toString();
    }
}
