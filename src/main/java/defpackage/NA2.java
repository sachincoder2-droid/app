package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class NA2 {
    public final InterfaceC7175qg0 a;
    public final GY b;
    public final EnumC8144uI0 c;
    public final C2659Zo1 d;

    public NA2(InterfaceC7175qg0 interfaceC7175qg0, GY gy, EnumC8144uI0 enumC8144uI0, int i) {
        this.a = interfaceC7175qg0;
        this.b = gy;
        this.c = enumC8144uI0;
        this.d = i > 0 ? new C2659Zo1(i) : null;
    }

    public static GA2 a(NA2 na2, C0950Jd c0950Jd, ZA2 za2, int i, boolean z, int i2, long j, EnumC8144uI0 enumC8144uI0, GY gy, InterfaceC7175qg0 interfaceC7175qg0, boolean z2, int i3) {
        Q50 q50 = Q50.O;
        InterfaceC7175qg0 interfaceC7175qg1 = (i3 & 512) != 0 ? na2.a : interfaceC7175qg0;
        boolean z3 = (i3 & 1024) != 0 ? false : z2;
        na2.getClass();
        FA2 fa2 = new FA2(c0950Jd, za2, q50, i2, z, i, gy, enumC8144uI0, interfaceC7175qg1, j);
        GA2 ga2 = null;
        C2659Zo1 c2659Zo1 = na2.d;
        if (!z3 && c2659Zo1 != null) {
            GA2 ga3 = (GA2) ((C9369ys0) c2659Zo1.P).b(new C2577Yu(fa2));
            if (ga3 != null && !ga3.b.a.d()) {
                ga2 = ga3;
            }
        }
        if (ga2 != null) {
            C7994tj1 c7994tj1 = ga2.b;
            return new GA2(fa2, c7994tj1, AbstractC5848li3.e(j, Mf3.a((int) Math.ceil(c7994tj1.d), (int) Math.ceil(c7994tj1.e))));
        }
        C8890x5 c8890x5 = new C8890x5(c0950Jd, Va3.e(za2, enumC8144uI0), q50, gy, interfaceC7175qg1);
        int iK = C5772lS.k(j);
        int iMin = Reader.READ_DONE;
        int i4 = ((z || Ma3.m(i, 2)) && C5772lS.e(j)) ? C5772lS.i(j) : Integer.MAX_VALUE;
        int i5 = (z || !Ma3.m(i, 2)) ? i2 : 1;
        if (iK != i4) {
            i4 = AbstractC9316yf3.i((int) Math.ceil(c8890x5.i()), iK, i4);
        }
        int iH = C5772lS.h(j);
        int iMin2 = Math.min(0, 262142);
        int iMin3 = i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i4, 262142);
        int iC = AbstractC5848li3.c(iMin3 == Integer.MAX_VALUE ? iMin2 : iMin3);
        if (iH != Integer.MAX_VALUE) {
            iMin = Math.min(iC, iH);
        }
        C7994tj1 c7994tj2 = new C7994tj1(c8890x5, AbstractC5848li3.a(iMin2, iMin3, Math.min(iC, 0), iMin), i5, Ma3.m(i, 2));
        GA2 ga4 = new GA2(fa2, c7994tj2, AbstractC5848li3.e(j, Mf3.a((int) Math.ceil(c7994tj2.d), (int) Math.ceil(c7994tj2.e))));
        if (c2659Zo1 == null) {
            return ga4;
        }
        return ga4;
    }
}
