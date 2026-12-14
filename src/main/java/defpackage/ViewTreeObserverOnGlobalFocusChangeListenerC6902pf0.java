package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.ui.focus.b;

/* JADX INFO: renamed from: pf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalFocusChangeListenerC6902pf0 extends AbstractC2902ai1 implements InterfaceC0127Bf0, ViewTreeObserver.OnGlobalFocusChangeListener, View.OnAttachStateChangeListener {
    public View b0;

    @Override // defpackage.AbstractC2902ai1
    public final void I0() {
        B83.c(this).addOnAttachStateChangeListener(this);
    }

    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
        B83.c(this).removeOnAttachStateChangeListener(this);
        this.b0 = null;
    }

    public final C0751Hf0 Q0() {
        AbstractC2902ai1 abstractC2902ai1 = this.O;
        if (!abstractC2902ai1.a0) {
            Cf3.d("visitLocalDescendants called on an unattached node");
            throw null;
        }
        if ((abstractC2902ai1.R & 1024) != 0) {
            boolean z = false;
            for (AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.T; abstractC2902ai2 != null; abstractC2902ai2 = abstractC2902ai2.T) {
                if ((abstractC2902ai2.Q & 1024) != 0) {
                    AbstractC2902ai1 abstractC2902ai1B = abstractC2902ai2;
                    C8266uk1 c8266uk1 = null;
                    while (abstractC2902ai1B != null) {
                        if (abstractC2902ai1B instanceof C0751Hf0) {
                            C0751Hf0 c0751Hf0 = (C0751Hf0) abstractC2902ai1B;
                            if (z) {
                                return c0751Hf0;
                            }
                            z = true;
                        } else if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                            int i = 0;
                            for (AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai3 != null; abstractC2902ai3 = abstractC2902ai3.T) {
                                if ((abstractC2902ai3.Q & 1024) != 0) {
                                    i++;
                                    if (i == 1) {
                                        abstractC2902ai1B = abstractC2902ai3;
                                    } else {
                                        if (c8266uk1 == null) {
                                            c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                        }
                                        if (abstractC2902ai1B != null) {
                                            c8266uk1.c(abstractC2902ai1B);
                                            abstractC2902ai1B = null;
                                        }
                                        c8266uk1.c(abstractC2902ai3);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC2902ai1B = S03.b(c8266uk1);
                    }
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper".toString());
    }

    @Override // defpackage.InterfaceC0127Bf0
    public final void X(InterfaceC9313yf0 interfaceC9313yf0) {
        interfaceC9313yf0.b(false);
        interfaceC9313yf0.d(new C3663da(1, this, ViewTreeObserverOnGlobalFocusChangeListenerC6902pf0.class, "onEnter", "onEnter-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0, 4));
        interfaceC9313yf0.c(new C3663da(1, this, ViewTreeObserverOnGlobalFocusChangeListenerC6902pf0.class, "onExit", "onExit-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0, 5));
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        if (S03.h(this).W == null) {
            return;
        }
        View viewC = B83.c(this);
        InterfaceC9045xf0 focusOwner = ((C6608oa) S03.i(this)).getFocusOwner();
        InterfaceC1443Nw1 interfaceC1443Nw1I = S03.i(this);
        boolean z = (view == null || view.equals(interfaceC1443Nw1I) || !B83.a(viewC, view)) ? false : true;
        boolean z2 = (view2 == null || view2.equals(interfaceC1443Nw1I) || !B83.a(viewC, view2)) ? false : true;
        if (z && z2) {
            this.b0 = view2;
            return;
        }
        if (!z2) {
            if (!z) {
                this.b0 = null;
                return;
            }
            this.b0 = null;
            if (Q0().R0().a()) {
                ((b) focusOwner).a(8, false, false);
                return;
            }
            return;
        }
        this.b0 = view2;
        C0751Hf0 c0751Hf0Q0 = Q0();
        int iOrdinal = c0751Hf0Q0.R0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return;
        }
        if (iOrdinal != 3) {
            throw new C6288nN();
        }
        C7416rb c7416rb = ((b) focusOwner).h;
        try {
            if (c7416rb.P) {
                C7416rb.d(c7416rb);
            }
            c7416rb.P = true;
            N83.f(c0751Hf0Q0);
        } finally {
            C7416rb.f(c7416rb);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }
}
