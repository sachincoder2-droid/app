package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: nm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6399nm1 implements InterfaceC2611Zc1 {
    public final /* synthetic */ C5398k30 a;
    public final /* synthetic */ InterfaceC6123mk1 b;
    public final /* synthetic */ C8054ty1 c;

    public C6399nm1(C5398k30 c5398k30, InterfaceC6123mk1 interfaceC6123mk1, C8054ty1 c8054ty1) {
        this.a = c5398k30;
        this.b = interfaceC6123mk1;
        this.c = c8054ty1;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j) {
        Integer numValueOf;
        long jB = C5772lS.b(j, 0, 0, 0, 0, 10);
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((InterfaceC2299Wc1) list.get(i)).b(jB));
        }
        int i2 = 1;
        Integer numValueOf2 = null;
        if (!arrayList.isEmpty()) {
            numValueOf = Integer.valueOf(((AbstractC4380gE1) arrayList.get(0)).O);
            int iF = AbstractC6820pM.f(arrayList);
            if (1 <= iF) {
                int i3 = 1;
                while (true) {
                    Integer numValueOf3 = Integer.valueOf(((AbstractC4380gE1) arrayList.get(i3)).O);
                    if (numValueOf3.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf3;
                    }
                    if (i3 == iF) {
                        break;
                    }
                    i3++;
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        if (!arrayList.isEmpty()) {
            numValueOf2 = Integer.valueOf(((AbstractC4380gE1) arrayList.get(0)).P);
            int iF2 = AbstractC6820pM.f(arrayList);
            if (1 <= iF2) {
                while (true) {
                    Integer numValueOf4 = Integer.valueOf(((AbstractC4380gE1) arrayList.get(i2)).P);
                    if (numValueOf4.compareTo(numValueOf2) > 0) {
                        numValueOf2 = numValueOf4;
                    }
                    if (i2 == iF2) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return interfaceC3145bd1.q(iIntValue, numValueOf2 != null ? numValueOf2.intValue() : 0, R50.O, new LM(this.a, iIntValue, arrayList, this.b, this.c, 2));
    }
}
