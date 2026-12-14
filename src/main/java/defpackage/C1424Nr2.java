package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Nr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1424Nr2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ List P;
    public final /* synthetic */ InterfaceC4802ho2 Q;
    public final /* synthetic */ InterfaceC0555Fi0 R;
    public final /* synthetic */ C5230jQ1 S;
    public final /* synthetic */ long T;
    public final /* synthetic */ int U;
    public final /* synthetic */ InterfaceC0659Gi0 V;
    public final /* synthetic */ List W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1424Nr2(ArrayList arrayList, InterfaceC4802ho2 interfaceC4802ho2, InterfaceC0555Fi0 interfaceC0555Fi0, C5230jQ1 c5230jQ1, long j, int i, InterfaceC0659Gi0 interfaceC0659Gi0, ArrayList arrayList2, int i2) {
        super(1);
        this.P = arrayList;
        this.Q = interfaceC4802ho2;
        this.R = interfaceC0555Fi0;
        this.S = c5230jQ1;
        this.T = j;
        this.U = i;
        this.V = interfaceC0659Gi0;
        this.W = arrayList2;
        this.X = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        int i;
        AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
        List list = this.P;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            AbstractC4112fE1.f(abstractC4112fE1, (AbstractC4380gE1) list.get(i2), this.S.O * i2, 0);
        }
        EnumC1736Qr2 enumC1736Qr2 = EnumC1736Qr2.P;
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.R;
        InterfaceC4802ho2 interfaceC4802ho2 = this.Q;
        List listF0 = interfaceC4802ho2.f0(enumC1736Qr2, interfaceC0555Fi0);
        int size2 = listF0.size();
        int i3 = 0;
        while (true) {
            i = this.U;
            if (i3 >= size2) {
                break;
            }
            AbstractC4380gE1 abstractC4380gE1B = ((InterfaceC2299Wc1) listF0.get(i3)).b(C5772lS.b(this.T, 0, 0, 0, 0, 11));
            AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE1B, 0, i - abstractC4380gE1B.P);
            i3++;
        }
        List listF1 = interfaceC4802ho2.f0(EnumC1736Qr2.Q, new JN(new C1009Jr2(this.V, (ArrayList) this.W, 1), true, 1621992604));
        int size3 = listF1.size();
        for (int i4 = 0; i4 < size3; i4++) {
            InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) listF1.get(i4);
            int i5 = this.X;
            if (i5 < 0 || i < 0) {
                Bf3.r("width(" + i5 + ") and height(" + i + ") must be >= 0");
                throw null;
            }
            AbstractC4112fE1.f(abstractC4112fE1, interfaceC2299Wc1.b(AbstractC5848li3.i(i5, i5, i, i)), 0, 0);
        }
        return UG2.a;
    }
}
