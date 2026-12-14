package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Kr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1113Kr2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ InterfaceC4802ho2 R;
    public final /* synthetic */ InterfaceC0555Fi0 S;
    public final /* synthetic */ C6998q12 T;
    public final /* synthetic */ int U;
    public final /* synthetic */ List V;
    public final /* synthetic */ long W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ InterfaceC0659Gi0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1113Kr2(int i, ArrayList arrayList, InterfaceC4802ho2 interfaceC4802ho2, InterfaceC0555Fi0 interfaceC0555Fi0, C6998q12 c6998q12, int i2, ArrayList arrayList2, long j, int i3, int i4, InterfaceC0659Gi0 interfaceC0659Gi0) {
        super(1);
        this.P = i;
        this.Q = arrayList;
        this.R = interfaceC4802ho2;
        this.S = interfaceC0555Fi0;
        this.T = c6998q12;
        this.U = i2;
        this.V = arrayList2;
        this.W = j;
        this.X = i3;
        this.Y = i4;
        this.Z = interfaceC0659Gi0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC4802ho2 interfaceC4802ho2;
        int i;
        AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
        ArrayList arrayList = new ArrayList();
        List list = this.Q;
        int size = list.size();
        int i2 = this.P;
        int i3 = 0;
        int i4 = i2;
        while (true) {
            interfaceC4802ho2 = this.R;
            if (i3 >= size) {
                break;
            }
            AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) list.get(i3);
            AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE1, i4, 0);
            arrayList.add(new C0489Er2(interfaceC4802ho2.z0(i4), interfaceC4802ho2.z0(abstractC4380gE1.O), ((K10) this.V.get(i3)).O));
            i4 += abstractC4380gE1.O;
            i3++;
        }
        List listF0 = interfaceC4802ho2.f0(EnumC1736Qr2.P, this.S);
        int size2 = listF0.size();
        int i5 = 0;
        while (true) {
            i = this.Y;
            if (i5 >= size2) {
                break;
            }
            InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) listF0.get(i5);
            int i6 = this.X;
            AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(C5772lS.b(this.W, i6, i6, 0, 0, 8));
            AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE1B, 0, i - abstractC4380gE1B.P);
            i5++;
        }
        List listF1 = interfaceC4802ho2.f0(EnumC1736Qr2.Q, new JN(new C1009Jr2(this.Z, arrayList, 0), true, 1734082948));
        int size3 = listF1.size();
        for (int i7 = 0; i7 < size3; i7++) {
            InterfaceC2299Wc1 interfaceC2299Wc2 = (InterfaceC2299Wc1) listF1.get(i7);
            int i8 = this.X;
            if (i8 < 0 || i < 0) {
                Bf3.r("width(" + i8 + ") and height(" + i + ") must be >= 0");
                throw null;
            }
            AbstractC4112fE1.f(abstractC4112fE1, interfaceC2299Wc2.b(AbstractC5848li3.i(i8, i8, i, i)), 0, 0);
        }
        C6998q12 c6998q12 = this.T;
        Integer num = c6998q12.c;
        int i9 = this.U;
        if (num == null || num.intValue() != i9) {
            c6998q12.c = Integer.valueOf(i9);
            C0489Er2 c0489Er2 = (C0489Er2) AbstractC6552oM.L(i9, arrayList);
            if (c0489Er2 != null) {
                C0489Er2 c0489Er3 = (C0489Er2) AbstractC6552oM.R(arrayList);
                int iV = interfaceC4802ho2.V(c0489Er3.a + c0489Er3.b) + i2;
                X02 x02 = c6998q12.a;
                int iH = iV - x02.d.h();
                int iV2 = interfaceC4802ho2.V(c0489Er2.a) - ((iH / 2) - (interfaceC4802ho2.V(c0489Er2.b) / 2));
                int i10 = iV - iH;
                if (i10 < 0) {
                    i10 = 0;
                }
                int i11 = AbstractC9316yf3.i(iV2, 0, i10);
                if (x02.a.h() != i11) {
                    AbstractC5030if3.f(c6998q12.b, null, 0, new C6730p12(c6998q12, i11, null), 3);
                }
            }
        }
        return UG2.a;
    }
}
