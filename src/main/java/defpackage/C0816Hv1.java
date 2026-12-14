package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Hv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0816Hv1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ List P;
    public final /* synthetic */ EnumC0400Dv1 Q;
    public final /* synthetic */ EnumC1543Ov1 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ C3752du0 U;
    public final /* synthetic */ InterfaceC0139Bi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0816Hv1(List list, EnumC0400Dv1 enumC0400Dv1, EnumC1543Ov1 enumC1543Ov1, long j, long j2, C3752du0 c3752du0, G3 g3) {
        super(1);
        this.P = list;
        this.Q = enumC0400Dv1;
        this.R = enumC1543Ov1;
        this.S = j;
        this.T = j2;
        this.U = c3752du0;
        this.V = g3;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        List list = this.P;
        ((C6009mK0) obj).j(list.size(), new ZW0(12, list), new ZW0(13, list), new JN(new C0712Gv1(list, this.Q, this.R, this.S, this.T, this.U, (G3) this.V), true, -632812321));
        return UG2.a;
    }
}
