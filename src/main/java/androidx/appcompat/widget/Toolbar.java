package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.getmaya.android.R;
import defpackage.AbstractC7358rM2;
import defpackage.C0022Af;
import defpackage.C0061Ao2;
import defpackage.C1563Pa1;
import defpackage.C2231Vl1;
import defpackage.C2659Zo1;
import defpackage.C4188fX1;
import defpackage.C6365nf;
import defpackage.C6633of;
import defpackage.C7535s2;
import defpackage.C8339v2;
import defpackage.EL2;
import defpackage.FC2;
import defpackage.GC2;
import defpackage.HC2;
import defpackage.IC2;
import defpackage.InterfaceC2848aX;
import defpackage.JC2;
import defpackage.JN1;
import defpackage.KC2;
import defpackage.LC2;
import defpackage.LS1;
import defpackage.MenuC3957ef1;
import defpackage.MenuItemC5295jf1;
import defpackage.NC2;
import defpackage.RunnableC1963Sw1;
import defpackage.RunnableC5804la;
import defpackage.Va3;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public HC2 A0;
    public boolean B0;
    public OnBackInvokedCallback C0;
    public OnBackInvokedDispatcher D0;
    public boolean E0;
    public final RunnableC5804la F0;
    public ActionMenuView O;
    public C0022Af P;
    public C0022Af Q;
    public C6365nf R;
    public C6633of S;
    public final Drawable T;
    public final CharSequence U;
    public C6365nf V;
    public View W;
    public Context a0;
    public int b0;
    public int c0;
    public int d0;
    public final int e0;
    public final int f0;
    public int g0;
    public int h0;
    public int i0;
    public int j0;
    public C4188fX1 k0;
    public int l0;
    public int m0;
    public final int n0;
    public CharSequence o0;
    public CharSequence p0;
    public ColorStateList q0;
    public ColorStateList r0;
    public boolean s0;
    public boolean t0;
    public final ArrayList u0;
    public final ArrayList v0;
    public final int[] w0;
    public final LS1 x0;
    public final C1563Pa1 y0;
    public LC2 z0;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.n0 = 8388627;
        this.u0 = new ArrayList();
        this.v0 = new ArrayList();
        this.w0 = new int[2];
        this.x0 = new LS1(28);
        new ArrayList();
        int i = 13;
        this.y0 = new C1563Pa1(this, i);
        this.F0 = new RunnableC5804la(this, i);
        Context context2 = getContext();
        int[] iArr = JN1.s;
        C2231Vl1 c2231Vl1R = C2231Vl1.r(context2, attributeSet, iArr, R.attr.toolbarStyle, 0);
        EL2.c(this, context, iArr, attributeSet, (TypedArray) c2231Vl1R.Q, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) c2231Vl1R.Q;
        this.c0 = typedArray.getResourceId(28, 0);
        this.d0 = typedArray.getResourceId(19, 0);
        this.n0 = typedArray.getInteger(0, 8388627);
        this.e0 = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.j0 = dimensionPixelOffset;
        this.i0 = dimensionPixelOffset;
        this.h0 = dimensionPixelOffset;
        this.g0 = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.g0 = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.h0 = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.i0 = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.j0 = dimensionPixelOffset5;
        }
        this.f0 = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        C4188fX1 c4188fX1 = this.k0;
        c4188fX1.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            c4188fX1.e = dimensionPixelSize;
            c4188fX1.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            c4188fX1.f = dimensionPixelSize2;
            c4188fX1.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            c4188fX1.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.l0 = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.m0 = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.T = c2231Vl1R.k(4);
        this.U = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.a0 = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableK = c2231Vl1R.k(16);
        if (drawableK != null) {
            setNavigationIcon(drawableK);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableK2 = c2231Vl1R.k(11);
        if (drawableK2 != null) {
            setLogo(drawableK2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(c2231Vl1R.j(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(c2231Vl1R.j(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        c2231Vl1R.v();
    }

    public static IC2 g() {
        IC2 ic2 = new IC2(-2, -2);
        ic2.b = 0;
        ic2.a = 8388627;
        return ic2;
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C0061Ao2(getContext());
    }

    public static IC2 h(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof IC2;
        if (z) {
            IC2 ic2 = (IC2) layoutParams;
            IC2 ic3 = new IC2(ic2);
            ic3.b = 0;
            ic3.b = ic2.b;
            return ic3;
        }
        if (z) {
            IC2 ic4 = new IC2((IC2) layoutParams);
            ic4.b = 0;
            return ic4;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            IC2 ic5 = new IC2(layoutParams);
            ic5.b = 0;
            return ic5;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        IC2 ic6 = new IC2(marginLayoutParams);
        ic6.b = 0;
        ((ViewGroup.MarginLayoutParams) ic6).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) ic6).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) ic6).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) ic6).bottomMargin = marginLayoutParams.bottomMargin;
        return ic6;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(ArrayList arrayList, int i) {
        Field field = EL2.a;
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                IC2 ic2 = (IC2) childAt.getLayoutParams();
                if (ic2.b == 0 && r(childAt) && i(ic2.a) == absoluteGravity) {
                    arrayList.add(childAt);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            IC2 ic3 = (IC2) childAt2.getLayoutParams();
            if (ic3.b == 0 && r(childAt2) && i(ic3.a) == absoluteGravity) {
                arrayList.add(childAt2);
            }
        }
    }

    public final void b(View view, boolean z) {
        IC2 ic2H;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            ic2H = g();
        } else {
            ic2H = !checkLayoutParams(layoutParams) ? h(layoutParams) : (IC2) layoutParams;
        }
        ic2H.b = 1;
        if (!z || this.W == null) {
            addView(view, ic2H);
        } else {
            view.setLayoutParams(ic2H);
            this.v0.add(view);
        }
    }

    public final void c() {
        if (this.V == null) {
            C6365nf c6365nf = new C6365nf(getContext());
            this.V = c6365nf;
            c6365nf.setImageDrawable(this.T);
            this.V.setContentDescription(this.U);
            IC2 ic2G = g();
            ic2G.a = (this.e0 & 112) | 8388611;
            ic2G.b = 2;
            this.V.setLayoutParams(ic2G);
            this.V.setOnClickListener(new FC2(this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof IC2);
    }

    public final void d() {
        if (this.k0 == null) {
            C4188fX1 c4188fX1 = new C4188fX1();
            c4188fX1.a = 0;
            c4188fX1.b = 0;
            c4188fX1.c = Integer.MIN_VALUE;
            c4188fX1.d = Integer.MIN_VALUE;
            c4188fX1.e = 0;
            c4188fX1.f = 0;
            c4188fX1.g = false;
            c4188fX1.h = false;
            this.k0 = c4188fX1;
        }
    }

    public final void e() {
        if (this.O == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.O = actionMenuView;
            actionMenuView.setPopupTheme(this.b0);
            this.O.setOnMenuItemClickListener(this.y0);
            ActionMenuView actionMenuView2 = this.O;
            C2659Zo1 c2659Zo1 = new C2659Zo1(this, 10);
            actionMenuView2.k0 = null;
            actionMenuView2.l0 = c2659Zo1;
            IC2 ic2G = g();
            ic2G.a = (this.e0 & 112) | 8388613;
            this.O.setLayoutParams(ic2G);
            b(this.O, false);
        }
        ActionMenuView actionMenuView3 = this.O;
        if (actionMenuView3.g0 == null) {
            MenuC3957ef1 menuC3957ef1 = (MenuC3957ef1) actionMenuView3.getMenu();
            if (this.A0 == null) {
                this.A0 = new HC2(this);
            }
            this.O.setExpandedActionViewsExclusive(true);
            menuC3957ef1.b(this.A0, this.a0);
            s();
        }
    }

    public final void f() {
        if (this.R == null) {
            this.R = new C6365nf(getContext());
            IC2 ic2G = g();
            ic2G.a = (this.e0 & 112) | 8388611;
            this.R.setLayoutParams(ic2G);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return h(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C6365nf c6365nf = this.V;
        if (c6365nf != null) {
            return c6365nf.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C6365nf c6365nf = this.V;
        if (c6365nf != null) {
            return c6365nf.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C4188fX1 c4188fX1 = this.k0;
        if (c4188fX1 != null) {
            return c4188fX1.g ? c4188fX1.a : c4188fX1.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.m0;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C4188fX1 c4188fX1 = this.k0;
        if (c4188fX1 != null) {
            return c4188fX1.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C4188fX1 c4188fX1 = this.k0;
        if (c4188fX1 != null) {
            return c4188fX1.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C4188fX1 c4188fX1 = this.k0;
        if (c4188fX1 != null) {
            return c4188fX1.g ? c4188fX1.b : c4188fX1.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.l0;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuC3957ef1 menuC3957ef1;
        ActionMenuView actionMenuView = this.O;
        return (actionMenuView == null || (menuC3957ef1 = actionMenuView.g0) == null || !menuC3957ef1.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.m0, 0));
    }

    public int getCurrentContentInsetLeft() {
        Field field = EL2.a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        Field field = EL2.a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.l0, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C6633of c6633of = this.S;
        if (c6633of != null) {
            return c6633of.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C6633of c6633of = this.S;
        if (c6633of != null) {
            return c6633of.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.O.getMenu();
    }

    public View getNavButtonView() {
        return this.R;
    }

    public CharSequence getNavigationContentDescription() {
        C6365nf c6365nf = this.R;
        if (c6365nf != null) {
            return c6365nf.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C6365nf c6365nf = this.R;
        if (c6365nf != null) {
            return c6365nf.getDrawable();
        }
        return null;
    }

    public C8339v2 getOuterActionMenuPresenter() {
        return null;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.O.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.a0;
    }

    public int getPopupTheme() {
        return this.b0;
    }

    public CharSequence getSubtitle() {
        return this.p0;
    }

    public final TextView getSubtitleTextView() {
        return this.Q;
    }

    public CharSequence getTitle() {
        return this.o0;
    }

    public int getTitleMarginBottom() {
        return this.j0;
    }

    public int getTitleMarginEnd() {
        return this.h0;
    }

    public int getTitleMarginStart() {
        return this.g0;
    }

    public int getTitleMarginTop() {
        return this.i0;
    }

    public final TextView getTitleTextView() {
        return this.P;
    }

    public InterfaceC2848aX getWrapper() {
        Drawable drawable;
        if (this.z0 == null) {
            LC2 lc2 = new LC2();
            lc2.l = 0;
            lc2.a = this;
            lc2.h = getTitle();
            lc2.i = getSubtitle();
            lc2.g = lc2.h != null;
            lc2.f = getNavigationIcon();
            C2231Vl1 c2231Vl1R = C2231Vl1.r(getContext(), null, JN1.a, R.attr.actionBarStyle, 0);
            lc2.m = c2231Vl1R.k(15);
            TypedArray typedArray = (TypedArray) c2231Vl1R.Q;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                lc2.g = true;
                lc2.h = text;
                if ((lc2.b & 8) != 0) {
                    Toolbar toolbar = lc2.a;
                    toolbar.setTitle(text);
                    if (lc2.g) {
                        EL2.e(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                lc2.i = text2;
                if ((lc2.b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawableK = c2231Vl1R.k(20);
            if (drawableK != null) {
                lc2.e = drawableK;
                lc2.c();
            }
            Drawable drawableK2 = c2231Vl1R.k(17);
            if (drawableK2 != null) {
                lc2.d = drawableK2;
                lc2.c();
            }
            if (lc2.f == null && (drawable = lc2.m) != null) {
                lc2.f = drawable;
                int i = lc2.b & 4;
                Toolbar toolbar2 = lc2.a;
                if (i != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            lc2.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = lc2.c;
                if (view != null && (lc2.b & 16) != 0) {
                    removeView(view);
                }
                lc2.c = viewInflate;
                if (viewInflate != null && (lc2.b & 16) != 0) {
                    addView(viewInflate);
                }
                lc2.a(lc2.b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.k0.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.c0 = resourceId2;
                C0022Af c0022Af = this.P;
                if (c0022Af != null) {
                    c0022Af.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.d0 = resourceId3;
                C0022Af c0022Af2 = this.Q;
                if (c0022Af2 != null) {
                    c0022Af2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            c2231Vl1R.v();
            if (R.string.abc_action_bar_up_description != lc2.l) {
                lc2.l = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i2 = lc2.l;
                    lc2.j = i2 != 0 ? getContext().getString(i2) : null;
                    lc2.b();
                }
            }
            lc2.j = getNavigationContentDescription();
            setNavigationOnClickListener(new FC2(lc2));
            this.z0 = lc2;
        }
        return this.z0;
    }

    public final int i(int i) {
        Field field = EL2.a;
        int layoutDirection = getLayoutDirection();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, layoutDirection) & 7;
        if (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) {
            return absoluteGravity;
        }
        return layoutDirection == 1 ? 5 : 3;
    }

    public final int j(View view, int i) {
        IC2 ic2 = (IC2) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = ic2.a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.n0 & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) ic2).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) ic2).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) ic2).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public final boolean m(View view) {
        return view.getParent() == this || this.v0.contains(view);
    }

    public final int n(View view, int i, int i2, int[] iArr) {
        IC2 ic2 = (IC2) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) ic2).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) ic2).rightMargin + iMax;
    }

    public final int o(View view, int i, int i2, int[] iArr) {
        IC2 ic2 = (IC2) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) ic2).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) ic2).leftMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.F0);
        s();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.t0 = false;
        }
        if (!this.t0) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.t0 = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.t0 = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0262  */
    /* JADX WARN: Code duplicated, block: B:101:0x0284  */
    /* JADX WARN: Code duplicated, block: B:103:0x0287  */
    /* JADX WARN: Code duplicated, block: B:104:0x028c  */
    /* JADX WARN: Code duplicated, block: B:107:0x029b A[LOOP:0: B:106:0x0299->B:107:0x029b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x02b8 A[LOOP:1: B:109:0x02b6->B:110:0x02b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x02d6 A[LOOP:2: B:112:0x02d4->B:113:0x02d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x0317 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0319  */
    /* JADX WARN: Code duplicated, block: B:119:0x031d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0325 A[LOOP:3: B:121:0x0323->B:122:0x0325, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:43:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x012d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0130  */
    /* JADX WARN: Code duplicated, block: B:52:0x0134  */
    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:56:0x0147  */
    /* JADX WARN: Code duplicated, block: B:58:0x014f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x016a  */
    /* JADX WARN: Code duplicated, block: B:67:0x016e  */
    /* JADX WARN: Code duplicated, block: B:69:0x017d  */
    /* JADX WARN: Code duplicated, block: B:70:0x017f  */
    /* JADX WARN: Code duplicated, block: B:72:0x018a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0196  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x0216  */
    /* JADX WARN: Code duplicated, block: B:89:0x0219  */
    /* JADX WARN: Code duplicated, block: B:91:0x0222 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0224  */
    /* JADX WARN: Code duplicated, block: B:94:0x0228  */
    /* JADX WARN: Code duplicated, block: B:97:0x023c  */
    /* JADX WARN: Code duplicated, block: B:98:0x025f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iN;
        int iO;
        int iMax;
        int iMin;
        boolean zR;
        boolean zR2;
        int measuredHeight;
        C0022Af c0022Af;
        C0022Af c0022Af2;
        IC2 ic2;
        IC2 ic3;
        boolean z2;
        int i5;
        int i6;
        int paddingTop;
        int i7;
        int iMax2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iMax3;
        int i13;
        int i14;
        int i15;
        int i16;
        ArrayList arrayList;
        int size;
        int iN2;
        int i17;
        int i18;
        int size2;
        int i19;
        int size3;
        int i20;
        int i21;
        int i22;
        int measuredWidth;
        int i23;
        int i24;
        int size4;
        int i25;
        Field field = EL2.a;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i26 = width - paddingRight;
        int[] iArr = this.w0;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (r(this.R)) {
            if (z3) {
                iO = o(this.R, i26, iMin2, iArr);
                iN = paddingLeft;
            } else {
                iN = n(this.R, paddingLeft, iMin2, iArr);
            }
            if (r(this.V)) {
                if (z3) {
                    iO = o(this.V, iO, iMin2, iArr);
                } else {
                    iN = n(this.V, iN, iMin2, iArr);
                }
            }
            if (r(this.O)) {
                if (z3) {
                    iN = n(this.O, iN, iMin2, iArr);
                } else {
                    iO = o(this.O, iO, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iN);
            iArr[1] = Math.max(0, currentContentInsetRight - (i26 - iO));
            iMax = Math.max(iN, currentContentInsetLeft);
            iMin = Math.min(iO, i26 - currentContentInsetRight);
            if (r(this.W)) {
                if (z3) {
                    iMin = o(this.W, iMin, iMin2, iArr);
                } else {
                    iMax = n(this.W, iMax, iMin2, iArr);
                }
            }
            if (r(this.S)) {
                if (z3) {
                    iMin = o(this.S, iMin, iMin2, iArr);
                } else {
                    iMax = n(this.S, iMax, iMin2, iArr);
                }
            }
            zR = r(this.P);
            zR2 = r(this.Q);
            if (zR) {
                IC2 ic4 = (IC2) this.P.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) ic4).bottomMargin + this.P.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) ic4).topMargin;
            } else {
                measuredHeight = 0;
            }
            if (zR2) {
                IC2 ic5 = (IC2) this.Q.getLayoutParams();
                measuredHeight += this.Q.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) ic5).topMargin + ((ViewGroup.MarginLayoutParams) ic5).bottomMargin;
            }
            if (!zR || zR2) {
                if (zR) {
                    c0022Af = this.P;
                } else {
                    c0022Af = this.Q;
                }
                if (zR2) {
                    c0022Af2 = this.Q;
                } else {
                    c0022Af2 = this.P;
                }
                ic2 = (IC2) c0022Af.getLayoutParams();
                ic3 = (IC2) c0022Af2.getLayoutParams();
                z2 = (!zR && this.P.getMeasuredWidth() > 0) || (zR2 && this.Q.getMeasuredWidth() > 0);
                i5 = this.n0 & 112;
                i6 = iMin2;
                if (i5 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) ic2).topMargin + this.i0;
                } else if (i5 != 80) {
                    iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i13 = ((ViewGroup.MarginLayoutParams) ic2).topMargin + this.i0;
                    if (iMax3 < i13) {
                        iMax3 = i13;
                    } else {
                        i14 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                        i15 = ((ViewGroup.MarginLayoutParams) ic2).bottomMargin;
                        i16 = this.j0;
                        if (i14 < i15 + i16) {
                            iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) ic3).bottomMargin + i16) - i14));
                        }
                    }
                    paddingTop = paddingTop2 + iMax3;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) ic3).bottomMargin) - this.j0) - measuredHeight;
                }
                if (z3) {
                    if (z2) {
                        i10 = this.g0;
                    } else {
                        i10 = 0;
                    }
                    int i27 = i10 - iArr[1];
                    iMin -= Math.max(0, i27);
                    iArr[1] = Math.max(0, -i27);
                    if (zR) {
                        IC2 ic6 = (IC2) this.P.getLayoutParams();
                        int measuredWidth2 = iMin - this.P.getMeasuredWidth();
                        int measuredHeight2 = this.P.getMeasuredHeight() + paddingTop;
                        this.P.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i11 = measuredWidth2 - this.h0;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) ic6).bottomMargin;
                    } else {
                        i11 = iMin;
                    }
                    if (zR2) {
                        int i28 = paddingTop + ((ViewGroup.MarginLayoutParams) ((IC2) this.Q.getLayoutParams())).topMargin;
                        this.Q.layout(iMin - this.Q.getMeasuredWidth(), i28, iMin, this.Q.getMeasuredHeight() + i28);
                        i12 = iMin - this.h0;
                    } else {
                        i12 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i11, i12);
                    }
                    iMax = iMax;
                } else {
                    if (z2) {
                        i7 = this.g0;
                    } else {
                        i7 = 0;
                    }
                    int i29 = i7 - iArr[0];
                    iMax2 = Math.max(0, i29) + iMax;
                    iArr[0] = Math.max(0, -i29);
                    if (zR) {
                        IC2 ic7 = (IC2) this.P.getLayoutParams();
                        int measuredWidth3 = this.P.getMeasuredWidth() + iMax2;
                        int measuredHeight3 = this.P.getMeasuredHeight() + paddingTop;
                        this.P.layout(iMax2, paddingTop, measuredWidth3, measuredHeight3);
                        i8 = measuredWidth3 + this.h0;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) ic7).bottomMargin;
                    } else {
                        i8 = iMax2;
                    }
                    if (zR2) {
                        int i30 = paddingTop + ((ViewGroup.MarginLayoutParams) ((IC2) this.Q.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.Q.getMeasuredWidth() + iMax2;
                        this.Q.layout(iMax2, i30, measuredWidth4, this.Q.getMeasuredHeight() + i30);
                        i9 = measuredWidth4 + this.h0;
                    } else {
                        i9 = iMax2;
                    }
                    if (z2) {
                        iMax = Math.max(i8, i9);
                    } else {
                        iMax = iMax2;
                    }
                }
            } else {
                paddingLeft = paddingLeft;
                i6 = iMin2;
            }
            arrayList = this.u0;
            a(arrayList, 3);
            size = arrayList.size();
            iN2 = iMax;
            for (i17 = 0; i17 < size; i17++) {
                iN2 = n((View) arrayList.get(i17), iN2, i6, iArr);
            }
            i18 = i6;
            a(arrayList, 5);
            size2 = arrayList.size();
            for (i19 = 0; i19 < size2; i19++) {
                iMin = o((View) arrayList.get(i19), iMin, i18, iArr);
            }
            a(arrayList, 1);
            int i31 = iArr[0];
            int i32 = iArr[1];
            size3 = arrayList.size();
            i20 = i32;
            i21 = i31;
            i22 = 0;
            measuredWidth = 0;
            while (i22 < size3) {
                View view = (View) arrayList.get(i22);
                IC2 ic8 = (IC2) view.getLayoutParams();
                int i33 = ((ViewGroup.MarginLayoutParams) ic8).leftMargin - i21;
                int i34 = ((ViewGroup.MarginLayoutParams) ic8).rightMargin - i20;
                int iMax4 = Math.max(0, i33);
                int iMax5 = Math.max(0, i34);
                int iMax6 = Math.max(0, -i33);
                int iMax7 = Math.max(0, -i34);
                measuredWidth += view.getMeasuredWidth() + iMax4 + iMax5;
                i22++;
                i20 = iMax7;
                i21 = iMax6;
            }
            i23 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i24 = measuredWidth + i23;
            if (i23 >= iN2) {
                if (i24 > iMin) {
                    iN2 = i23 - (i24 - iMin);
                } else {
                    iN2 = i23;
                }
            }
            size4 = arrayList.size();
            for (i25 = 0; i25 < size4; i25++) {
                iN2 = n((View) arrayList.get(i25), iN2, i18, iArr);
            }
            arrayList.clear();
        }
        iN = paddingLeft;
        iO = i26;
        if (r(this.V)) {
            if (z3) {
                iO = o(this.V, iO, iMin2, iArr);
            } else {
                iN = n(this.V, iN, iMin2, iArr);
            }
        }
        if (r(this.O)) {
            if (z3) {
                iN = n(this.O, iN, iMin2, iArr);
            } else {
                iO = o(this.O, iO, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iN);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i26 - iO));
        iMax = Math.max(iN, currentContentInsetLeft2);
        iMin = Math.min(iO, i26 - currentContentInsetRight2);
        if (r(this.W)) {
            if (z3) {
                iMin = o(this.W, iMin, iMin2, iArr);
            } else {
                iMax = n(this.W, iMax, iMin2, iArr);
            }
        }
        if (r(this.S)) {
            if (z3) {
                iMin = o(this.S, iMin, iMin2, iArr);
            } else {
                iMax = n(this.S, iMax, iMin2, iArr);
            }
        }
        zR = r(this.P);
        zR2 = r(this.Q);
        if (zR) {
            IC2 ic9 = (IC2) this.P.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) ic9).bottomMargin + this.P.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) ic9).topMargin;
        } else {
            measuredHeight = 0;
        }
        if (zR2) {
            IC2 ic10 = (IC2) this.Q.getLayoutParams();
            measuredHeight += this.Q.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) ic10).topMargin + ((ViewGroup.MarginLayoutParams) ic10).bottomMargin;
        }
        if (zR) {
            if (zR) {
                c0022Af = this.P;
            } else {
                c0022Af = this.Q;
            }
            if (zR2) {
                c0022Af2 = this.Q;
            } else {
                c0022Af2 = this.P;
            }
            ic2 = (IC2) c0022Af.getLayoutParams();
            ic3 = (IC2) c0022Af2.getLayoutParams();
            if (zR) {
            }
            i5 = this.n0 & 112;
            i6 = iMin2;
            if (i5 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) ic2).topMargin + this.i0;
            } else if (i5 != 80) {
                iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i13 = ((ViewGroup.MarginLayoutParams) ic2).topMargin + this.i0;
                if (iMax3 < i13) {
                    iMax3 = i13;
                } else {
                    i14 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                    i15 = ((ViewGroup.MarginLayoutParams) ic2).bottomMargin;
                    i16 = this.j0;
                    if (i14 < i15 + i16) {
                        iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) ic3).bottomMargin + i16) - i14));
                    }
                }
                paddingTop = paddingTop2 + iMax3;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) ic3).bottomMargin) - this.j0) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i10 = this.g0;
                } else {
                    i10 = 0;
                }
                int i210 = i10 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zR) {
                    IC2 ic11 = (IC2) this.P.getLayoutParams();
                    int measuredWidth5 = iMin - this.P.getMeasuredWidth();
                    int measuredHeight4 = this.P.getMeasuredHeight() + paddingTop;
                    this.P.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i11 = measuredWidth5 - this.h0;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) ic11).bottomMargin;
                } else {
                    i11 = iMin;
                }
                if (zR2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((IC2) this.Q.getLayoutParams())).topMargin;
                    this.Q.layout(iMin - this.Q.getMeasuredWidth(), i211, iMin, this.Q.getMeasuredHeight() + i211);
                    i12 = iMin - this.h0;
                } else {
                    i12 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i11, i12);
                }
                iMax = iMax;
            } else {
                if (z2) {
                    i7 = this.g0;
                } else {
                    i7 = 0;
                }
                int i212 = i7 - iArr[0];
                iMax2 = Math.max(0, i212) + iMax;
                iArr[0] = Math.max(0, -i212);
                if (zR) {
                    IC2 ic12 = (IC2) this.P.getLayoutParams();
                    int measuredWidth6 = this.P.getMeasuredWidth() + iMax2;
                    int measuredHeight5 = this.P.getMeasuredHeight() + paddingTop;
                    this.P.layout(iMax2, paddingTop, measuredWidth6, measuredHeight5);
                    i8 = measuredWidth6 + this.h0;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) ic12).bottomMargin;
                } else {
                    i8 = iMax2;
                }
                if (zR2) {
                    int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((IC2) this.Q.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.Q.getMeasuredWidth() + iMax2;
                    this.Q.layout(iMax2, i35, measuredWidth7, this.Q.getMeasuredHeight() + i35);
                    i9 = measuredWidth7 + this.h0;
                } else {
                    i9 = iMax2;
                }
                if (z2) {
                    iMax = Math.max(i8, i9);
                } else {
                    iMax = iMax2;
                }
            }
        } else {
            if (zR) {
                c0022Af = this.P;
            } else {
                c0022Af = this.Q;
            }
            if (zR2) {
                c0022Af2 = this.Q;
            } else {
                c0022Af2 = this.P;
            }
            ic2 = (IC2) c0022Af.getLayoutParams();
            ic3 = (IC2) c0022Af2.getLayoutParams();
            if (zR) {
            }
            i5 = this.n0 & 112;
            i6 = iMin2;
            if (i5 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) ic2).topMargin + this.i0;
            } else if (i5 != 80) {
                iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i13 = ((ViewGroup.MarginLayoutParams) ic2).topMargin + this.i0;
                if (iMax3 < i13) {
                    iMax3 = i13;
                } else {
                    i14 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                    i15 = ((ViewGroup.MarginLayoutParams) ic2).bottomMargin;
                    i16 = this.j0;
                    if (i14 < i15 + i16) {
                        iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) ic3).bottomMargin + i16) - i14));
                    }
                }
                paddingTop = paddingTop2 + iMax3;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) ic3).bottomMargin) - this.j0) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i10 = this.g0;
                } else {
                    i10 = 0;
                }
                int i213 = i10 - iArr[1];
                iMin -= Math.max(0, i213);
                iArr[1] = Math.max(0, -i213);
                if (zR) {
                    IC2 ic13 = (IC2) this.P.getLayoutParams();
                    int measuredWidth8 = iMin - this.P.getMeasuredWidth();
                    int measuredHeight6 = this.P.getMeasuredHeight() + paddingTop;
                    this.P.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i11 = measuredWidth8 - this.h0;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) ic13).bottomMargin;
                } else {
                    i11 = iMin;
                }
                if (zR2) {
                    int i214 = paddingTop + ((ViewGroup.MarginLayoutParams) ((IC2) this.Q.getLayoutParams())).topMargin;
                    this.Q.layout(iMin - this.Q.getMeasuredWidth(), i214, iMin, this.Q.getMeasuredHeight() + i214);
                    i12 = iMin - this.h0;
                } else {
                    i12 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i11, i12);
                }
                iMax = iMax;
            } else {
                if (z2) {
                    i7 = this.g0;
                } else {
                    i7 = 0;
                }
                int i215 = i7 - iArr[0];
                iMax2 = Math.max(0, i215) + iMax;
                iArr[0] = Math.max(0, -i215);
                if (zR) {
                    IC2 ic14 = (IC2) this.P.getLayoutParams();
                    int measuredWidth9 = this.P.getMeasuredWidth() + iMax2;
                    int measuredHeight7 = this.P.getMeasuredHeight() + paddingTop;
                    this.P.layout(iMax2, paddingTop, measuredWidth9, measuredHeight7);
                    i8 = measuredWidth9 + this.h0;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) ic14).bottomMargin;
                } else {
                    i8 = iMax2;
                }
                if (zR2) {
                    int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((IC2) this.Q.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.Q.getMeasuredWidth() + iMax2;
                    this.Q.layout(iMax2, i36, measuredWidth10, this.Q.getMeasuredHeight() + i36);
                    i9 = measuredWidth10 + this.h0;
                } else {
                    i9 = iMax2;
                }
                if (z2) {
                    iMax = Math.max(i8, i9);
                } else {
                    iMax = iMax2;
                }
            }
        }
        arrayList = this.u0;
        a(arrayList, 3);
        size = arrayList.size();
        iN2 = iMax;
        while (i17 < size) {
            iN2 = n((View) arrayList.get(i17), iN2, i6, iArr);
        }
        i18 = i6;
        a(arrayList, 5);
        size2 = arrayList.size();
        while (i19 < size2) {
            iMin = o((View) arrayList.get(i19), iMin, i18, iArr);
        }
        a(arrayList, 1);
        int i37 = iArr[0];
        int i38 = iArr[1];
        size3 = arrayList.size();
        i20 = i38;
        i21 = i37;
        i22 = 0;
        measuredWidth = 0;
        while (i22 < size3) {
            View view2 = (View) arrayList.get(i22);
            IC2 ic15 = (IC2) view2.getLayoutParams();
            int i39 = ((ViewGroup.MarginLayoutParams) ic15).leftMargin - i21;
            int i310 = ((ViewGroup.MarginLayoutParams) ic15).rightMargin - i20;
            int iMax8 = Math.max(0, i39);
            int iMax9 = Math.max(0, i310);
            int iMax10 = Math.max(0, -i39);
            int iMax11 = Math.max(0, -i310);
            measuredWidth += view2.getMeasuredWidth() + iMax8 + iMax9;
            i22++;
            i20 = iMax11;
            i21 = iMax10;
        }
        i23 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i24 = measuredWidth + i23;
        if (i23 >= iN2) {
            if (i24 > iMin) {
                iN2 = i23 - (i24 - iMin);
            } else {
                iN2 = i23;
            }
        }
        size4 = arrayList.size();
        while (i25 < size4) {
            iN2 = n((View) arrayList.get(i25), iN2, i18, iArr);
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean zA = AbstractC7358rM2.a(this);
        int i3 = !zA ? 1 : 0;
        int i4 = 0;
        if (r(this.R)) {
            q(this.R, i, 0, i2, this.f0);
            iK = k(this.R) + this.R.getMeasuredWidth();
            iMax = Math.max(0, l(this.R) + this.R.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.R.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (r(this.V)) {
            q(this.V, i, 0, i2, this.f0);
            iK = k(this.V) + this.V.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.V) + this.V.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.V.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        int[] iArr = this.w0;
        iArr[zA ? 1 : 0] = iMax4;
        if (r(this.O)) {
            q(this.O, i, iMax3, i2, this.f0);
            iK2 = k(this.O) + this.O.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.O) + this.O.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.O.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[i3] = Math.max(0, currentContentInsetEnd - iK2);
        if (r(this.W)) {
            iMax5 += p(this.W, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.W) + this.W.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.W.getMeasuredState());
        }
        if (r(this.S)) {
            iMax5 += p(this.S, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.S) + this.S.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.S.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (((IC2) childAt.getLayoutParams()).b == 0 && r(childAt)) {
                iMax5 += p(childAt, i, iMax5, i2, 0, iArr);
                iMax = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i6 = this.i0 + this.j0;
        int i7 = this.g0 + this.h0;
        if (r(this.P)) {
            p(this.P, i, iMax5 + i7, i2, i6, iArr);
            int iK3 = k(this.P) + this.P.getMeasuredWidth();
            iL = l(this.P) + this.P.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.P.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (r(this.Q)) {
            iMax2 = Math.max(iMax2, p(this.Q, i, iMax5 + i7, i2, iL + i6, iArr));
            iL += l(this.Q) + this.Q.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.Q.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax6;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax5 + iMax2, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.B0) {
            i4 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt(i8);
            if (r(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i4 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i4);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof KC2)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        KC2 kc2 = (KC2) parcelable;
        super.onRestoreInstanceState(kc2.O);
        ActionMenuView actionMenuView = this.O;
        MenuC3957ef1 menuC3957ef1 = actionMenuView != null ? actionMenuView.g0 : null;
        int i = kc2.Q;
        if (i != 0 && this.A0 != null && menuC3957ef1 != null && (menuItemFindItem = menuC3957ef1.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (kc2.R) {
            RunnableC5804la runnableC5804la = this.F0;
            removeCallbacks(runnableC5804la);
            post(runnableC5804la);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        C4188fX1 c4188fX1 = this.k0;
        boolean z = i == 1;
        if (z == c4188fX1.g) {
            return;
        }
        c4188fX1.g = z;
        if (!c4188fX1.h) {
            c4188fX1.a = c4188fX1.e;
            c4188fX1.b = c4188fX1.f;
            return;
        }
        if (z) {
            int i2 = c4188fX1.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = c4188fX1.e;
            }
            c4188fX1.a = i2;
            int i3 = c4188fX1.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = c4188fX1.f;
            }
            c4188fX1.b = i3;
            return;
        }
        int i4 = c4188fX1.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = c4188fX1.e;
        }
        c4188fX1.a = i4;
        int i5 = c4188fX1.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = c4188fX1.f;
        }
        c4188fX1.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C8339v2 c8339v2;
        C7535s2 c7535s2;
        MenuItemC5295jf1 menuItemC5295jf1;
        KC2 kc2 = new KC2(super.onSaveInstanceState());
        HC2 hc2 = this.A0;
        if (hc2 != null && (menuItemC5295jf1 = hc2.P) != null) {
            kc2.Q = menuItemC5295jf1.a;
        }
        ActionMenuView actionMenuView = this.O;
        kc2.R = (actionMenuView == null || (c8339v2 = actionMenuView.j0) == null || (c7535s2 = c8339v2.f0) == null || !c7535s2.b()) ? false : true;
        return kc2;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.s0 = false;
        }
        if (!this.s0) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.s0 = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.s0 = false;
        }
        return true;
    }

    public final int p(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void q(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean r(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    public final void s() {
        boolean z;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = GC2.a(this);
            HC2 hc2 = this.A0;
            if (hc2 == null || hc2.P == null || onBackInvokedDispatcherA == null) {
                z = false;
            } else {
                Field field = EL2.a;
                if (isAttachedToWindow() && this.E0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z && this.D0 == null) {
                if (this.C0 == null) {
                    this.C0 = GC2.b(new RunnableC1963Sw1(this, 17));
                }
                GC2.c(onBackInvokedDispatcherA, this.C0);
                this.D0 = onBackInvokedDispatcherA;
                return;
            }
            if (z || (onBackInvokedDispatcher = this.D0) == null) {
                return;
            }
            GC2.d(onBackInvokedDispatcher, this.C0);
            this.D0 = null;
        }
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.E0 != z) {
            this.E0 = z;
            s();
        }
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(Va3.c(getContext(), i));
    }

    public void setCollapsible(boolean z) {
        this.B0 = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.m0) {
            this.m0 = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.l0) {
            this.l0 = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(Va3.c(getContext(), i));
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(Va3.c(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.R.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(JC2 jc2) {
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.O.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            if (i == 0) {
                this.a0 = getContext();
            } else {
                this.a0 = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMarginBottom(int i) {
        this.j0 = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.h0 = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.g0 = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.i0 = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        IC2 ic2 = new IC2(context, attributeSet);
        ic2.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, JN1.b);
        ic2.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        ic2.b = 0;
        return ic2;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C6365nf c6365nf = this.V;
        if (c6365nf != null) {
            c6365nf.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.V.setImageDrawable(drawable);
        } else {
            C6365nf c6365nf = this.V;
            if (c6365nf != null) {
                c6365nf.setImageDrawable(this.T);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.S == null) {
                this.S = new C6633of(getContext(), 0);
            }
            if (!m(this.S)) {
                b(this.S, true);
            }
        } else {
            C6633of c6633of = this.S;
            if (c6633of != null && m(c6633of)) {
                removeView(this.S);
                this.v0.remove(this.S);
            }
        }
        C6633of c6633of2 = this.S;
        if (c6633of2 != null) {
            c6633of2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.S == null) {
            this.S = new C6633of(getContext(), 0);
        }
        C6633of c6633of = this.S;
        if (c6633of != null) {
            c6633of.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        C6365nf c6365nf = this.R;
        if (c6365nf != null) {
            c6365nf.setContentDescription(charSequence);
            NC2.a(this.R, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!m(this.R)) {
                b(this.R, true);
            }
        } else {
            C6365nf c6365nf = this.R;
            if (c6365nf != null && m(c6365nf)) {
                removeView(this.R);
                this.v0.remove(this.R);
            }
        }
        C6365nf c6365nf2 = this.R;
        if (c6365nf2 != null) {
            c6365nf2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C0022Af c0022Af = this.Q;
            if (c0022Af != null && m(c0022Af)) {
                removeView(this.Q);
                this.v0.remove(this.Q);
            }
        } else {
            if (this.Q == null) {
                Context context = getContext();
                C0022Af c0022Af2 = new C0022Af(context, null);
                this.Q = c0022Af2;
                c0022Af2.setSingleLine();
                this.Q.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.d0;
                if (i != 0) {
                    this.Q.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.r0;
                if (colorStateList != null) {
                    this.Q.setTextColor(colorStateList);
                }
            }
            if (!m(this.Q)) {
                b(this.Q, true);
            }
        }
        C0022Af c0022Af3 = this.Q;
        if (c0022Af3 != null) {
            c0022Af3.setText(charSequence);
        }
        this.p0 = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.r0 = colorStateList;
        C0022Af c0022Af = this.Q;
        if (c0022Af != null) {
            c0022Af.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C0022Af c0022Af = this.P;
            if (c0022Af != null && m(c0022Af)) {
                removeView(this.P);
                this.v0.remove(this.P);
            }
        } else {
            if (this.P == null) {
                Context context = getContext();
                C0022Af c0022Af2 = new C0022Af(context, null);
                this.P = c0022Af2;
                c0022Af2.setSingleLine();
                this.P.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.c0;
                if (i != 0) {
                    this.P.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.q0;
                if (colorStateList != null) {
                    this.P.setTextColor(colorStateList);
                }
            }
            if (!m(this.P)) {
                b(this.P, true);
            }
        }
        C0022Af c0022Af3 = this.P;
        if (c0022Af3 != null) {
            c0022Af3.setText(charSequence);
        }
        this.o0 = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.q0 = colorStateList;
        C0022Af c0022Af = this.P;
        if (c0022Af != null) {
            c0022Af.setTextColor(colorStateList);
        }
    }
}
