package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Jb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0943Jb0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C1404Nm2 S;
    public final /* synthetic */ C9465zD1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0943Jb0(C1404Nm2 c1404Nm2, C9465zD1 c9465zD1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c1404Nm2;
        this.T = c9465zD1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0943Jb0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0943Jb0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z = true;
        Gg3.i(obj);
        C9561zb0 c9561zb0 = C9561zb0.a;
        String str = this.S.a;
        C9465zD1 c9465zD1 = this.T;
        String str2 = c9465zD1.a;
        String str3 = c9465zD1.b;
        synchronized (C9561zb0.h) {
            Iterator it = C9561zb0.j.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (AbstractC2894ag3.b(((C1404Nm2) it.next()).a, str)) {
                    break;
                }
                i++;
            }
            if (i < 0) {
                z = false;
            } else {
                ArrayList arrayList = new ArrayList(C9561zb0.j);
                C1404Nm2 c1404Nm2 = (C1404Nm2) arrayList.get(i);
                arrayList.set(i, new C1404Nm2(c1404Nm2.a, c1404Nm2.b, c1404Nm2.c, c1404Nm2.d, c1404Nm2.e, c1404Nm2.f, AbstractC5868ln2.p0(80, AbstractC5868ln2.s0(str2).toString()), AbstractC5868ln2.p0(24, AbstractC5868ln2.s0(str3).toString())));
                C9561zb0 c9561zb1 = C9561zb0.a;
                C9561zb0.g(arrayList);
                C9561zb0.j = arrayList;
            }
        }
        return Boolean.valueOf(z);
    }
}
