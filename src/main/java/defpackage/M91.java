package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class M91 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ long Q;
    public final /* synthetic */ List R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M91(C2628Zg2 c2628Zg2, long j, InterfaceC6123mk1 interfaceC6123mk1, C4724hX1 c4724hX1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(1);
        this.R = c2628Zg2;
        this.Q = j;
        this.S = interfaceC6123mk1;
        this.V = c4724hX1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005d  */
    /* JADX WARN: Code duplicated, block: B:18:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C7103qP2 c7103qP2;
        byte[] bArrA;
        boolean z;
        switch (this.P) {
            case 0:
                C6009mK0 c6009mK0 = (C6009mK0) obj;
                C6009mK0.i(c6009mK0, null, TO.a, 3);
                C6009mK0.i(c6009mK0, null, new JN(new K91(this.Q, (InterfaceC6123mk1) this.S, 0), true, -976765217), 3);
                C2628Zg2 c2628Zg2 = (C2628Zg2) this.R;
                if (c2628Zg2.isEmpty()) {
                    C6009mK0.i(c6009mK0, null, TO.c, 3);
                }
                c6009mK0.j(c2628Zg2.size(), new ZW0(1, c2628Zg2), new ZW0(2, c2628Zg2), new JN(new C7343rJ(c2628Zg2, this.Q, (C4724hX1) this.V, c2628Zg2, (InterfaceC6123mk1) this.T, (InterfaceC6123mk1) this.U), true, -632812321));
                C6009mK0.i(c6009mK0, null, TO.d, 3);
                return UG2.a;
            default:
                C0464El1 c0464El1 = (C0464El1) obj;
                InterfaceC0041Aj2 interfaceC0041Aj2B = C9335yj2.a;
                for (C5351js1 c5351js1 : this.R) {
                    interfaceC0041Aj2B = c0464El1.b(c5351js1.a, c5351js1.b, new C8156uL0((C5498kQ1) this.U, this.Q, (C5498kQ1) this.V, (C7103qP2) this.S, (InterfaceC0139Bi0) this.T));
                    if ((interfaceC0041Aj2B instanceof C9067xj2) || (interfaceC0041Aj2B instanceof C8799wj2)) {
                        if ((interfaceC0041Aj2B instanceof C9603zj2) && (c7103qP2 = (C7103qP2) this.S) != null) {
                            bArrA = c7103qP2.a();
                            if (bArrA.length == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!(!z)) {
                                bArrA = null;
                            }
                            if (bArrA != null) {
                                ((InterfaceC0139Bi0) this.T).k(bArrA);
                            }
                        }
                        return interfaceC0041Aj2B;
                    }
                }
                if (interfaceC0041Aj2B instanceof C9603zj2) {
                    bArrA = c7103qP2.a();
                    if (bArrA.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!(!z)) {
                        bArrA = null;
                    }
                    if (bArrA != null) {
                        ((InterfaceC0139Bi0) this.T).k(bArrA);
                    }
                }
                return interfaceC0041Aj2B;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M91(ArrayList arrayList, C7103qP2 c7103qP2, InterfaceC0139Bi0 interfaceC0139Bi0, C5498kQ1 c5498kQ1, long j, C5498kQ1 c5498kQ2) {
        super(1);
        this.R = arrayList;
        this.S = c7103qP2;
        this.T = interfaceC0139Bi0;
        this.U = c5498kQ1;
        this.Q = j;
        this.V = c5498kQ2;
    }
}
