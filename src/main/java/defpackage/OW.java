package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class OW extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C5230jQ1 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C5230jQ1 V;
    public final /* synthetic */ PW W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OW(C5230jQ1 c5230jQ1, PW pw, Object obj, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c5230jQ1;
        this.W = pw;
        this.X = obj;
        this.Y = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((OW) r((InterfaceC4174fU) obj2, (C6683oq1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        OW ow = new OW(this.V, this.W, this.X, this.Y, interfaceC4174fU);
        ow.U = obj;
        return ow;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0069  */
    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C5230jQ1 c5230jQ1;
        C6683oq1 c6683oq1;
        int iHashCode;
        XU xu = XU.O;
        int i = this.T;
        Object obj2 = this.X;
        PW pw = this.W;
        C5230jQ1 c5230jQ2 = this.V;
        if (i != 0) {
            if (i == 1) {
                c5230jQ1 = this.S;
                c6683oq1 = (C6683oq1) this.U;
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            if (this.Y) {
                LS1 ls1 = pw.U;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                ls1.n(new C4450gW(obj2, iHashCode, c5230jQ2.O));
            }
            return UG2.a;
        }
        Gg3.i(obj);
        C6683oq1 c6683oq2 = (C6683oq1) this.U;
        C1252Ma2 c1252Ma2F = pw.f();
        this.U = c6683oq2;
        this.S = c5230jQ2;
        this.T = 1;
        Integer num = new Integer(((AtomicInteger) c1252Ma2F.b.O).incrementAndGet());
        if (num == xu) {
            return xu;
        }
        c5230jQ1 = c5230jQ2;
        c6683oq1 = c6683oq2;
        obj = num;
        c5230jQ1.O = ((Number) obj).intValue();
        this.U = null;
        this.S = null;
        this.T = 2;
        if (c6683oq1.b(this, obj2) == xu) {
            return xu;
        }
        if (this.Y) {
            LS1 ls2 = pw.U;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            ls2.n(new C4450gW(obj2, iHashCode, c5230jQ2.O));
        }
        return UG2.a;
    }
}
