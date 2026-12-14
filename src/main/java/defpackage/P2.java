package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class P2 implements InterfaceC7258r00 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ P2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.InterfaceC7258r00
    public final void a() {
        UG2 ug2 = null;
        switch (this.a) {
            case 0:
                AbstractC7301r83 abstractC7301r83 = ((J2) this.b).a;
                if (abstractC7301r83 != null) {
                    abstractC7301r83.i();
                    ug2 = UG2.a;
                }
                if (ug2 == null) {
                    throw new IllegalStateException("Launcher has not been initialized".toString());
                }
                return;
            case 1:
                ((C8330v00) this.b).a.a();
                return;
            case 2:
                ZZ zz = (ZZ) this.b;
                zz.dismiss();
                zz.U.d();
                return;
            case 3:
                HJ1 hj1 = (HJ1) this.b;
                hj1.d();
                hj1.getClass();
                AbstractC8244uf3.d(hj1, null);
                hj1.e0.removeViewImmediate(hj1);
                return;
            case 4:
                Iterator it = ((C5601ko) this.b).b.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1973Sz) it.next()).cancel();
                }
                return;
            case 5:
                ((C4901iA2) this.b).m();
                return;
            case 6:
                J80 j80 = (J80) this.b;
                boolean z = j80.O;
                View view = j80.P;
                if (z) {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(j80);
                    j80.O = false;
                }
                view.removeOnAttachStateChangeListener(j80);
                return;
            case 7:
                ((C6517oD0) this.b).d();
                return;
            case 8:
                C3639dU c3639dU = AbstractC1698Qi0.a;
                AbstractC1698Qi0.a((Context) this.b);
                return;
            case 9:
                ((QJ0) this.b).d = null;
                return;
            case 10:
                ((C3332cK0) this.b).c = null;
                return;
            case 11:
                YJ0 yj0 = (YJ0) this.b;
                int iA = yj0.a();
                for (int i = 0; i < iA; i++) {
                    yj0.c();
                }
                return;
            case 12:
                DialogC8788wh1 dialogC8788wh1 = (DialogC8788wh1) this.b;
                dialogC8788wh1.dismiss();
                dialogC8788wh1.U.d();
                return;
            case TYPE_UINT32_VALUE:
                String str = (String) this.b;
                if (str != null) {
                    C2544Yl2 c2544Yl2 = C7950ta2.c;
                    if (AbstractC2894ag3.b(c2544Yl2.getValue(), str)) {
                        c2544Yl2.i(null);
                        return;
                    }
                    return;
                }
                return;
            case TYPE_ENUM_VALUE:
                UK2 uk2 = (UK2) this.b;
                uk2.f();
                uk2.i();
                return;
            case TYPE_SFIXED32_VALUE:
                C7811t32 c7811t32 = (C7811t32) this.b;
                c7811t32.i();
                c7811t32.i.setValue(Boolean.FALSE);
                return;
            case 16:
                E32 e32 = E32.a;
                E32.c = false;
                E32.d.i(null);
                if (((C3532d42) this.b).g) {
                    return;
                }
                C2544Yl2 c2544Yl3 = E32.e;
                A32 a32 = new A32(4, SystemClock.elapsedRealtime(), "", "");
                c2544Yl3.getClass();
                c2544Yl3.j(null, a32);
                return;
            default:
                ((C4961iP2) this.b).d();
                return;
        }
    }
}
