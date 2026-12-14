package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Nr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1423Nr1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3211bs1 T;
    public final /* synthetic */ C6932pl2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1423Nr1(C3211bs1 c3211bs1, C6932pl2 c6932pl2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3211bs1;
        this.U = c6932pl2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1423Nr1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1423Nr1(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        XU xu = XU.O;
        int i = this.S;
        try {
            try {
                if (i == 0) {
                    Gg3.i(obj);
                    EU1 eu1 = this.T.d;
                    C6932pl2 c6932pl2 = this.U;
                    String str2 = c6932pl2.a;
                    boolean z = c6932pl2.b;
                    this.S = 1;
                    obj = ((C7194qk0) eu1).b(this, str2, z);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                str = (String) obj;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                str = null;
            }
            if (str != null) {
                this.T.c.d(this.U.a, str);
            } else {
                C3211bs1 c3211bs1 = this.T;
                Object obj2 = c3211bs1.l;
                C6932pl2 c6932pl3 = this.U;
                synchronized (obj2) {
                    c3211bs1.n.put(c6932pl3.a, new Long(((Number) c3211bs1.i.a()).longValue() + 120000));
                }
            }
            C3211bs1 c3211bs2 = this.T;
            Object obj3 = c3211bs2.l;
            C6932pl2 c6932pl4 = this.U;
            synchronized (obj3) {
            }
            return UG2.a;
        } catch (Throwable th) {
            C3211bs1 c3211bs3 = this.T;
            Object obj4 = c3211bs3.l;
            C6932pl2 c6932pl5 = this.U;
            synchronized (obj4) {
                throw th;
            }
        }
    }
}
