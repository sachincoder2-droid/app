package defpackage;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.focus.b;

/* JADX INFO: renamed from: ha, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4734ha extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C6608oa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4734ha(C6608oa c6608oa, int i) {
        super(1);
        this.P = i;
        this.Q = c6608oa;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C6366nf0 c6366nf0;
        switch (this.P) {
            case 0:
                KeyEvent keyEvent = ((C7596sF0) obj).a;
                C6608oa c6608oa = this.Q;
                c6608oa.getClass();
                long jG = AbstractC7864tF0.g(keyEvent);
                if (C3580dF0.a(jG, C3580dF0.h)) {
                    c6366nf0 = new C6366nf0(keyEvent.isShiftPressed() ? 2 : 1);
                } else if (C3580dF0.a(jG, C3580dF0.f)) {
                    c6366nf0 = new C6366nf0(4);
                } else if (C3580dF0.a(jG, C3580dF0.e)) {
                    c6366nf0 = new C6366nf0(3);
                } else {
                    if (C3580dF0.a(jG, C3580dF0.c) ? true : C3580dF0.a(jG, C3580dF0.k)) {
                        c6366nf0 = new C6366nf0(5);
                    } else {
                        if (C3580dF0.a(jG, C3580dF0.d) ? true : C3580dF0.a(jG, C3580dF0.l)) {
                            c6366nf0 = new C6366nf0(6);
                        } else {
                            if (C3580dF0.a(jG, C3580dF0.g) ? true : C3580dF0.a(jG, C3580dF0.i) ? true : C3580dF0.a(jG, C3580dF0.m)) {
                                c6366nf0 = new C6366nf0(7);
                            } else {
                                c6366nf0 = C3580dF0.a(jG, C3580dF0.b) ? true : C3580dF0.a(jG, C3580dF0.j) ? new C6366nf0(8) : null;
                            }
                        }
                    }
                }
                if (c6366nf0 == null || !Bg3.b(AbstractC7864tF0.h(keyEvent), 2)) {
                    return Boolean.FALSE;
                }
                C6298nP1 c6298nP1T = c6608oa.t();
                InterfaceC9045xf0 focusOwner = c6608oa.getFocusOwner();
                C4466ga c4466ga = new C4466ga(c6366nf0, 1);
                int i = c6366nf0.a;
                Boolean boolC = ((b) focusOwner).c(i, c6298nP1T, c4466ga);
                if (boolC != null ? boolC.booleanValue() : true) {
                    return Boolean.TRUE;
                }
                if (!(C6366nf0.a(i, 1) ? true : C6366nf0.a(i, 2))) {
                    return Boolean.FALSE;
                }
                Integer numH = I83.h(i);
                if (numH == null) {
                    throw new IllegalStateException("Invalid focus direction".toString());
                }
                int iIntValue = numH.intValue();
                Rect rectG = c6298nP1T != null ? Lf3.g(c6298nP1T) : null;
                if (rectG == null) {
                    throw new IllegalStateException("Invalid rect".toString());
                }
                View viewFindNextFocus = c6608oa;
                while (true) {
                    if (viewFindNextFocus == null) {
                        viewFindNextFocus = null;
                    } else {
                        viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) c6608oa.getRootView(), viewFindNextFocus, iIntValue);
                        if (viewFindNextFocus != null) {
                            if (!viewFindNextFocus.equals(c6608oa)) {
                                ViewParent parent = viewFindNextFocus.getParent();
                                while (true) {
                                    if (parent != null) {
                                        if (parent != c6608oa) {
                                            parent = parent.getParent();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (!(!AbstractC2894ag3.b(viewFindNextFocus, c6608oa))) {
                    viewFindNextFocus = null;
                }
                if ((viewFindNextFocus == null || !I83.e(viewFindNextFocus, Integer.valueOf(iIntValue), rectG)) && ((b) c6608oa.getFocusOwner()).a(i, false, false)) {
                    Boolean boolC2 = ((b) c6608oa.getFocusOwner()).c(i, null, new C4466ga(c6366nf0, 0));
                    return Boolean.valueOf(boolC2 != null ? boolC2.booleanValue() : true);
                }
                return Boolean.TRUE;
            case 1:
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) obj;
                C6608oa c6608oa2 = this.Q;
                Handler handler = c6608oa2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    interfaceC0035Ai0.a();
                } else {
                    Handler handler2 = c6608oa2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC6072ma(0, interfaceC0035Ai0));
                    }
                }
                return UG2.a;
            default:
                C6608oa c6608oa3 = this.Q;
                return new C2189Vb(c6608oa3, c6608oa3.getTextInputService(), (WU) obj);
        }
    }
}
