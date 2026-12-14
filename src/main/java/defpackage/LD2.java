package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class LD2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ FD2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LD2(FD2 fd2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = fd2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((LD2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new LD2(this.S, interfaceC4174fU);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Iterable, java.util.List] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        List listD;
        ?? L0;
        List listD2;
        Gg3.i(obj);
        FD2 fd2 = this.S;
        long j = fd2.b.getLong("armed_at", 0L);
        Long lValueOf = Long.valueOf(j);
        Integer num = null;
        if (j <= 0) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            synchronized (FD2.d) {
                listD2 = fd2.d();
            }
            L0 = new ArrayList();
            for (Object obj2 : listD2) {
                if (((ED2) obj2).a >= jLongValue) {
                    L0.add(obj2);
                }
            }
        } else {
            synchronized (FD2.d) {
                listD = fd2.d();
            }
            L0 = AbstractC6552oM.l0(listD, fd2.b.getInt("since_armed", 0));
        }
        ED2 ed2 = (ED2) AbstractC6552oM.K(L0);
        C8930xD2 c8930xD2 = C8930xD2.a;
        int size = L0.size();
        String strB = ed2 != null ? C8930xD2.b(ed2.b) : null;
        if (strB == null) {
            strB = "";
        }
        String str = ed2 != null ? new SimpleDateFormat("h:mm a, d MMM", Locale.US).format(new Date(ed2.a)) : null;
        if (str == null) {
            str = "";
        }
        Iterator it = L0.iterator();
        int size2 = 0;
        while (it.hasNext()) {
            size2 += ((ED2) it.next()).e.size();
        }
        C8930xD2 c8930xD3 = C8930xD2.a;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = L0.iterator();
        while (it2.hasNext()) {
            AbstractC8159uM.u(((ED2) it2.next()).g, arrayList);
        }
        Iterator it3 = L0.iterator();
        if (it3.hasNext()) {
            num = new Integer(((ED2) it3.next()).h);
            while (it3.hasNext()) {
                Integer num2 = new Integer(((ED2) it3.next()).h);
                if (num.compareTo(num2) < 0) {
                    num = num2;
                }
            }
        }
        String strF = C8930xD2.f(num != null ? num.intValue() : 0, arrayList);
        if (size <= 0) {
            return "Jab tak touch guard on tha, phone ko kisi ne haath nahi lagaya.";
        }
        String strE = size == 1 ? "Ek baar phone ko haath lagaya gaya" : AbstractC0094Ax.e(size, " baar phone ko haath lagaya gaya");
        String strE2 = AbstractC8011tn2.o(str) ^ true ? AbstractC6079mb1.e(" - last ", str, " pe") : "";
        String strE3 = AbstractC8011tn2.o(strB) ^ true ? AbstractC6079mb1.e(" (", strB, ")") : "";
        String strG = size2 <= 0 ? " Photo nahi le paayi." : size2 == 1 ? " Ek photo gallery me hai." : AbstractC1329Mu.g(" ", size2, " photo gallery me hain.");
        String strConcat = true ^ AbstractC8011tn2.o(strF) ? " ".concat(strF) : "";
        StringBuilder sbC = AbstractC2868ab2.c(strE, strE2, strE3, ".", strG);
        sbC.append(strConcat);
        return sbC.toString();
    }
}
