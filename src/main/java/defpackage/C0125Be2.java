package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Be2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0125Be2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0125Be2(int i, boolean z) {
        super(1);
        this.P = i;
        this.Q = z;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C5286jd2 c5286jd2 = (C5286jd2) obj;
        List<C5020id2> list = c5286jd2.m;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        for (C5020id2 c5020id2A : list) {
            if (c5020id2A.b == this.P) {
                c5020id2A = C5020id2.a(c5020id2A, null, null, this.Q, 63);
            }
            arrayList.add(c5020id2A);
        }
        return C5286jd2.a(c5286jd2, null, null, null, null, null, null, false, 0, false, null, arrayList, null, 0L, 28671);
    }
}
