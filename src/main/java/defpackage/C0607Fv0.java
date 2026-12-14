package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: Fv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0607Fv0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0772Hk1 S;
    public C1750Qv0 T;
    public InterfaceC0035Ai0 U;
    public C5230jQ1 V;
    public C5230jQ1 W;
    public C5230jQ1 X;
    public int Y;
    public final /* synthetic */ C1750Qv0 Z;
    public final /* synthetic */ InterfaceC0035Ai0 a0;
    public final /* synthetic */ C5230jQ1 b0;
    public final /* synthetic */ C5230jQ1 c0;
    public final /* synthetic */ C5230jQ1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0607Fv0(C1750Qv0 c1750Qv0, InterfaceC0035Ai0 interfaceC0035Ai0, C5230jQ1 c5230jQ1, C5230jQ1 c5230jQ2, C5230jQ1 c5230jQ3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Z = c1750Qv0;
        this.a0 = interfaceC0035Ai0;
        this.b0 = c5230jQ1;
        this.c0 = c5230jQ2;
        this.d0 = c5230jQ3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0607Fv0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0607Fv0(this.Z, this.a0, this.b0, this.c0, this.d0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C1750Qv0 c1750Qv0;
        C0772Hk1 c0772Hk1;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        C5230jQ1 c5230jQ1;
        C5230jQ1 c5230jQ2;
        C5230jQ1 c5230jQ3;
        XU xu = XU.O;
        int i = this.Y;
        if (i == 0) {
            Gg3.i(obj);
            c1750Qv0 = this.Z;
            c0772Hk1 = c1750Qv0.j;
            this.S = c0772Hk1;
            this.T = c1750Qv0;
            interfaceC0035Ai0 = this.a0;
            this.U = interfaceC0035Ai0;
            c5230jQ1 = this.b0;
            this.V = c5230jQ1;
            c5230jQ2 = this.c0;
            this.W = c5230jQ2;
            C5230jQ1 c5230jQ4 = this.d0;
            this.X = c5230jQ4;
            this.Y = 1;
            if (c0772Hk1.d(this, null) == xu) {
                return xu;
            }
            c5230jQ3 = c5230jQ4;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5230jQ3 = this.X;
            c5230jQ2 = this.W;
            c5230jQ1 = this.V;
            interfaceC0035Ai0 = this.U;
            c1750Qv0 = this.T;
            c0772Hk1 = this.S;
            Gg3.i(obj);
        }
        C1750Qv0 c1750Qv1 = c1750Qv0;
        C0772Hk1 c0772Hk2 = c0772Hk1;
        try {
            C1750Qv0.b(c1750Qv1);
            Collection<C2286Vz0> collection = (Collection) interfaceC0035Ai0.a();
            c5230jQ1.O = collection.size();
            HashMap map = new HashMap(collection.size() * 2);
            for (C2286Vz0 c2286Vz0 : collection) {
                map.put(new Long(c2286Vz0.a), c2286Vz0);
            }
            Set setKeySet = c1750Qv1.k.keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : setKeySet) {
                if (!map.containsKey((Long) obj2)) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (C1750Qv0.c(c1750Qv1, ((Long) it.next()).longValue())) {
                    c5230jQ2.O++;
                }
            }
            for (C2286Vz0 c2286Vz1 : collection) {
                if (c1750Qv1.q(c2286Vz1.a, c2286Vz1.b, c2286Vz1.c, c2286Vz1.d)) {
                    c5230jQ3.O++;
                }
            }
            c1750Qv1.f();
            return UG2.a;
        } finally {
            c0772Hk2.f(null);
        }
    }
}
