package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class N8 implements InterfaceC2611Zc1 {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;

    public N8() {
        float f = U8.c;
        float f2 = U8.d;
        this.a = f;
        this.b = f2;
    }

    public static final void c(ArrayList arrayList, C5230jQ1 c5230jQ1, InterfaceC3145bd1 interfaceC3145bd1, float f, ArrayList arrayList2, ArrayList arrayList3, C5230jQ1 c5230jQ2, ArrayList arrayList4, C5230jQ1 c5230jQ3, C5230jQ1 c5230jQ4) {
        if (!arrayList.isEmpty()) {
            c5230jQ1.O = interfaceC3145bd1.V(f) + c5230jQ1.O;
        }
        arrayList.add(0, AbstractC6552oM.q0(arrayList2));
        arrayList3.add(Integer.valueOf(c5230jQ2.O));
        arrayList4.add(Integer.valueOf(c5230jQ1.O));
        c5230jQ1.O += c5230jQ2.O;
        c5230jQ3.O = Math.max(c5230jQ3.O, c5230jQ4.O);
        arrayList2.clear();
        c5230jQ4.O = 0;
        c5230jQ2.O = 0;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x005c  */
    @Override // defpackage.InterfaceC2611Zc1
    public final InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j) {
        C5230jQ1 c5230jQ1;
        AbstractC4380gE1 abstractC4380gE1;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C5230jQ1 c5230jQ2 = new C5230jQ1();
        C5230jQ1 c5230jQ3 = new C5230jQ1();
        ArrayList arrayList4 = new ArrayList();
        C5230jQ1 c5230jQ4 = new C5230jQ1();
        C5230jQ1 c5230jQ5 = new C5230jQ1();
        int size = list.size();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= size) {
                break;
            }
            AbstractC4380gE1 abstractC4380gE1B = ((InterfaceC2299Wc1) list.get(i2)).b(j);
            boolean zIsEmpty = arrayList4.isEmpty();
            C5230jQ1 c5230jQ6 = c5230jQ2;
            float f = this.a;
            if (zIsEmpty) {
                c5230jQ1 = c5230jQ4;
                abstractC4380gE1 = abstractC4380gE1B;
            } else {
                if (interfaceC3145bd1.V(f) + c5230jQ4.O + abstractC4380gE1B.O <= C5772lS.i(j)) {
                    c5230jQ1 = c5230jQ4;
                    abstractC4380gE1 = abstractC4380gE1B;
                } else {
                    ArrayList arrayList5 = arrayList;
                    abstractC4380gE1 = abstractC4380gE1B;
                    c5230jQ1 = c5230jQ4;
                    c(arrayList5, c5230jQ3, interfaceC3145bd1, this.b, arrayList4, arrayList2, c5230jQ5, arrayList3, c5230jQ6, c5230jQ1);
                }
            }
            C5230jQ1 c5230jQ7 = c5230jQ1;
            if (!arrayList4.isEmpty()) {
                c5230jQ7.O = interfaceC3145bd1.V(f) + c5230jQ7.O;
            }
            ArrayList arrayList6 = arrayList4;
            arrayList6.add(abstractC4380gE1);
            c5230jQ7.O += abstractC4380gE1.O;
            c5230jQ5 = c5230jQ5;
            c5230jQ5.O = Math.max(c5230jQ5.O, abstractC4380gE1.P);
            i = i2 + 1;
            arrayList4 = arrayList6;
            c5230jQ4 = c5230jQ7;
            arrayList = arrayList;
            c5230jQ2 = c5230jQ6;
            size = size;
            c5230jQ3 = c5230jQ3;
        }
        ArrayList arrayList7 = arrayList4;
        C5230jQ1 c5230jQ8 = c5230jQ3;
        ArrayList arrayList8 = arrayList;
        C5230jQ1 c5230jQ9 = c5230jQ2;
        C5230jQ1 c5230jQ10 = c5230jQ4;
        if (!arrayList7.isEmpty()) {
            c(arrayList8, c5230jQ8, interfaceC3145bd1, this.b, arrayList7, arrayList2, c5230jQ5, arrayList3, c5230jQ9, c5230jQ10);
        }
        int iMax = Math.max(c5230jQ9.O, C5772lS.k(j));
        return interfaceC3145bd1.q(iMax, Math.max(c5230jQ8.O, C5772lS.j(j)), R50.O, new M8(arrayList8, interfaceC3145bd1, this.a, iMax, arrayList3));
    }
}
