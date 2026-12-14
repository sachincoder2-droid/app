package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Ak1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0044Ak1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC0460Ek1 S;
    public Object T;
    public Object U;
    public C0148Bk1 V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ EnumC8802wk1 Y;
    public final /* synthetic */ C0148Bk1 Z;
    public final /* synthetic */ InterfaceC0555Fi0 a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0044Ak1(EnumC8802wk1 enumC8802wk1, C0148Bk1 c0148Bk1, InterfaceC0555Fi0 interfaceC0555Fi0, Object obj, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Y = enumC8802wk1;
        this.Z = c0148Bk1;
        this.a0 = interfaceC0555Fi0;
        this.b0 = obj;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0044Ak1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0044Ak1 c0044Ak1 = new C0044Ak1(this.Y, this.Z, this.a0, this.b0, interfaceC4174fU);
        c0044Ak1.X = obj;
        return c0044Ak1;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C0148Bk1 c0148Bk1;
        Object obj2;
        C9070xk1 c9070xk1;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0555Fi0 interfaceC0555Fi0;
        C9070xk1 c9070xk2;
        C0148Bk1 c0148Bk2;
        Throwable th;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        XU xu = XU.O;
        ?? r1 = this.W;
        try {
            try {
                if (r1 == 0) {
                    Gg3.i(obj);
                    C9070xk1 c9070xk3 = new C9070xk1(this.Y, (SD0) ((WU) this.X).i().N(Rg3.X));
                    loop2: while (true) {
                        c0148Bk1 = this.Z;
                        AtomicReference atomicReference3 = c0148Bk1.a;
                        C9070xk1 c9070xk4 = (C9070xk1) atomicReference3.get();
                        if (c9070xk4 != null && c9070xk3.a.compareTo(c9070xk4.a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(c9070xk4, c9070xk3)) {
                                if (c9070xk4 != null) {
                                    c9070xk4.b.g(new XL0("Mutation interrupted", 2));
                                }
                                this.X = c9070xk3;
                                C0772Hk1 c0772Hk1 = c0148Bk1.b;
                                this.S = c0772Hk1;
                                InterfaceC0555Fi0 interfaceC0555Fi1 = this.a0;
                                this.T = interfaceC0555Fi1;
                                Object obj3 = this.b0;
                                this.U = obj3;
                                this.V = c0148Bk1;
                                this.W = 1;
                                if (c0772Hk1.d(this, null) != xu) {
                                    obj2 = obj3;
                                    c9070xk1 = c9070xk3;
                                    interfaceC0460Ek1 = c0772Hk1;
                                    interfaceC0555Fi0 = interfaceC0555Fi1;
                                    break loop2;
                                }
                                return xu;
                            }
                        } while (atomicReference3.get() == c9070xk4);
                    }
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c0148Bk2 = (C0148Bk1) this.T;
                        interfaceC0460Ek1 = this.S;
                        c9070xk2 = (C9070xk1) this.X;
                        try {
                            Gg3.i(obj);
                            atomicReference2 = c0148Bk2.a;
                            while (!atomicReference2.compareAndSet(c9070xk2, null) && atomicReference2.get() == c9070xk2) {
                            }
                            ((C0772Hk1) interfaceC0460Ek1).f(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = c0148Bk2.a;
                            while (!atomicReference.compareAndSet(c9070xk2, null)) {
                            }
                            throw th;
                        }
                    }
                    C0148Bk1 c0148Bk3 = this.V;
                    obj2 = this.U;
                    interfaceC0555Fi0 = (InterfaceC0555Fi0) this.T;
                    InterfaceC0460Ek1 interfaceC0460Ek2 = this.S;
                    c9070xk1 = (C9070xk1) this.X;
                    Gg3.i(obj);
                    c0148Bk1 = c0148Bk3;
                    interfaceC0460Ek1 = interfaceC0460Ek2;
                }
                this.X = c9070xk1;
                this.S = interfaceC0460Ek1;
                this.T = c0148Bk1;
                this.U = null;
                this.V = null;
                this.W = 2;
                Object objJ = interfaceC0555Fi0.j(obj2, this);
                if (objJ == xu) {
                    return xu;
                }
                c0148Bk2 = c0148Bk1;
                obj = objJ;
                c9070xk2 = c9070xk1;
                atomicReference2 = c0148Bk2.a;
                while (!atomicReference2.compareAndSet(c9070xk2, null)) {
                }
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                return obj;
            } catch (Throwable th3) {
                c9070xk2 = c9070xk1;
                c0148Bk2 = c0148Bk1;
                th = th3;
                atomicReference = c0148Bk2.a;
                while (!atomicReference.compareAndSet(c9070xk2, null) && atomicReference.get() == c9070xk2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ((C0772Hk1) r1).f(null);
            throw th4;
        }
    }
}
