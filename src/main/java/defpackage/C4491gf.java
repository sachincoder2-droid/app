package defpackage;

import androidx.compose.ui.layout.a;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: gf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4491gf implements InterfaceC2611Zc1 {
    public final /* synthetic */ C2485Xx a;
    public final /* synthetic */ InterfaceC6916pi b;
    public final /* synthetic */ InterfaceC7451ri c;
    public final /* synthetic */ int d = 0;

    public C4491gf(C2485Xx c2485Xx, InterfaceC6916pi interfaceC6916pi, C6648oi c6648oi) {
        this.a = c2485Xx;
        this.b = interfaceC6916pi;
        this.c = c6648oi;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j) {
        int i;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) list.get(i2);
            if (AbstractC2894ag3.b(a.a(interfaceC2299Wc1), "navigationIcon")) {
                AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(C5772lS.b(j, 0, 0, 0, 0, 14));
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    InterfaceC2299Wc1 interfaceC2299Wc2 = (InterfaceC2299Wc1) list.get(i3);
                    if (AbstractC2894ag3.b(a.a(interfaceC2299Wc2), "actionIcons")) {
                        AbstractC4380gE1 abstractC4380gE1B2 = interfaceC2299Wc2.b(C5772lS.b(j, 0, 0, 0, 0, 14));
                        if (C5772lS.i(j) == Integer.MAX_VALUE) {
                            i = C5772lS.i(j);
                        } else {
                            i = (C5772lS.i(j) - abstractC4380gE1B.O) - abstractC4380gE1B2.O;
                            if (i < 0) {
                                i = 0;
                            }
                        }
                        int i4 = i;
                        int size3 = list.size();
                        for (int i5 = 0; i5 < size3; i5++) {
                            InterfaceC2299Wc1 interfaceC2299Wc3 = (InterfaceC2299Wc1) list.get(i5);
                            if (AbstractC2894ag3.b(a.a(interfaceC2299Wc3), "title")) {
                                AbstractC4380gE1 abstractC4380gE1B3 = interfaceC2299Wc3.b(C5772lS.b(j, 0, i4, 0, 0, 12));
                                C4012es0 c4012es0 = AbstractC2751a9.b;
                                int iC0 = abstractC4380gE1B3.c0(c4012es0) != Integer.MIN_VALUE ? abstractC4380gE1B3.c0(c4012es0) : 0;
                                getClass();
                                int iH = C5772lS.h(j) == Integer.MAX_VALUE ? C5772lS.h(j) : C5772lS.h(j) + (Float.isNaN(0.0f) ? 0 : AbstractC7404rY0.l(0.0f));
                                return interfaceC3145bd1.q(C5772lS.i(j), iH, R50.O, new C4223ff(abstractC4380gE1B, iH, abstractC4380gE1B3, this.b, j, abstractC4380gE1B2, interfaceC3145bd1, this.c, this.d, iC0));
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
