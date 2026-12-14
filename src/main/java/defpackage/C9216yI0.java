package defpackage;

import com.getmaya.android.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: yI0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9216yI0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9216yI0(int i, List list) {
        super(2);
        this.P = i;
        this.Q = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    List list = this.Q;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) list.get(i);
                        int i2 = c7639sQ.P;
                        InterfaceC5228jQ.g.getClass();
                        C2921an c2921an = C4962iQ.c;
                        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c2921an);
                        } else {
                            c7639sQ.o0();
                        }
                        MP mp = C4962iQ.g;
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                            AbstractC6494o8.n(i2, c7639sQ, i2, mp);
                        }
                        interfaceC0555Fi0.j(c7639sQ, 0);
                        c7639sQ.r(true);
                    }
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    List list2 = this.Q;
                    int i3 = 0;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            if ((!((JK0) it.next()).k.a()) && (i3 = i3 + 1) < 0) {
                                AbstractC6820pM.p();
                                throw null;
                            }
                        }
                    }
                    DA2.b(AbstractC5952m63.j(R.string.toolsui_leads_filter_open, new Object[]{String.valueOf(i3)}, c7639sQ2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131070);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    String str = (String) AbstractC6552oM.K(this.Q);
                    if (str == null) {
                        str = "Plant A Reports";
                    }
                    DA2.b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131070);
                }
                return UG2.a;
        }
    }
}
