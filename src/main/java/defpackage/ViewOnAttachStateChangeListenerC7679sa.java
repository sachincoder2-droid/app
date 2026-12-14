package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import com.getmaya.android.R;
import java.util.Iterator;

/* JADX INFO: renamed from: sa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC7679sa implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    public /* synthetic */ ViewOnAttachStateChangeListenerC7679sa(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.O) {
            case 0:
                C0106Ba c0106Ba = (C0106Ba) this.P;
                AccessibilityManager accessibilityManager = c0106Ba.g;
                accessibilityManager.addAccessibilityStateChangeListener(c0106Ba.i);
                accessibilityManager.addTouchExplorationStateChangeListener(c0106Ba.j);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z;
        switch (this.O) {
            case 0:
                C0106Ba c0106Ba = (C0106Ba) this.P;
                c0106Ba.l.removeCallbacks(c0106Ba.K);
                AccessibilityManager accessibilityManager = c0106Ba.g;
                accessibilityManager.removeAccessibilityStateChangeListener(c0106Ba.i);
                accessibilityManager.removeTouchExplorationStateChangeListener(c0106Ba.j);
                break;
            case 1:
                WC wc = (WC) this.P;
                ViewTreeObserver viewTreeObserver = wc.m0;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        wc.m0 = view.getViewTreeObserver();
                    }
                    wc.m0.removeGlobalOnLayoutListener(wc.X);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 2:
                ViewOnKeyListenerC2228Vk2 viewOnKeyListenerC2228Vk2 = (ViewOnKeyListenerC2228Vk2) this.P;
                ViewTreeObserver viewTreeObserver2 = viewOnKeyListenerC2228Vk2.d0;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        viewOnKeyListenerC2228Vk2.d0 = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC2228Vk2.d0.removeGlobalOnLayoutListener(viewOnKeyListenerC2228Vk2.X);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 3:
                L l = (L) this.P;
                Iterator it = Z42.h(l.getParent(), PL2.W).iterator();
                while (true) {
                    z = false;
                    if (it.hasNext()) {
                        Object obj = (ViewParent) it.next();
                        if (obj instanceof View) {
                            Object tag = ((View) obj).getTag(R.id.is_pooling_container_tag);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z = true;
                            }
                        }
                    }
                }
                if (!z) {
                    l.d();
                }
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((SD0) this.P).g(null);
                break;
        }
    }
}
