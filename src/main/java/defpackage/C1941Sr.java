package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Sr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1941Sr extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1941Sr(AbstractC4380gE1 abstractC4380gE1, InterfaceC2299Wc1 interfaceC2299Wc1, InterfaceC3145bd1 interfaceC3145bd1, int i, int i2, C2149Ur c2149Ur) {
        super(1);
        this.S = abstractC4380gE1;
        this.T = interfaceC2299Wc1;
        this.U = interfaceC3145bd1;
        this.Q = i;
        this.R = i2;
        this.V = c2149Ur;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        int i;
        ZR0 zr0;
        UG2 ug2;
        Object obj2;
        UG2 ug3 = UG2.a;
        Object obj3 = this.V;
        Object obj4 = this.U;
        Object obj5 = this.T;
        Object obj6 = this.S;
        switch (this.P) {
            case 0:
                AbstractC1837Rr.b((AbstractC4112fE1) obj, (AbstractC4380gE1) obj6, (InterfaceC2299Wc1) obj5, ((InterfaceC3145bd1) obj4).getLayoutDirection(), this.Q, this.R, ((C2149Ur) obj3).a);
                return ug3;
            default:
                long j = ((C1935Sp1) obj).a;
                List list = (List) obj6;
                if (list.isEmpty() || (i = this.Q) < 0) {
                    return ug3;
                }
                float f = ((int) (((C3738dq2) obj5).k0 >> 32)) / 15.0f;
                float f2 = C1935Sp1.f(j) / f;
                float fE = C1935Sp1.e(j) / f;
                int i2 = 0;
                while (true) {
                    float f3 = f2;
                    f2 = fE;
                    if (i2 >= (4 - this.R) % 4) {
                        FT0 ft0 = (FT0) obj4;
                        ZR0 zr0C = ft0.c(i);
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (it.hasNext()) {
                                int iIntValue = ((Number) next).intValue();
                                C3348cO0 c3348cO0 = AbstractC3097bS0.a;
                                C5911ly1 c5911ly1A = AbstractC3097bS0.a(zr0C, ft0.j(i, iIntValue), iIntValue);
                                ZR0 zr1 = zr0C;
                                float fHypot = (float) Math.hypot(((Number) c5911ly1A.O).floatValue() - f3, ((Number) c5911ly1A.P).floatValue() - f2);
                                while (true) {
                                    Object next2 = it.next();
                                    int iIntValue2 = ((Number) next2).intValue();
                                    C3348cO0 c3348cO1 = AbstractC3097bS0.a;
                                    zr0 = zr1;
                                    C5911ly1 c5911ly1A2 = AbstractC3097bS0.a(zr0, ft0.j(i, iIntValue2), iIntValue2);
                                    ug2 = ug3;
                                    float fHypot2 = (float) Math.hypot(((Number) c5911ly1A2.O).floatValue() - f3, ((Number) c5911ly1A2.P).floatValue() - f2);
                                    if (Float.compare(fHypot, fHypot2) > 0) {
                                        fHypot = fHypot2;
                                        next = next2;
                                    }
                                    if (it.hasNext()) {
                                        zr1 = zr0;
                                        ug3 = ug2;
                                    }
                                }
                            } else {
                                ug2 = ug3;
                                zr0 = zr0C;
                            }
                            obj2 = next;
                        } else {
                            obj2 = null;
                            ug2 = ug3;
                            zr0 = zr0C;
                        }
                        Integer num = (Integer) obj2;
                        if (num == null) {
                            return ug2;
                        }
                        int iIntValue3 = num.intValue();
                        C3348cO0 c3348cO2 = AbstractC3097bS0.a;
                        C5911ly1 c5911ly1A3 = AbstractC3097bS0.a(zr0, ft0.j(i, iIntValue3), iIntValue3);
                        float fFloatValue = ((Number) c5911ly1A3.O).floatValue();
                        float fFloatValue2 = ((Number) c5911ly1A3.P).floatValue();
                        if (list.size() != 1 && ((float) Math.hypot(fFloatValue - f3, fFloatValue2 - f2)) >= 1.6f) {
                            return ug2;
                        }
                        ((InterfaceC0139Bi0) obj3).k(num);
                        return ug2;
                    }
                    fE = 15.0f - f3;
                    i2++;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1941Sr(List list, int i, C3738dq2 c3738dq2, int i2, FT0 ft0, InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(1);
        this.S = list;
        this.Q = i;
        this.T = c3738dq2;
        this.R = i2;
        this.U = ft0;
        this.V = interfaceC0139Bi0;
    }
}
