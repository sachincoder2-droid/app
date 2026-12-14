package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: renamed from: uM2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8162uM2 extends P63 {
    public final O2 P;

    public C8162uM2(InterfaceC0202By interfaceC0202By, O2 o2) {
        super(interfaceC0202By);
        this.P = o2;
    }

    @Override // defpackage.P63, defpackage.InterfaceC0202By
    public final InterfaceFutureC7364rO0 m(int i, int i2, ArrayList arrayList) {
        InterfaceFutureC7364rO0 c0831Hz0;
        Re3.b("Only support one capture config.", arrayList.size() == 1);
        Integer num = (Integer) ((C6504oA) arrayList.get(0)).b.d(C6504oA.j, 100);
        Objects.requireNonNull(num);
        int iIntValue = num.intValue();
        Integer num2 = (Integer) ((C6504oA) arrayList.get(0)).b.d(C6504oA.i, 0);
        Objects.requireNonNull(num2);
        int iIntValue2 = num2.intValue();
        C2231Vl1 c2231Vl1 = ((C4530gn2) this.P.P).o;
        if (c2231Vl1 != null) {
            KX kx = (KX) c2231Vl1.P;
            kx.getClass();
            c0831Hz0 = Z03.h(Kf3.i(new HX(kx, iIntValue, iIntValue2)));
        } else {
            c0831Hz0 = new C0831Hz0(new Exception("Failed to take picture: pipeline is not ready."), 1);
        }
        return Z03.b(Collections.singletonList(c0831Hz0));
    }
}
