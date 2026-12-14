package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.getmaya.android.R;
import java.util.ArrayList;

/* JADX INFO: renamed from: v2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8339v2 implements InterfaceC9314yf1 {
    public final Context O;
    public Context P;
    public MenuC3957ef1 Q;
    public final LayoutInflater R;
    public InterfaceC9046xf1 S;
    public ActionMenuView U;
    public C8071u2 V;
    public Drawable W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public int a0;
    public int b0;
    public int c0;
    public boolean d0;
    public C7535s2 f0;
    public C7535s2 g0;
    public RunnableC2218Vi0 h0;
    public C7803t2 i0;
    public final int T = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray e0 = new SparseBooleanArray();
    public final C6666om0 j0 = new C6666om0(this, 4);

    public C8339v2(Context context) {
        this.O = context;
        this.R = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(MenuItemC5295jf1 menuItemC5295jf1, View view, ViewGroup viewGroup) {
        InterfaceC0128Bf1 interfaceC0128Bf1;
        View view2 = menuItemC5295jf1.z;
        if (view2 == null) {
            view2 = null;
        }
        if (view2 == null || menuItemC5295jf1.c()) {
            if (view instanceof InterfaceC0128Bf1) {
                interfaceC0128Bf1 = (InterfaceC0128Bf1) view;
            } else {
                interfaceC0128Bf1 = (InterfaceC0128Bf1) this.R.inflate(this.T, viewGroup, false);
            }
            interfaceC0128Bf1.a(menuItemC5295jf1);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) interfaceC0128Bf1;
            actionMenuItemView.setItemInvoker(this.U);
            if (this.i0 == null) {
                this.i0 = new C7803t2(this);
            }
            actionMenuItemView.setPopupCallback(this.i0);
            view2 = (View) interfaceC0128Bf1;
        }
        view2.setVisibility(menuItemC5295jf1.B ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C8875x2)) {
            view2.setLayoutParams(ActionMenuView.i(layoutParams));
        }
        return view2;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final boolean b(MenuItemC5295jf1 menuItemC5295jf1) {
        return false;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final void c(InterfaceC9046xf1 interfaceC9046xf1) {
        this.S = interfaceC9046xf1;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final boolean d(MenuItemC5295jf1 menuItemC5295jf1) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC9314yf1
    public final void e() {
        int i;
        ViewGroup viewGroup = this.U;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            MenuC3957ef1 menuC3957ef1 = this.Q;
            if (menuC3957ef1 != null) {
                menuC3957ef1.i();
                ArrayList arrayListK = this.Q.k();
                int size = arrayListK.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    MenuItemC5295jf1 menuItemC5295jf1 = (MenuItemC5295jf1) arrayListK.get(i2);
                    if (menuItemC5295jf1.d()) {
                        View childAt = viewGroup.getChildAt(i);
                        MenuItemC5295jf1 itemData = childAt instanceof InterfaceC0128Bf1 ? ((InterfaceC0128Bf1) childAt).getItemData() : null;
                        View viewA = a(menuItemC5295jf1, childAt, viewGroup);
                        if (menuItemC5295jf1 != itemData) {
                            viewA.setPressed(false);
                            viewA.jumpDrawablesToCurrentState();
                        }
                        if (viewA != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewA);
                            }
                            this.U.addView(viewA, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.V) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        this.U.requestLayout();
        MenuC3957ef1 menuC3957ef2 = this.Q;
        if (menuC3957ef2 != null) {
            menuC3957ef2.i();
            ArrayList arrayList2 = menuC3957ef2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ((MenuItemC5295jf1) arrayList2.get(i3)).getClass();
            }
        }
        MenuC3957ef1 menuC3957ef3 = this.Q;
        if (menuC3957ef3 != null) {
            menuC3957ef3.i();
            arrayList = menuC3957ef3.j;
        }
        if (this.Y && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((MenuItemC5295jf1) arrayList.get(0)).B;
            } else if (size3 > 0) {
                z = true;
            }
        }
        if (z) {
            if (this.V == null) {
                this.V = new C8071u2(this, this.O);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.V.getParent();
            if (viewGroup3 != this.U) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.V);
                }
                ActionMenuView actionMenuView = this.U;
                C8071u2 c8071u2 = this.V;
                actionMenuView.getClass();
                C8875x2 c8875x2H = ActionMenuView.h();
                c8875x2H.a = true;
                actionMenuView.addView(c8071u2, c8875x2H);
            }
        } else {
            C8071u2 c8071u3 = this.V;
            if (c8071u3 != null) {
                ViewParent parent = c8071u3.getParent();
                ActionMenuView actionMenuView2 = this.U;
                if (parent == actionMenuView2) {
                    actionMenuView2.removeView(this.V);
                }
            }
        }
        this.U.setOverflowReserved(this.Y);
    }

    public final boolean f() {
        ActionMenuView actionMenuView;
        RunnableC2218Vi0 runnableC2218Vi0 = this.h0;
        if (runnableC2218Vi0 != null && (actionMenuView = this.U) != null) {
            actionMenuView.removeCallbacks(runnableC2218Vi0);
            this.h0 = null;
            return true;
        }
        C7535s2 c7535s2 = this.f0;
        if (c7535s2 == null) {
            return false;
        }
        if (c7535s2.b()) {
            c7535s2.j.dismiss();
        }
        return true;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final void g(MenuC3957ef1 menuC3957ef1, boolean z) {
        f();
        C7535s2 c7535s2 = this.g0;
        if (c7535s2 != null && c7535s2.b()) {
            c7535s2.j.dismiss();
        }
        InterfaceC9046xf1 interfaceC9046xf1 = this.S;
        if (interfaceC9046xf1 != null) {
            interfaceC9046xf1.g(menuC3957ef1, z);
        }
    }

    @Override // defpackage.InterfaceC9314yf1
    public final void h(Context context, MenuC3957ef1 menuC3957ef1) {
        this.P = context;
        LayoutInflater.from(context);
        this.Q = menuC3957ef1;
        Resources resources = context.getResources();
        if (!this.Z) {
            this.Y = true;
        }
        int i = 2;
        this.a0 = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.c0 = i;
        int measuredWidth = this.a0;
        if (this.Y) {
            if (this.V == null) {
                C8071u2 c8071u2 = new C8071u2(this, this.O);
                this.V = c8071u2;
                if (this.X) {
                    c8071u2.setImageDrawable(this.W);
                    this.W = null;
                    this.X = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.V.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.V.getMeasuredWidth();
        } else {
            this.V = null;
        }
        this.b0 = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC9314yf1
    public final boolean i(SubMenuC3463co2 subMenuC3463co2) {
        boolean z;
        if (!subMenuC3463co2.hasVisibleItems()) {
            return false;
        }
        SubMenuC3463co2 subMenuC3463co3 = subMenuC3463co2;
        while (true) {
            MenuC3957ef1 menuC3957ef1 = subMenuC3463co3.v;
            if (menuC3957ef1 == this.Q) {
                break;
            }
            subMenuC3463co3 = (SubMenuC3463co2) menuC3957ef1;
        }
        ActionMenuView actionMenuView = this.U;
        View view = null;
        view = null;
        if (actionMenuView != null) {
            int childCount = actionMenuView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = actionMenuView.getChildAt(i);
                if ((childAt instanceof InterfaceC0128Bf1) && ((InterfaceC0128Bf1) childAt).getItemData() == subMenuC3463co3.w) {
                    view = childAt;
                    break;
                }
            }
        }
        if (view == null) {
            return false;
        }
        subMenuC3463co2.w.getClass();
        int size = subMenuC3463co2.f.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z = false;
                break;
            }
            MenuItem item = subMenuC3463co2.getItem(i2);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i2++;
        }
        C7535s2 c7535s2 = new C7535s2(this, this.P, subMenuC3463co2, view);
        this.g0 = c7535s2;
        c7535s2.h = z;
        AbstractC6099mf1 abstractC6099mf1 = c7535s2.j;
        if (abstractC6099mf1 != null) {
            abstractC6099mf1.o(z);
        }
        C7535s2 c7535s3 = this.g0;
        if (!c7535s3.b()) {
            if (c7535s3.f == null) {
                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            }
            c7535s3.d(0, 0, false, false);
        }
        InterfaceC9046xf1 interfaceC9046xf1 = this.S;
        if (interfaceC9046xf1 != null) {
            interfaceC9046xf1.z(subMenuC3463co2);
        }
        return true;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final boolean j() {
        int size;
        ArrayList arrayListK;
        int i;
        boolean z;
        MenuC3957ef1 menuC3957ef1 = this.Q;
        if (menuC3957ef1 != null) {
            arrayListK = menuC3957ef1.k();
            size = arrayListK.size();
        } else {
            size = 0;
            arrayListK = null;
        }
        int i2 = this.c0;
        int i3 = this.b0;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ActionMenuView actionMenuView = this.U;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            MenuItemC5295jf1 menuItemC5295jf1 = (MenuItemC5295jf1) arrayListK.get(i4);
            int i7 = menuItemC5295jf1.y;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (this.d0 && menuItemC5295jf1.B) {
                i2 = 0;
            }
            i4++;
        }
        if (this.Y && (z2 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = this.e0;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            MenuItemC5295jf1 menuItemC5295jf2 = (MenuItemC5295jf1) arrayListK.get(i9);
            int i11 = menuItemC5295jf2.y;
            boolean z3 = (i11 & 2) == i ? z : false;
            int i12 = menuItemC5295jf2.b;
            if (z3) {
                View viewA = a(menuItemC5295jf2, null, actionMenuView);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                menuItemC5295jf2.f(z);
            } else {
                if ((i11 & 1) == z) {
                    boolean z4 = sparseBooleanArray.get(i12);
                    boolean z5 = ((i8 > 0 || z4) && i3 > 0) ? z : false;
                    if (z5) {
                        View viewA2 = a(menuItemC5295jf2, null, actionMenuView);
                        viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewA2.getMeasuredWidth();
                        i3 -= measuredWidth2;
                        if (i10 == 0) {
                            i10 = measuredWidth2;
                        }
                        z5 &= i3 + i10 > 0;
                    }
                    if (z5 && i12 != 0) {
                        sparseBooleanArray.put(i12, true);
                    } else if (z4) {
                        sparseBooleanArray.put(i12, false);
                        for (int i13 = 0; i13 < i9; i13++) {
                            MenuItemC5295jf1 menuItemC5295jf3 = (MenuItemC5295jf1) arrayListK.get(i13);
                            if (menuItemC5295jf3.b == i12) {
                                if (menuItemC5295jf3.d()) {
                                    i8++;
                                }
                                menuItemC5295jf3.f(false);
                            }
                        }
                    }
                    if (z5) {
                        i8--;
                    }
                    menuItemC5295jf2.f(z5);
                } else {
                    menuItemC5295jf2.f(false);
                }
                i9++;
                i = 2;
                z = true;
            }
            i9++;
            i = 2;
            z = true;
        }
        return z;
    }

    public final boolean k() {
        MenuC3957ef1 menuC3957ef1;
        if (!this.Y) {
            return false;
        }
        C7535s2 c7535s2 = this.f0;
        if ((c7535s2 != null && c7535s2.b()) || (menuC3957ef1 = this.Q) == null || this.U == null || this.h0 != null) {
            return false;
        }
        menuC3957ef1.i();
        if (menuC3957ef1.j.isEmpty()) {
            return false;
        }
        RunnableC2218Vi0 runnableC2218Vi0 = new RunnableC2218Vi0((Object) this, (Object) new C7535s2(this, this.P, this.Q, this.V), false, 1);
        this.h0 = runnableC2218Vi0;
        this.U.post(runnableC2218Vi0);
        return true;
    }
}
