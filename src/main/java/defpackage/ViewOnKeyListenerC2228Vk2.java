package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.getmaya.android.R;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: Vk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC2228Vk2 extends AbstractC6099mf1 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context P;
    public final MenuC3957ef1 Q;
    public final C2887af1 R;
    public final boolean S;
    public final int T;
    public final int U;
    public final int V;
    public final C8242uf1 W;
    public PopupWindow.OnDismissListener Z;
    public View a0;
    public View b0;
    public InterfaceC9046xf1 c0;
    public ViewTreeObserver d0;
    public boolean e0;
    public boolean f0;
    public int g0;
    public boolean i0;
    public final TC X = new TC(this, 1);
    public final ViewOnAttachStateChangeListenerC7679sa Y = new ViewOnAttachStateChangeListenerC7679sa(this, 2);
    public int h0 = 0;

    public ViewOnKeyListenerC2228Vk2(int i, int i2, MenuC3957ef1 menuC3957ef1, Context context, View view, boolean z) {
        this.P = context;
        this.Q = menuC3957ef1;
        this.S = z;
        this.R = new C2887af1(menuC3957ef1, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.U = i;
        this.V = i2;
        Resources resources = context.getResources();
        this.T = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.a0 = view;
        this.W = new C8242uf1(context, i, i2);
        menuC3957ef1.b(this, context);
    }

    @Override // defpackage.InterfaceC8218ua2
    public final void a() {
        View view;
        if (k()) {
            return;
        }
        if (this.e0 || (view = this.a0) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.b0 = view;
        C8242uf1 c8242uf1 = this.W;
        c8242uf1.j0.setOnDismissListener(this);
        c8242uf1.a0 = this;
        c8242uf1.i0 = true;
        c8242uf1.j0.setFocusable(true);
        View view2 = this.b0;
        boolean z = this.d0 == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.d0 = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.X);
        }
        view2.addOnAttachStateChangeListener(this.Y);
        c8242uf1.Z = view2;
        c8242uf1.X = this.h0;
        boolean z2 = this.f0;
        Context context = this.P;
        C2887af1 c2887af1 = this.R;
        if (!z2) {
            this.g0 = AbstractC6099mf1.m(c2887af1, context, this.T);
            this.f0 = true;
        }
        int i = this.g0;
        Drawable background = c8242uf1.j0.getBackground();
        if (background != null) {
            Rect rect = c8242uf1.g0;
            background.getPadding(rect);
            c8242uf1.R = rect.left + rect.right + i;
        } else {
            c8242uf1.R = i;
        }
        c8242uf1.j0.setInputMethodMode(2);
        Rect rect2 = this.O;
        c8242uf1.h0 = rect2 != null ? new Rect(rect2) : null;
        c8242uf1.a();
        C7974tf1 c7974tf1 = c8242uf1.Q;
        c7974tf1.setOnKeyListener(this);
        if (this.i0) {
            MenuC3957ef1 menuC3957ef1 = this.Q;
            if (menuC3957ef1.l != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c7974tf1, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(menuC3957ef1.l);
                }
                frameLayout.setEnabled(false);
                c7974tf1.addHeaderView(frameLayout, null, false);
            }
        }
        c8242uf1.b(c2887af1);
        c8242uf1.a();
    }

    @Override // defpackage.InterfaceC9314yf1
    public final void c(InterfaceC9046xf1 interfaceC9046xf1) {
        this.c0 = interfaceC9046xf1;
    }

    @Override // defpackage.InterfaceC8218ua2
    public final void dismiss() {
        if (k()) {
            this.W.dismiss();
        }
    }

    @Override // defpackage.InterfaceC9314yf1
    public final void e() {
        this.f0 = false;
        C2887af1 c2887af1 = this.R;
        if (c2887af1 != null) {
            c2887af1.notifyDataSetChanged();
        }
    }

    @Override // defpackage.InterfaceC8218ua2
    public final ListView f() {
        return this.W.Q;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final void g(MenuC3957ef1 menuC3957ef1, boolean z) {
        if (menuC3957ef1 != this.Q) {
            return;
        }
        dismiss();
        InterfaceC9046xf1 interfaceC9046xf1 = this.c0;
        if (interfaceC9046xf1 != null) {
            interfaceC9046xf1.g(menuC3957ef1, z);
        }
    }

    @Override // defpackage.InterfaceC9314yf1
    public final boolean i(SubMenuC3463co2 subMenuC3463co2) {
        if (subMenuC3463co2.hasVisibleItems()) {
            C6903pf1 c6903pf1 = new C6903pf1(this.U, this.V, subMenuC3463co2, this.P, this.b0, this.S);
            InterfaceC9046xf1 interfaceC9046xf1 = this.c0;
            c6903pf1.i = interfaceC9046xf1;
            AbstractC6099mf1 abstractC6099mf1 = c6903pf1.j;
            if (abstractC6099mf1 != null) {
                abstractC6099mf1.c(interfaceC9046xf1);
            }
            boolean zU = AbstractC6099mf1.u(subMenuC3463co2);
            c6903pf1.h = zU;
            AbstractC6099mf1 abstractC6099mf2 = c6903pf1.j;
            if (abstractC6099mf2 != null) {
                abstractC6099mf2.o(zU);
            }
            c6903pf1.k = this.Z;
            this.Z = null;
            this.Q.c(false);
            C8242uf1 c8242uf1 = this.W;
            int width = c8242uf1.S;
            int i = !c8242uf1.U ? 0 : c8242uf1.T;
            int i2 = this.h0;
            View view = this.a0;
            Field field = EL2.a;
            if ((Gravity.getAbsoluteGravity(i2, view.getLayoutDirection()) & 7) == 5) {
                width += this.a0.getWidth();
            }
            if (!c6903pf1.b()) {
                if (c6903pf1.f != null) {
                    c6903pf1.d(width, i, true, true);
                }
            }
            InterfaceC9046xf1 interfaceC9046xf2 = this.c0;
            if (interfaceC9046xf2 != null) {
                interfaceC9046xf2.z(subMenuC3463co2);
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final boolean j() {
        return false;
    }

    @Override // defpackage.InterfaceC8218ua2
    public final boolean k() {
        return !this.e0 && this.W.j0.isShowing();
    }

    @Override // defpackage.AbstractC6099mf1
    public final void l(MenuC3957ef1 menuC3957ef1) {
    }

    @Override // defpackage.AbstractC6099mf1
    public final void n(View view) {
        this.a0 = view;
    }

    @Override // defpackage.AbstractC6099mf1
    public final void o(boolean z) {
        this.R.Q = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.e0 = true;
        this.Q.c(true);
        ViewTreeObserver viewTreeObserver = this.d0;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.d0 = this.b0.getViewTreeObserver();
            }
            this.d0.removeGlobalOnLayoutListener(this.X);
            this.d0 = null;
        }
        this.b0.removeOnAttachStateChangeListener(this.Y);
        PopupWindow.OnDismissListener onDismissListener = this.Z;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.AbstractC6099mf1
    public final void p(int i) {
        this.h0 = i;
    }

    @Override // defpackage.AbstractC6099mf1
    public final void q(int i) {
        this.W.S = i;
    }

    @Override // defpackage.AbstractC6099mf1
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.Z = onDismissListener;
    }

    @Override // defpackage.AbstractC6099mf1
    public final void s(boolean z) {
        this.i0 = z;
    }

    @Override // defpackage.AbstractC6099mf1
    public final void t(int i) {
        C8242uf1 c8242uf1 = this.W;
        c8242uf1.T = i;
        c8242uf1.U = true;
    }
}
