package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: s20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7536s20 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7536s20(int i, InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(3);
        this.P = i;
        this.Q = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                long j = ((C1935Sp1) obj3).a;
                this.Q.k(new C1935Sp1(((C9489zJ1) obj2).c));
                return UG2.a;
            case 1:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    List list = O52.c;
                    ArrayList<H52> arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        H52 h52D = O52.d((String) it.next());
                        if (h52D != null) {
                            arrayList.add(h52D);
                        }
                    }
                    for (H52 h52 : arrayList) {
                        IH.d(false, new C5806la1(28, (C2045Tr) this.Q, h52), ZF2.m(-1764508038, c7639sQ, new W72(h52, 0)), null, false, ZF2.m(-634654057, c7639sQ, new W72(h52, 1)), null, null, null, null, null, null, c7639sQ, 196998, 0, 4056);
                    }
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC5693l82.f(0, c7639sQ2, AbstractC5952m63.i(R.string.settings_core_search_suggested, c7639sQ2));
                    AbstractC3956ef0.a(null, AbstractC8255ui.g(8), null, 0, 0, null, ZF2.m(-1294511231, c7639sQ2, new C7536s20(1, (C2045Tr) this.Q)), c7639sQ2, 1572912, 61);
                    AbstractC4857i13.a(c7639sQ2, d.f(C2527Yh1.b, 18));
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ3.b0(-1608161351);
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.Q;
                boolean zG = c7639sQ3.g(interfaceC0139Bi0);
                Object objQ = c7639sQ3.Q();
                if (zG || objQ == C6300nQ.a) {
                    objQ = new C7112qS(interfaceC0139Bi0);
                    c7639sQ3.l0(objQ);
                }
                C7112qS c7112qS = (C7112qS) objQ;
                c7639sQ3.r(false);
                return c7112qS;
        }
    }
}
