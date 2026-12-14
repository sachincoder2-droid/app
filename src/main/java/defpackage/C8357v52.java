package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: v52, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8357v52 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0139Bi0 U;
    public final /* synthetic */ AtomicReference V;
    public final /* synthetic */ InterfaceC0555Fi0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8357v52(InterfaceC0139Bi0 interfaceC0139Bi0, AtomicReference atomicReference, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC0139Bi0;
        this.V = atomicReference;
        this.W = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8357v52) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8357v52 c8357v52 = new C8357v52(this.U, this.V, this.W, interfaceC4174fU);
        c8357v52.T = obj;
        return c8357v52;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        C8089u52 c8089u52;
        SD0 sd0;
        C8089u52 c8089u53;
        XU xu = XU.O;
        int i = this.S;
        AtomicReference atomicReference = this.V;
        try {
            if (i == 0) {
                Gg3.i(obj);
                WU wu = (WU) this.T;
                c8089u52 = new C8089u52(AbstractC7981tg3.i(wu.i()), this.U.k(wu));
                C8089u52 c8089u54 = (C8089u52) atomicReference.getAndSet(c8089u52);
                if (c8089u54 != null && (sd0 = c8089u54.a) != null) {
                    this.T = c8089u52;
                    this.S = 1;
                    if (AbstractC7981tg3.f(sd0, this) == xu) {
                        return xu;
                    }
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c8089u53 = (C8089u52) this.T;
                    try {
                        Gg3.i(obj);
                        while (!atomicReference.compareAndSet(c8089u53, null) && atomicReference.get() == c8089u53) {
                        }
                        return obj;
                    } catch (Throwable th) {
                        th = th;
                        while (!atomicReference.compareAndSet(c8089u53, null) && atomicReference.get() == c8089u53) {
                        }
                        throw th;
                    }
                }
                c8089u52 = (C8089u52) this.T;
                Gg3.i(obj);
            }
            InterfaceC0555Fi0 interfaceC0555Fi0 = this.W;
            Object obj2 = c8089u52.b;
            this.T = c8089u52;
            this.S = 2;
            obj = interfaceC0555Fi0.j(obj2, this);
            if (obj == xu) {
                return xu;
            }
            c8089u53 = c8089u52;
            while (!atomicReference.compareAndSet(c8089u53, null)) {
            }
            return obj;
        } catch (Throwable th2) {
            th = th2;
            c8089u53 = c8089u52;
            while (!atomicReference.compareAndSet(c8089u53, null)) {
            }
            throw th;
        }
    }
}
