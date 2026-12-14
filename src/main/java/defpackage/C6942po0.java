package defpackage;

import java.util.List;

/* JADX INFO: renamed from: po0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6942po0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6942po0(List list, InterfaceC0139Bi0 interfaceC0139Bi0, int i) {
        super(1);
        this.P = i;
        this.Q = list;
        this.R = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                List list = this.Q;
                ((C6009mK0) obj).j(list.size(), null, new C2393Xa(17, list), new JN(new C6674oo0(list, this.R, 0), true, -1091073711));
                break;
            case 1:
                List list2 = this.Q;
                ((C6009mK0) obj).j(list2.size(), new C2393Xa(27, list2), new C2393Xa(28, list2), new JN(new C6674oo0(list2, this.R, 2), true, -632812321));
                break;
            case 2:
                List list3 = this.Q;
                ((C6009mK0) obj).j(list3.size(), new C2393Xa(29, list3), new ZW0(0, list3), new JN(new C6674oo0(list3, this.R, 3), true, -632812321));
                break;
            case 3:
                C6009mK0 c6009mK0 = (C6009mK0) obj;
                C6009mK0.i(c6009mK0, "title", DP.a, 2);
                List list4 = this.Q;
                int size = list4.size();
                C6333nY0 c6333nY0 = (C6333nY0) list4;
                c6009mK0.j(size, new ZW0(28, c6333nY0), new ZW0(29, c6333nY0), new JN(new C6674oo0(c6333nY0, this.R, 5), true, -632812321));
                break;
            default:
                List list5 = this.Q;
                ((C6009mK0) obj).j(list5.size(), null, new NK2(1, list5), new JN(new C6674oo0(list5, this.R, 6), true, -632812321));
                break;
        }
        return UG2.a;
    }
}
