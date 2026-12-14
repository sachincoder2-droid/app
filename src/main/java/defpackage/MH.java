package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MH extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ KH P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ boolean R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MH(KH kh, float f, boolean z) {
        super(1);
        this.P = kh;
        this.Q = f;
        this.R = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        EN0 en0;
        C2369Wu c2369Wu = (C2369Wu) obj;
        float fMin = Math.min(c2369Wu.a() * this.Q, Math.min(C2088Ub2.d(c2369Wu.O.d()), C2088Ub2.b(c2369Wu.O.d())) / 2.0f);
        long jA = AbstractC6923pj1.a(fMin, fMin);
        C1461Ob c1461ObA = AbstractC7148qa3.a();
        InterfaceC0620Fy1.c(c1461ObA, Ug3.a(0.0f, 0.0f, C2088Ub2.d(c2369Wu.O.d()), C2088Ub2.b(c2369Wu.O.d()), jA));
        boolean zH = AbstractC6647oh3.h();
        KH kh = this.P;
        C2788aI c2788aIA = kh.a();
        float f = c2788aIA.a;
        long jD = c2369Wu.O.d();
        List list = c2788aIA.b;
        if (list.size() == 1) {
            en0 = new EN0(AbstractC6820pM.i(((C5911ly1) list.get(0)).P, ((C5911ly1) list.get(0)).P), null, 0L, 9187343241974906880L, 0);
        } else {
            double radians = Math.toRadians(f);
            float fSin = (float) Math.sin(radians);
            float f2 = -((float) Math.cos(radians));
            float fAbs = Math.abs(C2088Ub2.b(jD) * f2) + Math.abs(C2088Ub2.d(jD) * fSin);
            long jA2 = R73.a(C2088Ub2.d(jD) / 2.0f, C2088Ub2.b(jD) / 2.0f);
            long jA3 = R73.a((fSin * fAbs) / 2.0f, (f2 * fAbs) / 2.0f);
            C5911ly1[] c5911ly1Arr = (C5911ly1[]) list.toArray(new C5911ly1[0]);
            C5911ly1[] c5911ly1Arr2 = (C5911ly1[]) Arrays.copyOf(c5911ly1Arr, c5911ly1Arr.length);
            long jH = C1935Sp1.h(jA2, jA3);
            long jI = C1935Sp1.i(jA2, jA3);
            ArrayList arrayList = new ArrayList(c5911ly1Arr2.length);
            for (C5911ly1 c5911ly1 : c5911ly1Arr2) {
                arrayList.add(new C8427vM(((C8427vM) c5911ly1.P).a));
            }
            ArrayList arrayList2 = new ArrayList(c5911ly1Arr2.length);
            for (C5911ly1 c5911ly2 : c5911ly1Arr2) {
                arrayList2.add(Float.valueOf(((Number) c5911ly2.O).floatValue()));
            }
            en0 = new EN0(arrayList, arrayList2, jH, jI, 0);
        }
        int iL = AbstractC7404rY0.l(C2088Ub2.d(c2369Wu.O.d()));
        int iL2 = AbstractC7404rY0.l(C2088Ub2.b(c2369Wu.O.d()));
        return c2369Wu.b(new C2265Vu(0, new LH(AbstractC6647oh3.i(c2369Wu, kh, zH, c2788aIA, fMin, iL, iL2, false), c1461ObA, en0, AbstractC6647oh3.i(c2369Wu, kh, zH, c2788aIA, fMin, iL, iL2, true), this.R, c2369Wu.a() * 2, fMin)));
    }
}
