package defpackage;

import java.util.List;

/* JADX INFO: renamed from: d32, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3527d32 extends MU1 implements InterfaceC0555Fi0 {
    public int Q;
    public /* synthetic */ Object R;
    public final /* synthetic */ InterfaceC9329yi1 S;
    public final /* synthetic */ C0991Jn0 T;
    public final /* synthetic */ InterfaceC0937Iz2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3527d32(InterfaceC9329yi1 interfaceC9329yi1, C0991Jn0 c0991Jn0, InterfaceC0937Iz2 interfaceC0937Iz2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = interfaceC9329yi1;
        this.T = c0991Jn0;
        this.U = interfaceC0937Iz2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3527d32) r((InterfaceC4174fU) obj2, (C3204bq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3527d32 c3527d32 = new C3527d32(this.S, this.T, this.U, interfaceC4174fU);
        c3527d32.R = obj;
        return c3527d32;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3204bq2 c3204bq2;
        XU xu = XU.O;
        int i = this.Q;
        if (i != 0) {
            if (i == 1) {
                c3204bq2 = (C3204bq2) this.R;
                Gg3.i(obj);
            } else {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return UG2.a;
        }
        Gg3.i(obj);
        c3204bq2 = (C3204bq2) this.R;
        this.R = c3204bq2;
        this.Q = 1;
        obj = Kh3.a(c3204bq2, this);
        if (obj == xu) {
            return xu;
        }
        C7613sJ1 c7613sJ1 = (C7613sJ1) obj;
        if (Kh3.e(c7613sJ1) && (c7613sJ1.c & 33) != 0) {
            List list = c7613sJ1.a;
            int size = list.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    this.R = null;
                    this.Q = 2;
                    if (Kh3.b(c3204bq2, this.S, this.T, c7613sJ1, this) == xu) {
                        return xu;
                    }
                } else {
                    if (!(!((C9489zJ1) list.get(i2)).b())) {
                        break;
                    }
                    i2++;
                }
            }
            if (!Kh3.e(c7613sJ1)) {
                this.R = null;
                this.Q = 3;
                if (Kh3.c(c3204bq2, this.U, c7613sJ1, this) == xu) {
                    return xu;
                }
            }
        } else if (!Kh3.e(c7613sJ1)) {
            this.R = null;
            this.Q = 3;
            if (Kh3.c(c3204bq2, this.U, c7613sJ1, this) == xu) {
                return xu;
            }
        }
        return UG2.a;
    }
}
