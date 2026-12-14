package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.getmaya.android.R;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: pf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C6903pf1 {
    public final Context a;
    public final MenuC3957ef1 b;
    public final boolean c;
    public final int d;
    public final int e;
    public View f;
    public boolean h;
    public InterfaceC9046xf1 i;
    public AbstractC6099mf1 j;
    public PopupWindow.OnDismissListener k;
    public int g = 8388611;
    public final C6367nf1 l = new C6367nf1(this);

    public C6903pf1(int i, int i2, MenuC3957ef1 menuC3957ef1, Context context, View view, boolean z) {
        this.a = context;
        this.b = menuC3957ef1;
        this.f = view;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    public final AbstractC6099mf1 a() {
        AbstractC6099mf1 viewOnKeyListenerC2228Vk2;
        if (this.j == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            AbstractC6635of1.a(defaultDisplay, point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                viewOnKeyListenerC2228Vk2 = new WC(this.a, this.f, this.d, this.e, this.c);
            } else {
                View view = this.f;
                int i = this.e;
                boolean z = this.c;
                Context context2 = this.a;
                viewOnKeyListenerC2228Vk2 = new ViewOnKeyListenerC2228Vk2(this.d, i, this.b, context2, view, z);
            }
            viewOnKeyListenerC2228Vk2.l(this.b);
            viewOnKeyListenerC2228Vk2.r(this.l);
            viewOnKeyListenerC2228Vk2.n(this.f);
            viewOnKeyListenerC2228Vk2.c(this.i);
            viewOnKeyListenerC2228Vk2.o(this.h);
            viewOnKeyListenerC2228Vk2.p(this.g);
            this.j = viewOnKeyListenerC2228Vk2;
        }
        return this.j;
    }

    public final boolean b() {
        AbstractC6099mf1 abstractC6099mf1 = this.j;
        return abstractC6099mf1 != null && abstractC6099mf1.k();
    }

    public void c() {
        this.j = null;
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        AbstractC6099mf1 abstractC6099mf1A = a();
        abstractC6099mf1A.s(z2);
        if (z) {
            int i3 = this.g;
            View view = this.f;
            Field field = EL2.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.f.getWidth();
            }
            abstractC6099mf1A.q(i);
            abstractC6099mf1A.t(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC6099mf1A.O = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        abstractC6099mf1A.a();
    }
}
