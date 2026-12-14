package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: jG1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5190jG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5730lH1 S;
    public final /* synthetic */ InterfaceC4414gN T;
    public final /* synthetic */ InterfaceC0139Bi0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5190jG1(C5730lH1 c5730lH1, C4682hN c4682hN, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5730lH1;
        this.T = c4682hN;
        this.U = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5190jG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5190jG1(this.S, (C4682hN) this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5730lH1 c5730lH1 = this.S;
        C7098qO1 c7098qO1 = c5730lH1.E;
        int i = -1;
        if (c7098qO1 == null || !c5730lH1.F) {
            return new Integer(-1);
        }
        int iIncrementAndGet = c5730lH1.S.incrementAndGet();
        Integer num = new Integer(iIncrementAndGet);
        ConcurrentHashMap concurrentHashMap = c5730lH1.T;
        concurrentHashMap.put(num, this.T);
        if (c7098qO1.j((String) this.U.k(new Integer(iIncrementAndGet)))) {
            i = iIncrementAndGet;
        } else {
            concurrentHashMap.remove(new Integer(iIncrementAndGet));
        }
        return new Integer(i);
    }
}
