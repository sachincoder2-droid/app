package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: He1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0748He1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C2203Ve1 S;
    public Iterator T;
    public int U;
    public final /* synthetic */ C2203Ve1 V;
    public final /* synthetic */ long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0748He1(C2203Ve1 c2203Ve1, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c2203Ve1;
        this.W = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0748He1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0748He1(this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object next;
        Iterator it;
        C2203Ve1 c2203Ve1;
        XU xu = XU.O;
        int i = this.U;
        if (i == 0) {
            Gg3.i(obj);
            C2203Ve1 c2203Ve2 = this.V;
            Object obj2 = c2203Ve2.e;
            long j = this.W;
            synchronized (obj2) {
                try {
                    LJ2 lj2H = c2203Ve2.h();
                    Iterator it2 = lj2H.b.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (((JJ2) next).a != j);
                    JJ2 jj2 = (JJ2) next;
                    if (jj2 == null) {
                        return Boolean.FALSE;
                    }
                    List list = lj2H.c;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        if (((IJ2) obj3).b == j) {
                            arrayList.add(obj3);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(new Long(((IJ2) it3.next()).a));
                    }
                    c2203Ve2.j(C2203Ve1.a(c2203Ve2, lj2H, j));
                    if (jj2.d.length() > 0) {
                        new File(this.V.c, jj2.d).delete();
                    }
                    C2203Ve1 c2203Ve3 = this.V;
                    it = arrayList2.iterator();
                    c2203Ve1 = c2203Ve3;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.T;
            c2203Ve1 = this.S;
            Gg3.i(obj);
        }
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            C1750Qv0 c1750Qv0 = c2203Ve1.k;
            this.S = c2203Ve1;
            this.T = it;
            this.U = 1;
            if (c1750Qv0.k(jLongValue, this) == xu) {
                return xu;
            }
        }
        return Boolean.TRUE;
    }
}
