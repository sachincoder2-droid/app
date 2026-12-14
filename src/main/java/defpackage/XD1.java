package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class XD1 extends MU1 implements InterfaceC0555Fi0 {
    public Iterator Q;
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaAccessibilityService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XD1(MayaAccessibilityService mayaAccessibilityService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = mayaAccessibilityService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((XD1) r((InterfaceC4174fU) obj2, (Y42) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        XD1 xd1 = new XD1(this.T, interfaceC4174fU);
        xd1.S = obj;
        return xd1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Iterator it;
        Y42 y42;
        ?? arrayList;
        Object nu2;
        Object obj2;
        Object obj3;
        Object obj4 = Q50.O;
        Object obj5 = XU.O;
        int i = this.R;
        if (i == 0) {
            Gg3.i(obj);
            Y42 y43 = (Y42) this.S;
            MayaAccessibilityService mayaAccessibilityService = this.T;
            try {
                List<AccessibilityWindowInfo> windows = mayaAccessibilityService.getWindows();
                if (windows != null) {
                    arrayList = new ArrayList();
                    Iterator it2 = windows.iterator();
                    while (it2.hasNext()) {
                        try {
                            nu2 = ((AccessibilityWindowInfo) it2.next()).getRoot();
                        } catch (Throwable th) {
                            nu2 = new NU1(th);
                        }
                        if (nu2 instanceof NU1) {
                            nu2 = null;
                        }
                        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) nu2;
                        if (accessibilityNodeInfo != null) {
                            arrayList.add(accessibilityNodeInfo);
                        }
                    }
                } else {
                    arrayList = 0;
                }
                if (arrayList == 0) {
                    arrayList = obj4;
                }
                nu1 = AbstractC6552oM.C(AbstractC6552oM.c0(AbstractC6820pM.j(mayaAccessibilityService.getRootInActiveWindow()), arrayList));
            } catch (Throwable th2) {
                nu1 = new NU1(th2);
            }
            if (!(nu1 instanceof NU1)) {
                obj4 = nu1;
            }
            it = ((List) obj4).iterator();
            y42 = y43;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.Q;
            y42 = (Y42) this.S;
            Gg3.i(obj);
        }
        do {
            boolean zHasNext = it.hasNext();
            obj2 = UG2.a;
            if (!zHasNext) {
                return obj2;
            }
            ZD1 zd1 = new ZD1((AccessibilityNodeInfo) it.next(), null);
            this.S = y42;
            this.Q = it;
            this.R = 1;
            y42.getClass();
            Y42 y42C = AbstractC2734a52.c(zd1);
            if (y42C.hasNext()) {
                y42.Q = y42C;
                y42.O = 2;
                y42.R = this;
                obj3 = obj5;
            } else {
                obj3 = obj2;
            }
            if (obj3 == obj5) {
                obj2 = obj3;
            }
        } while (obj2 != obj5);
        return obj5;
    }
}
