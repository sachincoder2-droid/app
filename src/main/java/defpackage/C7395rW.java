package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: rW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7395rW extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public Object S;
    public Serializable T;
    public Object U;
    public Object V;
    public Iterator W;
    public int X;
    public int Y;
    public final /* synthetic */ PW Z;
    public final /* synthetic */ C5410k52 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7395rW(PW pw, C5410k52 c5410k52, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.Z = pw;
        this.a0 = c5410k52;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        return new C7395rW(this.Z, this.a0, (InterfaceC4174fU) obj).u(UG2.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:38:0x0100 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0101  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x009f->B:50:?, LOOP_END, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC0460Ek1 interfaceC0460Ek1A;
        C4696hQ1 c4696hQ1;
        C5766lQ1 c5766lQ1;
        C5766lQ1 c5766lQ2;
        Iterator it;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        C4696hQ1 c4696hQ2;
        C5766lQ1 c5766lQ3;
        C7128qW c7128qW;
        C0772Hk1 c0772Hk1;
        C5766lQ1 c5766lQ4;
        C4696hQ1 c4696hQ3;
        InterfaceC0555Fi0 interfaceC0555Fi0;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        Object obj2;
        int iHashCode;
        Integer numA;
        int i;
        XU xu = XU.O;
        int i2 = this.Y;
        C5410k52 c5410k52 = this.a0;
        PW pw = this.Z;
        if (i2 != 0) {
            if (i2 == 1) {
                c5766lQ1 = (C5766lQ1) this.V;
                c5766lQ2 = (C5766lQ1) this.U;
                c4696hQ1 = (C4696hQ1) this.T;
                interfaceC0460Ek1A = (InterfaceC0460Ek1) this.S;
                Gg3.i(obj);
            } else if (i2 == 2) {
                it = this.W;
                c7128qW = (C7128qW) this.V;
                c5766lQ3 = (C5766lQ1) this.U;
                c4696hQ2 = (C4696hQ1) this.T;
                interfaceC0460Ek1 = (InterfaceC0460Ek1) this.S;
                Gg3.i(obj);
                while (it.hasNext()) {
                    interfaceC0555Fi0 = (InterfaceC0555Fi0) it.next();
                    this.S = interfaceC0460Ek1;
                    this.T = c4696hQ2;
                    this.U = c5766lQ3;
                    this.V = c7128qW;
                    this.W = it;
                    this.Y = 2;
                    if (interfaceC0555Fi0.j(c7128qW, this) == xu) {
                        return xu;
                    }
                }
                c5766lQ2 = c5766lQ3;
                c4696hQ1 = c4696hQ2;
                interfaceC0460Ek1A = interfaceC0460Ek1;
                c5410k52.Q = null;
                this.S = c4696hQ1;
                this.T = c5766lQ2;
                this.U = interfaceC0460Ek1A;
                this.V = null;
                this.W = null;
                this.Y = 3;
                c0772Hk1 = (C0772Hk1) interfaceC0460Ek1A;
                if (c0772Hk1.d(this, null) == xu) {
                    return xu;
                }
                c5766lQ4 = c5766lQ2;
                c4696hQ3 = c4696hQ1;
                interfaceC0460Ek2 = c0772Hk1;
                c4696hQ3.O = true;
                ((C0772Hk1) interfaceC0460Ek2).f(null);
                obj2 = c5766lQ4.O;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                C1252Ma2 c1252Ma2F = pw.f();
                this.S = obj2;
                this.T = null;
                this.U = null;
                this.X = iHashCode;
                this.Y = 4;
                numA = c1252Ma2F.a();
                if (numA == xu) {
                    return xu;
                }
                i = iHashCode;
                obj = numA;
            } else if (i2 == 3) {
                InterfaceC0460Ek1 interfaceC0460Ek3 = (InterfaceC0460Ek1) this.U;
                c5766lQ4 = (C5766lQ1) this.T;
                c4696hQ3 = (C4696hQ1) this.S;
                Gg3.i(obj);
                interfaceC0460Ek2 = interfaceC0460Ek3;
                try {
                    c4696hQ3.O = true;
                    ((C0772Hk1) interfaceC0460Ek2).f(null);
                    obj2 = c5766lQ4.O;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    C1252Ma2 c1252Ma2F2 = pw.f();
                    this.S = obj2;
                    this.T = null;
                    this.U = null;
                    this.X = iHashCode;
                    this.Y = 4;
                    numA = c1252Ma2F2.a();
                    if (numA == xu) {
                        return xu;
                    }
                    i = iHashCode;
                    obj = numA;
                } catch (Throwable th) {
                    ((C0772Hk1) interfaceC0460Ek2).f(null);
                    throw th;
                }
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.X;
                obj2 = this.S;
                Gg3.i(obj);
            }
            return new C4450gW(obj2, i, ((Number) obj).intValue());
        }
        Gg3.i(obj);
        interfaceC0460Ek1A = AbstractC9162y53.a();
        c4696hQ1 = new C4696hQ1();
        c5766lQ1 = new C5766lQ1();
        this.S = interfaceC0460Ek1A;
        this.T = c4696hQ1;
        this.U = c5766lQ1;
        this.V = c5766lQ1;
        this.Y = 1;
        obj = PW.e(pw, true, this);
        if (obj == xu) {
            return xu;
        }
        c5766lQ2 = c5766lQ1;
        c5766lQ1.O = ((C4450gW) obj).b;
        C7128qW c7128qW2 = new C7128qW(interfaceC0460Ek1A, c4696hQ1, c5766lQ2, pw);
        List list = (List) c5410k52.Q;
        if (list != null) {
            it = list.iterator();
            interfaceC0460Ek1 = interfaceC0460Ek1A;
            c4696hQ2 = c4696hQ1;
            c5766lQ3 = c5766lQ2;
            c7128qW = c7128qW2;
            while (it.hasNext()) {
                interfaceC0555Fi0 = (InterfaceC0555Fi0) it.next();
                this.S = interfaceC0460Ek1;
                this.T = c4696hQ2;
                this.U = c5766lQ3;
                this.V = c7128qW;
                this.W = it;
                this.Y = 2;
                if (interfaceC0555Fi0.j(c7128qW, this) == xu) {
                    return xu;
                }
            }
            c5766lQ2 = c5766lQ3;
            c4696hQ1 = c4696hQ2;
            interfaceC0460Ek1A = interfaceC0460Ek1;
        }
        c5410k52.Q = null;
        this.S = c4696hQ1;
        this.T = c5766lQ2;
        this.U = interfaceC0460Ek1A;
        this.V = null;
        this.W = null;
        this.Y = 3;
        c0772Hk1 = (C0772Hk1) interfaceC0460Ek1A;
        if (c0772Hk1.d(this, null) == xu) {
            return xu;
        }
        c5766lQ4 = c5766lQ2;
        c4696hQ3 = c4696hQ1;
        interfaceC0460Ek2 = c0772Hk1;
        c4696hQ3.O = true;
        ((C0772Hk1) interfaceC0460Ek2).f(null);
        obj2 = c5766lQ4.O;
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        C1252Ma2 c1252Ma2F3 = pw.f();
        this.S = obj2;
        this.T = null;
        this.U = null;
        this.X = iHashCode;
        this.Y = 4;
        numA = c1252Ma2F3.a();
        if (numA == xu) {
            return xu;
        }
        i = iHashCode;
        obj = numA;
        return new C4450gW(obj2, i, ((Number) obj).intValue());
    }
}
