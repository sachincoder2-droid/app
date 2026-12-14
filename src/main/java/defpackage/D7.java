package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class D7 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D7() {
        super(1);
        this.P = 14;
        this.Q = C7792t.U;
    }

    public static final InterfaceC8830wr1 c(InterfaceC0035Ai0 interfaceC0035Ai0, C4696hQ1 c4696hQ1, C0464El1 c0464El1, String str) {
        long jLongValue = ((Number) interfaceC0035Ai0.a()).longValue();
        C5498kQ1 c5498kQ1 = new C5498kQ1();
        c5498kQ1.O = -1L;
        C5498kQ1 c5498kQ2 = new C5498kQ1();
        c4696hQ1.O = false;
        InterfaceC0041Aj2 interfaceC0041Aj2B = c0464El1.b(str, "आज ऑफिस में मीटिंग बहुत लंबी चली और मुझे लगा कि शाम तक काम खत्म नहीं होगा लेकिन फिर टीम ने मिलकर", new C8156uL0(interfaceC0035Ai0, jLongValue, c5498kQ1, c5498kQ2, c4696hQ1));
        long jLongValue2 = ((Number) interfaceC0035Ai0.a()).longValue() - jLongValue;
        long j = (c5498kQ2.O * 1000) / 48000;
        if (interfaceC0041Aj2B instanceof C9067xj2) {
            return new C7758sr1(((C9067xj2) interfaceC0041Aj2B).a, null);
        }
        if (c4696hQ1.O) {
            return new C8294ur1(j > 0 ? jLongValue2 / j : 99.0d, Math.max(c5498kQ1.O, 0L));
        }
        if (interfaceC0041Aj2B instanceof C8799wj2) {
            return new C7758sr1("cut", null);
        }
        long j2 = c5498kQ1.O;
        if (j < 1500 || j2 < 0) {
            return new C7758sr1(AbstractC2951au1.f(j, "only ", " ms of speech was made"), null);
        }
        double d = jLongValue2 / j;
        return d <= 0.55d ? new C8562vr1(d, j2, -1L) : new C8294ur1(d, j2);
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z;
        boolean z2 = true;
        int i = 0;
        UG2 ug2 = UG2.a;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.Q;
        switch (this.P) {
            case 0:
                interfaceC0035Ai0.a();
                return ug2;
            case 1:
                interfaceC0035Ai0.a();
                return ug2;
            case 2:
                C2369Wu c2369Wu = (C2369Wu) obj;
                return c2369Wu.b(new C2265Vu(i, new C3996eo0(C2088Ub2.c(c2369Wu.O.d()) / 78.0f, (InterfaceC0139Bi0) interfaceC0035Ai0.a(), i)));
            case 3:
                interfaceC0035Ai0.a();
                return ug2;
            case 4:
                interfaceC0035Ai0.a();
                return ug2;
            case 5:
                interfaceC0035Ai0.a();
                return ug2;
            case 6:
                interfaceC0035Ai0.a();
                return ug2;
            case 7:
                long j = ((C1935Sp1) obj).a;
                interfaceC0035Ai0.a();
                return ug2;
            case 8:
                long j2 = ((C1935Sp1) obj).a;
                interfaceC0035Ai0.a();
                return ug2;
            case 9:
                C0464El1 c0464El1 = (C0464El1) obj;
                Map map = C5619ks1.a;
                String strD = C5619ks1.d("neutral", c0464El1.c);
                if (!c0464El1.a(strD)) {
                    return new C7758sr1("the voice could not be primed", null);
                }
                InterfaceC0041Aj2 interfaceC0041Aj2B = c0464El1.b(strD, "आज मौसम बहुत अच्छा है", C7884tK0.V);
                if (interfaceC0041Aj2B instanceof C9067xj2) {
                    return new C7758sr1(((C9067xj2) interfaceC0041Aj2B).a, null);
                }
                C4696hQ1 c4696hQ1 = new C4696hQ1();
                InterfaceC8830wr1 interfaceC8830wr1C = c(interfaceC0035Ai0, c4696hQ1, c0464El1, strD);
                if ((interfaceC8830wr1C instanceof C8294ur1) && !c4696hQ1.O) {
                    InterfaceC8830wr1 interfaceC8830wr1C2 = c(interfaceC0035Ai0, c4696hQ1, c0464El1, strD);
                    if (!(interfaceC8830wr1C2 instanceof C7758sr1) && ((interfaceC8830wr1C instanceof C7758sr1) || ((((z = interfaceC8830wr1C2 instanceof C8562vr1)) && !(interfaceC8830wr1C instanceof C8562vr1)) || ((!(interfaceC8830wr1C instanceof C8562vr1) || z) && C8770wd3.V(interfaceC8830wr1C2) < C8770wd3.V(interfaceC8830wr1C))))) {
                        interfaceC8830wr1C = interfaceC8830wr1C2;
                    }
                }
                return interfaceC8830wr1C;
            case 10:
                TL1 tl1 = new TL1(((Number) interfaceC0035Ai0.a()).floatValue(), new C7875tI(0.0f, 1.0f), 0);
                InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
                C8352v42 c8352v42 = C7548s42.c;
                InterfaceC2777aF0 interfaceC2777aF0 = AbstractC8084u42.a[1];
                c8352v42.a((C5137j42) obj, tl1);
                return ug2;
            case 11:
                long j3 = ((C1935Sp1) obj).a;
                interfaceC0035Ai0.a();
                return ug2;
            case 12:
                return new C1935Sp1(((C1935Sp1) interfaceC0035Ai0.a()).a);
            case TYPE_UINT32_VALUE:
                List list = (List) obj;
                Float f = (Float) interfaceC0035Ai0.a();
                if (f == null) {
                    z2 = false;
                } else {
                    list.add(f);
                }
                return Boolean.valueOf(z2);
            case TYPE_ENUM_VALUE:
                return interfaceC0035Ai0.a();
            default:
                return new C1935Sp1(((C1935Sp1) interfaceC0035Ai0.a()).a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D7(int i, InterfaceC0035Ai0 interfaceC0035Ai0) {
        super(1);
        this.P = i;
        this.Q = interfaceC0035Ai0;
    }
}
