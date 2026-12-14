package defpackage;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class I83 {
    public static final void a(S72 s72, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC0035Ai0 interfaceC0035Ai2, InterfaceC0035Ai0 interfaceC0035Ai3, InterfaceC0035Ai0 interfaceC0035Ai4, InterfaceC0035Ai0 interfaceC0035Ai5, InterfaceC0035Ai0 interfaceC0035Ai6, InterfaceC0035Ai0 interfaceC0035Ai7, InterfaceC0035Ai0 interfaceC0035Ai8, InterfaceC0035Ai0 interfaceC0035Ai9, InterfaceC0035Ai0 interfaceC0035Ai10, InterfaceC0035Ai0 interfaceC0035Ai11, InterfaceC0035Ai0 interfaceC0035Ai12, C7639sQ c7639sQ, int i, int i2) {
        c7639sQ.d0(-116656860);
        if ((i & 112) == 0) {
            c7639sQ.i(interfaceC0035Ai0);
        }
        if ((i & 7168) == 0) {
            c7639sQ.i(interfaceC0035Ai2);
        }
        if ((57344 & i) == 0) {
            c7639sQ.i(interfaceC0035Ai3);
        }
        if ((458752 & i) == 0) {
            c7639sQ.i(interfaceC0035Ai4);
        }
        if ((3670016 & i) == 0) {
            c7639sQ.i(interfaceC0035Ai5);
        }
        if ((29360128 & i) == 0) {
            c7639sQ.i(interfaceC0035Ai6);
        }
        if ((234881024 & i) == 0) {
            c7639sQ.i(interfaceC0035Ai7);
        }
        if ((1879048192 & i) == 0) {
            c7639sQ.i(interfaceC0035Ai8);
        }
        if ((i2 & 14) == 0) {
            c7639sQ.i(interfaceC0035Ai9);
        }
        if ((i2 & 112) == 0) {
            c7639sQ.i(interfaceC0035Ai10);
        }
        if ((i2 & 896) == 0) {
            c7639sQ.i(interfaceC0035Ai11);
        }
        if ((i2 & 7168) == 0) {
            c7639sQ.i(interfaceC0035Ai12);
        }
        A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(50317422, c7639sQ, new A3(interfaceC0035Ai12, interfaceC0035Ai4, interfaceC0035Ai5, interfaceC0035Ai6, interfaceC0035Ai7, interfaceC0035Ai8, interfaceC0035Ai9, interfaceC0035Ai10, interfaceC0035Ai3, interfaceC0035Ai0, interfaceC0035Ai2, interfaceC0035Ai11)), c7639sQ, 196608, 31);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B3(s72, interfaceC0035Ai0, interfaceC0035Ai1, interfaceC0035Ai2, interfaceC0035Ai3, interfaceC0035Ai4, interfaceC0035Ai5, interfaceC0035Ai6, interfaceC0035Ai7, interfaceC0035Ai8, interfaceC0035Ai9, interfaceC0035Ai10, interfaceC0035Ai11, interfaceC0035Ai12, i, i2);
        }
    }

    public static final void b(AbstractC2064Tv2 abstractC2064Tv2, C2584Yv2 c2584Yv2, String str) {
        C2688Zv2.i.fine(c2584Yv2.b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + abstractC2064Tv2.a);
    }

    public static final C6298nP1 c(View view) {
        int[] iArr = X03.a;
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        return new C6298nP1(i, iArr[1], i + view.getWidth(), iArr[1] + view.getHeight());
    }

    public static final String d(long j) {
        String strI;
        if (j <= -999500000) {
            strI = AbstractC3708dj.i((j - ((long) 500000000)) / ((long) 1000000000), " s ", new StringBuilder());
        } else if (j <= -999500) {
            strI = AbstractC3708dj.i((j - ((long) 500000)) / ((long) 1000000), " ms", new StringBuilder());
        } else if (j <= 0) {
            strI = AbstractC3708dj.i((j - ((long) 500)) / ((long) 1000), " µs", new StringBuilder());
        } else if (j < 999500) {
            strI = AbstractC3708dj.i((j + ((long) 500)) / ((long) 1000), " µs", new StringBuilder());
        } else if (j < 999500000) {
            strI = AbstractC3708dj.i((j + ((long) 500000)) / ((long) 1000000), " ms", new StringBuilder());
        } else {
            strI = AbstractC3708dj.i((j + ((long) 500000000)) / ((long) 1000000000), " s ", new StringBuilder());
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strI}, 1));
    }

    public static final boolean e(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if ((!viewGroup.isFocusable() || view.hasFocus()) && !(view instanceof C6608oa)) {
            if (rect != null) {
                View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
                return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : view.requestFocus(num.intValue(), rect);
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, view.hasFocus() ? view.findFocus() : null, num.intValue());
            return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
        }
        return view.requestFocus(num.intValue(), rect);
    }

    public static final void f(C2475Xu1 c2475Xu1, int i, int i2) {
        int i3 = 1 << i;
        int i4 = c2475Xu1.g;
        if ((i4 & i3) == 0) {
            c2475Xu1.g = i3 | i4;
            c2475Xu1.c[(c2475Xu1.d - c2475Xu1.a[c2475Xu1.b - 1].a) + i] = i2;
        } else {
            Se3.e("Already pushed argument " + c2475Xu1.a[c2475Xu1.b - 1].b(i));
            throw null;
        }
    }

    public static final void g(C2475Xu1 c2475Xu1, int i, Object obj) {
        int i2 = 1 << i;
        int i3 = c2475Xu1.h;
        if ((i3 & i2) == 0) {
            c2475Xu1.h = i2 | i3;
            c2475Xu1.e[(c2475Xu1.f - c2475Xu1.a[c2475Xu1.b - 1].b) + i] = obj;
        } else {
            Se3.e("Already pushed argument " + c2475Xu1.a[c2475Xu1.b - 1].c(i));
            throw null;
        }
    }

    public static final Integer h(int i) {
        if (C6366nf0.a(i, 5)) {
            return 33;
        }
        if (C6366nf0.a(i, 6)) {
            return 130;
        }
        if (C6366nf0.a(i, 3)) {
            return 17;
        }
        if (C6366nf0.a(i, 4)) {
            return 66;
        }
        if (C6366nf0.a(i, 1)) {
            return 2;
        }
        return C6366nf0.a(i, 2) ? 1 : null;
    }

    public static final C6366nf0 i(int i) {
        if (i == 1) {
            return new C6366nf0(2);
        }
        if (i == 2) {
            return new C6366nf0(1);
        }
        if (i == 17) {
            return new C6366nf0(3);
        }
        if (i == 33) {
            return new C6366nf0(5);
        }
        if (i == 66) {
            return new C6366nf0(4);
        }
        if (i != 130) {
            return null;
        }
        return new C6366nf0(6);
    }
}
