package defpackage;

import androidx.compose.ui.layout.a;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: aO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2813aO0 implements InterfaceC2611Zc1 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ C2813aO0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j) {
        switch (this.a) {
            case 0:
                return interfaceC3145bd1.q(C5772lS.i(j), C5772lS.h(j), R50.O, new C1562Pa0(11, list, this));
            default:
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) list.get(i);
                    if (a.a(interfaceC2299Wc1) == EnumC0221Cc2.O) {
                        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(j);
                        int size2 = list.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            InterfaceC2299Wc1 interfaceC2299Wc2 = (InterfaceC2299Wc1) list.get(i2);
                            if (a.a(interfaceC2299Wc2) == EnumC0221Cc2.P) {
                                AbstractC4380gE1 abstractC4380gE1B2 = interfaceC2299Wc2.b(C5772lS.b(AbstractC5848li3.p(-abstractC4380gE1B.O, 0, 2, j), 0, 0, 0, 0, 11));
                                int i3 = abstractC4380gE1B.O + abstractC4380gE1B2.O;
                                int iMax = Math.max(abstractC4380gE1B2.P, abstractC4380gE1B.P);
                                float f = abstractC4380gE1B2.P;
                                C1572Pc2 c1572Pc2 = (C1572Pc2) this.b;
                                c1572Pc2.W.i(f);
                                c1572Pc2.U.i(i3);
                                return interfaceC3145bd1.q(i3, iMax, R50.O, new C1053Kc2(abstractC4380gE1B2, abstractC4380gE1B.O / 2, (iMax - abstractC4380gE1B2.P) / 2, abstractC4380gE1B, AbstractC7404rY0.l(c1572Pc2.c() * abstractC4380gE1B2.O), (iMax - abstractC4380gE1B.P) / 2));
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }
}
