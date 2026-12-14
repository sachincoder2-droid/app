package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: zk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9606zk1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC0460Ek1 S;
    public Object T;
    public C0252Ck1 U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ int X;
    public final /* synthetic */ C0252Ck1 Y;
    public final /* synthetic */ InterfaceC0139Bi0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9606zk1(int i, C0252Ck1 c0252Ck1, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = i;
        this.Y = c0252Ck1;
        this.Z = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9606zk1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9606zk1 c9606zk1 = new C9606zk1(this.X, this.Y, this.Z, interfaceC4174fU);
        c9606zk1.W = obj;
        return c9606zk1;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C0252Ck1 c0252Ck1;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        C9338yk1 c9338yk1;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        C9338yk1 c9338yk2;
        C0252Ck1 c0252Ck2;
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
                    C9338yk1 c9338yk3 = new C9338yk1(this.X, (SD0) ((WU) this.W).i().N(Rg3.X));
                    loop2: while (true) {
                        c0252Ck1 = this.Y;
                        AtomicReference atomicReference3 = c0252Ck1.a;
                        C9338yk1 c9338yk4 = (C9338yk1) atomicReference3.get();
                        if (c9338yk4 != null) {
                            int i = c9338yk3.a;
                            int i2 = c9338yk4.a;
                            if (i == 0 || i2 == 0) {
                                throw null;
                            }
                            if (i - i2 < 0) {
                                throw new CancellationException("Current mutation had a higher priority");
                            }
                        }
                        do {
                            if (atomicReference3.compareAndSet(c9338yk4, c9338yk3)) {
                                if (c9338yk4 != null) {
                                    c9338yk4.b.g(new XL0("Mutation interrupted", 3));
                                }
                                this.W = c9338yk3;
                                C0772Hk1 c0772Hk1 = c0252Ck1.b;
                                this.S = c0772Hk1;
                                InterfaceC0139Bi0 interfaceC0139Bi1 = this.Z;
                                this.T = interfaceC0139Bi1;
                                this.U = c0252Ck1;
                                this.V = 1;
                                if (c0772Hk1.d(this, null) != xu) {
                                    interfaceC0139Bi0 = interfaceC0139Bi1;
                                    c9338yk1 = c9338yk3;
                                    interfaceC0460Ek1 = c0772Hk1;
                                    break loop2;
                                }
                                return xu;
                            }
                        } while (atomicReference3.get() == c9338yk4);
                    }
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c0252Ck2 = (C0252Ck1) this.T;
                        InterfaceC0460Ek1 interfaceC0460Ek4 = this.S;
                        c9338yk2 = (C9338yk1) this.W;
                        try {
                            Gg3.i(obj);
                            interfaceC0460Ek3 = interfaceC0460Ek4;
                            atomicReference2 = c0252Ck2.a;
                            while (!atomicReference2.compareAndSet(c9338yk2, null) && atomicReference2.get() == c9338yk2) {
                            }
                            ((C0772Hk1) interfaceC0460Ek3).f(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = c0252Ck2.a;
                            while (!atomicReference.compareAndSet(c9338yk2, null)) {
                            }
                            throw th;
                        }
                    }
                    C0252Ck1 c0252Ck3 = this.U;
                    interfaceC0139Bi0 = (InterfaceC0139Bi0) this.T;
                    InterfaceC0460Ek1 interfaceC0460Ek5 = this.S;
                    c9338yk1 = (C9338yk1) this.W;
                    Gg3.i(obj);
                    c0252Ck1 = c0252Ck3;
                    interfaceC0460Ek1 = interfaceC0460Ek5;
                }
                this.W = c9338yk1;
                this.S = interfaceC0460Ek2;
                this.T = c0252Ck1;
                this.U = null;
                this.V = 2;
                Object objK = interfaceC0139Bi0.k(this);
                if (objK == xu) {
                    return xu;
                }
                c0252Ck2 = c0252Ck1;
                obj = objK;
                c9338yk2 = c9338yk1;
                interfaceC0460Ek3 = interfaceC0460Ek2;
                atomicReference2 = c0252Ck2.a;
                while (!atomicReference2.compareAndSet(c9338yk2, null)) {
                }
                ((C0772Hk1) interfaceC0460Ek3).f(null);
                return obj;
            } catch (Throwable th3) {
                c9338yk2 = c9338yk1;
                c0252Ck2 = c0252Ck1;
                th = th3;
                atomicReference = c0252Ck2.a;
                while (!atomicReference.compareAndSet(c9338yk2, null) && atomicReference.get() == c9338yk2) {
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
