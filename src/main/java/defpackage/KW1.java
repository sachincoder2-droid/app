package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class KW1 extends FI0 {
    public static final KW1 c = new KW1("Undefined intrinsics block and it is required", 0);
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ KW1(String str, int i) {
        super(str);
        this.b = i;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j) {
        switch (this.b) {
            case 0:
                boolean zIsEmpty = list.isEmpty();
                R50 r50 = R50.O;
                if (zIsEmpty) {
                    return interfaceC3145bd1.q(C5772lS.k(j), C5772lS.j(j), r50, FI1.t0);
                }
                if (list.size() == 1) {
                    AbstractC4380gE1 abstractC4380gE1B = ((InterfaceC2299Wc1) list.get(0)).b(j);
                    return interfaceC3145bd1.q(AbstractC5848li3.h(abstractC4380gE1B.O, j), AbstractC5848li3.g(abstractC4380gE1B.P, j), r50, new C3940ec(abstractC4380gE1B, 9));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(((InterfaceC2299Wc1) list.get(i)).b(j));
                }
                int size2 = arrayList.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i2 = 0; i2 < size2; i2++) {
                    AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) arrayList.get(i2);
                    iMax = Math.max(abstractC4380gE1.O, iMax);
                    iMax2 = Math.max(abstractC4380gE1.P, iMax2);
                }
                return interfaceC3145bd1.q(AbstractC5848li3.h(iMax, j), AbstractC5848li3.g(iMax2, j), r50, new ZW0(22, arrayList));
            default:
                throw new IllegalStateException("Undefined measure and it is required".toString());
        }
    }
}
