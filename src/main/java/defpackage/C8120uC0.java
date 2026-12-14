package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: uC0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8120uC0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC0460Ek1 S;
    public Object T;
    public C8388vC0 U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ EnumC8802wk1 X;
    public final /* synthetic */ C8388vC0 Y;
    public final /* synthetic */ InterfaceC0139Bi0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8120uC0(EnumC8802wk1 enumC8802wk1, C8388vC0 c8388vC0, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = enumC8802wk1;
        this.Y = c8388vC0;
        this.Z = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8120uC0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8120uC0 c8120uC0 = new C8120uC0(this.X, this.Y, this.Z, interfaceC4174fU);
        c8120uC0.W = obj;
        return c8120uC0;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C8388vC0 c8388vC0;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        C7852tC0 c7852tC0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        C7852tC0 c7852tC1;
        C8388vC0 c8388vC1;
        Throwable th;
        AtomicReference atomicReference;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        AtomicReference atomicReference2;
        XU xu = XU.O;
        ?? r1 = this.V;
        try {
            try {
                if (r1 == 0) {
                    Gg3.i(obj);
                    C7852tC0 c7852tC2 = new C7852tC0(this.X, (SD0) ((WU) this.W).i().N(Rg3.X));
                    loop2: while (true) {
                        c8388vC0 = this.Y;
                        AtomicReference atomicReference3 = c8388vC0.a;
                        C7852tC0 c7852tC3 = (C7852tC0) atomicReference3.get();
                        if (c7852tC3 != null && c7852tC2.a.compareTo(c7852tC3.a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(c7852tC3, c7852tC2)) {
                                if (c7852tC3 != null) {
                                    c7852tC3.b.g(null);
                                }
                                this.W = c7852tC2;
                                C0772Hk1 c0772Hk1 = c8388vC0.b;
                                this.S = c0772Hk1;
                                InterfaceC0139Bi0 interfaceC0139Bi1 = this.Z;
                                this.T = interfaceC0139Bi1;
                                this.U = c8388vC0;
                                this.V = 1;
                                if (c0772Hk1.d(this, null) != xu) {
                                    interfaceC0139Bi0 = interfaceC0139Bi1;
                                    c7852tC0 = c7852tC2;
                                    interfaceC0460Ek1 = c0772Hk1;
                                    break loop2;
                                }
                                return xu;
                            }
                        } while (atomicReference3.get() == c7852tC3);
                    }
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c8388vC1 = (C8388vC0) this.T;
                        InterfaceC0460Ek1 interfaceC0460Ek4 = this.S;
                        c7852tC1 = (C7852tC0) this.W;
                        try {
                            Gg3.i(obj);
                            interfaceC0460Ek3 = interfaceC0460Ek4;
                            atomicReference2 = c8388vC1.a;
                            while (!atomicReference2.compareAndSet(c7852tC1, null) && atomicReference2.get() == c7852tC1) {
                            }
                            ((C0772Hk1) interfaceC0460Ek3).f(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = c8388vC1.a;
                            while (!atomicReference.compareAndSet(c7852tC1, null)) {
                            }
                            throw th;
                        }
                    }
                    C8388vC0 c8388vC2 = this.U;
                    interfaceC0139Bi0 = (InterfaceC0139Bi0) this.T;
                    InterfaceC0460Ek1 interfaceC0460Ek5 = this.S;
                    c7852tC0 = (C7852tC0) this.W;
                    Gg3.i(obj);
                    c8388vC0 = c8388vC2;
                    interfaceC0460Ek1 = interfaceC0460Ek5;
                }
                this.W = c7852tC0;
                this.S = interfaceC0460Ek2;
                this.T = c8388vC0;
                this.U = null;
                this.V = 2;
                Object objK = interfaceC0139Bi0.k(this);
                if (objK == xu) {
                    return xu;
                }
                c8388vC1 = c8388vC0;
                obj = objK;
                c7852tC1 = c7852tC0;
                interfaceC0460Ek3 = interfaceC0460Ek2;
                atomicReference2 = c8388vC1.a;
                while (!atomicReference2.compareAndSet(c7852tC1, null)) {
                }
                ((C0772Hk1) interfaceC0460Ek3).f(null);
                return obj;
            } catch (Throwable th3) {
                c7852tC1 = c7852tC0;
                c8388vC1 = c8388vC0;
                th = th3;
                atomicReference = c8388vC1.a;
                while (!atomicReference.compareAndSet(c7852tC1, null) && atomicReference.get() == c7852tC1) {
                }
                throw th;
            }
            interfaceC0460Ek2 = interfaceC0460Ek1;
        } catch (Throwable th4) {
            ((C0772Hk1) r1).f(null);
            throw th4;
        }
    }
}
