package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class AC extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C7147qa2 S;
    public int T;
    public final /* synthetic */ C7147qa2 U;
    public final /* synthetic */ InterfaceC0139Bi0 V;
    public final /* synthetic */ C2505Yc W;
    public final /* synthetic */ C8590vy1 X;
    public final /* synthetic */ C8590vy1 Y;
    public final /* synthetic */ InterfaceC2142Up0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AC(C7147qa2 c7147qa2, InterfaceC0139Bi0 interfaceC0139Bi0, C2505Yc c2505Yc, C8590vy1 c8590vy1, C8590vy1 c8590vy2, InterfaceC2142Up0 interfaceC2142Up0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c7147qa2;
        this.V = interfaceC0139Bi0;
        this.W = c2505Yc;
        this.X = c8590vy1;
        this.Y = c8590vy2;
        this.Z = interfaceC2142Up0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((AC) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new AC(this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        C7147qa2 c7147qa2;
        C7147qa2 c7147qa3;
        ArrayList arrayList;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        C8590vy1 c8590vy1;
        C5230jQ1 c5230jQ1;
        Set set;
        InterfaceC0139Bi0 interfaceC0139Bi1;
        C8590vy1 c8590vy2;
        C8590vy1 c8590vy3;
        InterfaceC0139Bi0 interfaceC0139Bi2;
        C8590vy1 c8590vy4;
        Iterator it;
        C5230jQ1 c5230jQ2;
        Set set2;
        XU xu = XU.O;
        int i = this.T;
        UG2 ug2 = UG2.a;
        InterfaceC0139Bi0 interfaceC0139Bi3 = this.V;
        C8590vy1 c8590vy5 = this.Y;
        try {
            if (i == 0) {
                Gg3.i(obj);
                c7147qa2 = this.U;
                if (c7147qa2 == null) {
                    return ug2;
                }
                C8590vy1 c8590vy6 = this.X;
                long jH = c8590vy6.h();
                long j = c7147qa2.a;
                if (j == jH || c7147qa2.d.size() < 2) {
                    return ug2;
                }
                c8590vy6.i(j);
                c8590vy5.i(j);
                interfaceC0139Bi3.k(Boolean.TRUE);
                Float f = new Float(0.0f);
                this.S = c7147qa2;
                this.T = 1;
                if (this.W.e(this, f) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        Gg3.i(obj);
                        interfaceC0139Bi0 = interfaceC0139Bi3;
                        c8590vy3 = c8590vy5;
                        c8590vy3.i(-1L);
                        interfaceC0139Bi0.k(Boolean.FALSE);
                        return ug2;
                    } catch (Throwable th) {
                        th = th;
                        interfaceC0139Bi1 = interfaceC0139Bi3;
                        c8590vy2 = c8590vy5;
                        c8590vy2.i(-1L);
                        interfaceC0139Bi1.k(Boolean.FALSE);
                        throw th;
                    }
                }
                c7147qa2 = this.S;
                Gg3.i(obj);
            }
            C9459zC c9459zC = new C9459zC(this.W, c7147qa3, AbstractC6552oM.k0(arrayList, new BT(22)), c5230jQ1, set, this.Z, null);
            this.S = null;
            this.T = 2;
            if (AbstractC8746wY2.h(c9459zC, this) == xu) {
                return xu;
            }
            c8590vy3 = c8590vy1;
            c8590vy3.i(-1L);
            interfaceC0139Bi0.k(Boolean.FALSE);
            return ug2;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0139Bi1 = interfaceC0139Bi0;
            c8590vy2 = c8590vy1;
            c8590vy2.i(-1L);
            interfaceC0139Bi1.k(Boolean.FALSE);
            throw th;
        }
        c7147qa3 = c7147qa2;
        List list = c7147qa3.g;
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new Integer(((Number) it2.next()).intValue() / 16));
        }
        Set setT0 = AbstractC6552oM.t0(arrayList2);
        C5230jQ1 c5230jQ3 = new C5230jQ1();
        c5230jQ3.O = -1;
        int i2 = c7147qa3.c.c;
        arrayList = new ArrayList();
        arrayList.add(new DV(0L, EnumC8377v92.b0, ((AbstractC9316yf3.i(i2, 0, 1000) / 1000.0f) * 0.65f) + 0.35f));
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = AbstractC6820pM.i(EnumC8377v92.c0, EnumC8377v92.d0).iterator();
        while (it3.hasNext()) {
            EnumC8377v92 enumC8377v92 = (EnumC8377v92) it3.next();
            Iterator it4 = AbstractC6552oM.k0(c7147qa3.j, new BT(21)).iterator();
            long j2 = Long.MIN_VALUE;
            DV dv = null;
            while (it4.hasNext()) {
                JA ja = (JA) it4.next();
                Iterator it5 = it4;
                EnumC8377v92 enumC8377v93 = ja.b == 3 ? EnumC8377v92.d0 : EnumC8377v92.c0;
                if (enumC8377v93 == enumC8377v92) {
                    it = it3;
                    long j3 = ja.a;
                    interfaceC0139Bi2 = interfaceC0139Bi3;
                    c8590vy4 = c8590vy5;
                    long j4 = ja.c;
                    c5230jQ2 = c5230jQ3;
                    set2 = setT0;
                    float fH = AbstractC9316yf3.h((float) Math.sqrt(AbstractC9316yf3.c(j4, 0L) / 9000.0d), 0.12f, 1.0f) * (enumC8377v93 == EnumC8377v92.d0 ? 0.8f : 1.0f);
                    if (dv == null || j3 - j2 >= 40) {
                        if (dv != null) {
                            arrayList3.add(dv);
                        }
                        dv = new DV(j3, enumC8377v93, fH);
                        setT0 = set2;
                        j2 = j3;
                    } else if (fH > dv.c) {
                        setT0 = set2;
                        dv = new DV(dv.a, enumC8377v93, fH);
                    }
                    it4 = it5;
                    it3 = it;
                    interfaceC0139Bi3 = interfaceC0139Bi2;
                    c8590vy5 = c8590vy4;
                    c5230jQ3 = c5230jQ2;
                } else {
                    interfaceC0139Bi2 = interfaceC0139Bi3;
                    c8590vy4 = c8590vy5;
                    it = it3;
                    c5230jQ2 = c5230jQ3;
                    set2 = setT0;
                }
                setT0 = set2;
                it4 = it5;
                it3 = it;
                interfaceC0139Bi3 = interfaceC0139Bi2;
                c8590vy5 = c8590vy4;
                c5230jQ3 = c5230jQ2;
            }
            InterfaceC0139Bi0 interfaceC0139Bi4 = interfaceC0139Bi3;
            C8590vy1 c8590vy7 = c8590vy5;
            Iterator it6 = it3;
            C5230jQ1 c5230jQ4 = c5230jQ3;
            Set set3 = setT0;
            if (dv != null) {
                arrayList3.add(dv);
            }
            setT0 = set3;
            it3 = it6;
            interfaceC0139Bi3 = interfaceC0139Bi4;
            c8590vy5 = c8590vy7;
            c5230jQ3 = c5230jQ4;
        }
        interfaceC0139Bi0 = interfaceC0139Bi3;
        c8590vy1 = c8590vy5;
        c5230jQ1 = c5230jQ3;
        set = setT0;
        AbstractC8159uM.u(AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList3, new BT(23)), 40), arrayList);
        List list2 = c7147qa3.f;
        int size = list2.size();
        for (int i3 = 0; i3 < size; i3++) {
            int iIntValue = ((Number) list2.get(i3)).intValue();
            Integer num = (Integer) AbstractC6552oM.L(i3, c7147qa3.g);
            if (num != null) {
                arrayList.add(new DV(num.intValue(), iIntValue != 18 ? iIntValue != 19 ? EnumC8377v92.e0 : EnumC8377v92.g0 : EnumC8377v92.f0));
            }
        }
    }
}
