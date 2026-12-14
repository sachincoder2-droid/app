package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class LI0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LI0(Object obj, Object obj2, long j, int i) {
        super(0);
        this.P = i;
        this.R = obj;
        this.S = obj2;
        this.Q = j;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        HR0 hr0X0;
        Object value;
        ArrayList arrayList;
        Set set;
        switch (this.P) {
            case 0:
                OI0 oi0 = (OI0) this.R;
                AbstractC4112fE1 placementScope = null;
                if (Vg3.c(oi0.a)) {
                    AbstractC0472En1 abstractC0472En1 = oi0.a().c0;
                    if (abstractC0472En1 != null) {
                        placementScope = abstractC0472En1.W;
                    }
                } else {
                    AbstractC0472En1 abstractC0472En2 = oi0.a().c0;
                    if (abstractC0472En2 != null && (hr0X0 = abstractC0472En2.X0()) != null) {
                        placementScope = hr0X0.W;
                    }
                }
                if (placementScope == null) {
                    placementScope = ((C6608oa) ((InterfaceC1443Nw1) this.S)).getPlacementScope();
                }
                AbstractC4112fE1.e(placementScope, oi0.a().X0(), this.Q);
                return UG2.a;
            case 1:
                C0853Ie2 c0853Ie2 = (C0853Ie2) this.R;
                C2544Yl2 c2544Yl2 = c0853Ie2.g;
                do {
                    value = c2544Yl2.getValue();
                    arrayList = new ArrayList();
                    Iterator it = ((List) value).iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        set = (Set) this.S;
                        if (zHasNext) {
                            Object next = it.next();
                            if (set.contains(((C4045f00) next).a.a.toLowerCase(Locale.ROOT))) {
                                arrayList.add(next);
                            }
                        }
                    }
                } while (!c2544Yl2.h(value, arrayList));
                Boolean bool = Boolean.FALSE;
                C2544Yl2 c2544Yl3 = c0853Ie2.e;
                c2544Yl3.getClass();
                c2544Yl3.j(null, bool);
                c0853Ie2.G();
                AbstractC5030if3.f(c0853Ie2.d, null, 0, new C2883ae2(c0853Ie2, (ConcurrentHashMap.KeySetView) set, this.Q, null), 3);
                return UG2.a;
            default:
                MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) this.R;
                String strJ = mayaAccessibilityService.J();
                ET2 et2 = (ET2) this.S;
                if (!AbstractC2894ag3.b(strJ, et2.k())) {
                    return null;
                }
                if (!et2.B(mayaAccessibilityService).isEmpty()) {
                    return Boolean.TRUE;
                }
                if (System.currentTimeMillis() - this.Q <= 5000 || et2.Y(mayaAccessibilityService) == null) {
                    return null;
                }
                return Boolean.TRUE;
        }
    }
}
