package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: Ma2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1252Ma2 {
    public final C0772Hk1 a = AbstractC9162y53.a();
    public final LS1 b = new LS1(4);
    public final C0539Fe0 c = new C0539Fe0(new C1149La2(2, null), 1);

    public final Integer a() {
        return new Integer(((AtomicInteger) this.b.O).get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        C0941Ja2 c0941Ja2;
        C0772Hk1 c0772Hk1;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        if (interfaceC4174fU instanceof C0941Ja2) {
            c0941Ja2 = (C0941Ja2) interfaceC4174fU;
            int i = c0941Ja2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0941Ja2.V = i - Integer.MIN_VALUE;
            } else {
                c0941Ja2 = new C0941Ja2(this, interfaceC4174fU);
            }
        } else {
            c0941Ja2 = new C0941Ja2(this, interfaceC4174fU);
        }
        Object obj = c0941Ja2.T;
        XU xu = XU.O;
        int i2 = c0941Ja2.V;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                c0941Ja2.R = interfaceC0139Bi0;
                c0772Hk1 = this.a;
                c0941Ja2.S = c0772Hk1;
                c0941Ja2.V = 1;
                if (c0772Hk1.d(c0941Ja2, null) == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek1 = (InterfaceC0460Ek1) c0941Ja2.R;
                    try {
                        Gg3.i(obj);
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        throw th;
                    }
                }
                C0772Hk1 c0772Hk2 = c0941Ja2.S;
                InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) c0941Ja2.R;
                Gg3.i(obj);
                c0772Hk1 = c0772Hk2;
                interfaceC0139Bi0 = interfaceC0139Bi1;
            }
            c0941Ja2.R = c0772Hk1;
            c0941Ja2.S = null;
            c0941Ja2.V = 2;
            Object objK = interfaceC0139Bi0.k(c0941Ja2);
            if (objK == xu) {
                return xu;
            }
            C0772Hk1 c0772Hk3 = c0772Hk1;
            obj = objK;
            interfaceC0460Ek1 = c0772Hk3;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return obj;
        } catch (Throwable th3) {
            C0772Hk1 c0772Hk4 = c0772Hk1;
            th = th3;
            interfaceC0460Ek1 = c0772Hk4;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C1045Ka2 c1045Ka2;
        C0772Hk1 c0772Hk1;
        Throwable th;
        boolean z;
        if (interfaceC4174fU instanceof C1045Ka2) {
            c1045Ka2 = (C1045Ka2) interfaceC4174fU;
            int i = c1045Ka2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1045Ka2.V = i - Integer.MIN_VALUE;
            } else {
                c1045Ka2 = new C1045Ka2(this, interfaceC4174fU);
            }
        } else {
            c1045Ka2 = new C1045Ka2(this, interfaceC4174fU);
        }
        Object obj = c1045Ka2.T;
        Object obj2 = XU.O;
        int i2 = c1045Ka2.V;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = c1045Ka2.S;
            c0772Hk1 = c1045Ka2.R;
            try {
                Gg3.i(obj);
                if (z) {
                    c0772Hk1.f(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z) {
                    c0772Hk1.f(null);
                }
                throw th;
            }
        }
        Gg3.i(obj);
        C0772Hk1 c0772Hk2 = this.a;
        boolean zE = c0772Hk2.e(null);
        try {
            Object objValueOf = Boolean.valueOf(zE);
            c1045Ka2.R = c0772Hk2;
            c1045Ka2.S = zE;
            c1045Ka2.V = 1;
            Object objJ = interfaceC0555Fi0.j(objValueOf, c1045Ka2);
            if (objJ == obj2) {
                return obj2;
            }
            c0772Hk1 = c0772Hk2;
            obj = objJ;
            z = zE;
            if (z) {
                c0772Hk1.f(null);
            }
            return obj;
        } catch (Throwable th3) {
            c0772Hk1 = c0772Hk2;
            th = th3;
            z = zE;
            if (z) {
                c0772Hk1.f(null);
            }
            throw th;
        }
    }
}
