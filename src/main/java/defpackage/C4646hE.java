package defpackage;

import java.util.List;

/* JADX INFO: renamed from: hE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4646hE extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ List P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC2232Vl2 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ C5 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4646hE(List list, long j, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C5 c5) {
        super(1);
        this.P = list;
        this.Q = j;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = c5;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C6009mK0 c6009mK0 = (C6009mK0) obj;
        List list = this.P;
        if (list.isEmpty()) {
            C6009mK0.i(c6009mK0, null, AbstractC4150fO.a, 3);
        }
        int size = list.size();
        long j = this.Q;
        C6009mK0.k(c6009mK0, size, null, new JN(new C4378gE(list, j), true, -1494407868), 6);
        boolean zBooleanValue = ((Boolean) ((InterfaceC6123mk1) this.R).getValue()).booleanValue();
        InterfaceC6123mk1 interfaceC6123mk1 = this.S;
        if (zBooleanValue && ((C5244jU) interfaceC6123mk1.getValue()) == null) {
            C6009mK0.i(c6009mK0, null, new JN(new F0(1, j), true, 216480283), 3);
        }
        if (((C5244jU) interfaceC6123mk1.getValue()) == null) {
            C6009mK0.i(c6009mK0, null, new JN(new C3410cd(this.T, 2), true, -820636294), 3);
        }
        return UG2.a;
    }
}
