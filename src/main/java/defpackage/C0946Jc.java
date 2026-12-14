package defpackage;

import android.view.MotionEvent;

/* JADX INFO: renamed from: Jc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0946Jc extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ AbstractC1465Oc Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0946Jc(OL2 ol2, int i) {
        super(1);
        this.P = i;
        this.Q = ol2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean zDispatchTouchEvent;
        switch (this.P) {
            case 0:
                InterfaceC1443Nw1 interfaceC1443Nw1 = (InterfaceC1443Nw1) obj;
                C6608oa c6608oa = interfaceC1443Nw1 instanceof C6608oa ? (C6608oa) interfaceC1443Nw1 : null;
                AbstractC1465Oc abstractC1465Oc = this.Q;
                if (c6608oa != null) {
                    D1 d1 = new D1(2, c6608oa, (OL2) abstractC1465Oc);
                    C8266uk1 c8266uk1 = c6608oa.e1;
                    if (!c8266uk1.i(d1)) {
                        c8266uk1.c(d1);
                    }
                }
                abstractC1465Oc.removeAllViewsInLayout();
                return UG2.a;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                int actionMasked = motionEvent.getActionMasked();
                AbstractC1465Oc abstractC1465Oc2 = this.Q;
                switch (actionMasked) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        zDispatchTouchEvent = abstractC1465Oc2.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        zDispatchTouchEvent = abstractC1465Oc2.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
        }
    }
}
