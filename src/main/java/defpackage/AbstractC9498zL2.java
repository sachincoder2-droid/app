package defpackage;

import android.view.View;
import com.getmaya.android.R;
import java.util.Objects;

/* JADX INFO: renamed from: zL2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9498zL2 {
    public static void a(View view, CL2 cl2) {
        C0629Ga2 c0629Ga2 = (C0629Ga2) view.getTag(R.id.tag_unhandled_key_listeners);
        if (c0629Ga2 == null) {
            c0629Ga2 = new C0629Ga2(0);
            view.setTag(R.id.tag_unhandled_key_listeners, c0629Ga2);
        }
        Objects.requireNonNull(cl2);
        View.OnUnhandledKeyEventListener viewOnUnhandledKeyEventListenerC9230yL2 = new ViewOnUnhandledKeyEventListenerC9230yL2();
        c0629Ga2.put(cl2, viewOnUnhandledKeyEventListenerC9230yL2);
        view.addOnUnhandledKeyEventListener(viewOnUnhandledKeyEventListenerC9230yL2);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, CL2 cl2) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        C0629Ga2 c0629Ga2 = (C0629Ga2) view.getTag(R.id.tag_unhandled_key_listeners);
        if (c0629Ga2 == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) c0629Ga2.get(cl2)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i) {
        return (T) view.requireViewById(i);
    }

    public static void g(View view, boolean z) {
        view.setAccessibilityHeading(z);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, AbstractC1817Rm abstractC1817Rm) {
        view.setAutofillId(null);
    }

    public static void j(View view, boolean z) {
        view.setScreenReaderFocusable(z);
    }
}
