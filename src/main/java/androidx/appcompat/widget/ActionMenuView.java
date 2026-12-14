package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.google.crypto.tink.shaded.protobuf.Reader;
import defpackage.AbstractC7358rM2;
import defpackage.C1799Rh1;
import defpackage.C7535s2;
import defpackage.C8071u2;
import defpackage.C8339v2;
import defpackage.C8875x2;
import defpackage.FN0;
import defpackage.GN0;
import defpackage.InterfaceC3422cf1;
import defpackage.InterfaceC3690df1;
import defpackage.InterfaceC8607w2;
import defpackage.InterfaceC9046xf1;
import defpackage.InterfaceC9143y2;
import defpackage.LS1;
import defpackage.MenuC3957ef1;
import defpackage.MenuItemC5295jf1;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends GN0 implements InterfaceC3690df1 {
    public MenuC3957ef1 g0;
    public Context h0;
    public int i0;
    public C8339v2 j0;
    public InterfaceC9046xf1 k0;
    public InterfaceC3422cf1 l0;
    public boolean m0;
    public int n0;
    public final int o0;
    public final int p0;
    public InterfaceC9143y2 q0;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.o0 = (int) (56.0f * f);
        this.p0 = (int) (f * 4.0f);
        this.h0 = context;
        this.i0 = 0;
    }

    public static C8875x2 h() {
        C8875x2 c8875x2 = new C8875x2(-2, -2);
        c8875x2.a = false;
        ((LinearLayout.LayoutParams) c8875x2).gravity = 16;
        return c8875x2;
    }

    public static C8875x2 i(ViewGroup.LayoutParams layoutParams) {
        C8875x2 c8875x2;
        if (layoutParams == null) {
            return h();
        }
        if (layoutParams instanceof C8875x2) {
            C8875x2 c8875x3 = (C8875x2) layoutParams;
            c8875x2 = new C8875x2(c8875x3);
            c8875x2.a = c8875x3.a;
        } else {
            c8875x2 = new C8875x2(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c8875x2).gravity <= 0) {
            ((LinearLayout.LayoutParams) c8875x2).gravity = 16;
        }
        return c8875x2;
    }

    @Override // defpackage.InterfaceC3690df1
    public final boolean a(MenuItemC5295jf1 menuItemC5295jf1) {
        return this.g0.p(menuItemC5295jf1, null, 0);
    }

    @Override // defpackage.GN0, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C8875x2;
    }

    @Override // defpackage.GN0
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ FN0 generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // defpackage.GN0
    /* JADX INFO: renamed from: e */
    public final FN0 generateLayoutParams(AttributeSet attributeSet) {
        return new C8875x2(getContext(), attributeSet);
    }

    @Override // defpackage.GN0
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ FN0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    @Override // defpackage.GN0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // defpackage.GN0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public Menu getMenu() {
        if (this.g0 == null) {
            Context context = getContext();
            MenuC3957ef1 menuC3957ef1 = new MenuC3957ef1(context);
            this.g0 = menuC3957ef1;
            menuC3957ef1.e = new LS1(this);
            C8339v2 c8339v2 = new C8339v2(context);
            this.j0 = c8339v2;
            c8339v2.Y = true;
            c8339v2.Z = true;
            InterfaceC9046xf1 c1799Rh1 = this.k0;
            if (c1799Rh1 == null) {
                c1799Rh1 = new C1799Rh1(18);
            }
            c8339v2.S = c1799Rh1;
            this.g0.b(c8339v2, this.h0);
            C8339v2 c8339v3 = this.j0;
            c8339v3.U = this;
            this.g0 = c8339v3.Q;
        }
        return this.g0;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C8339v2 c8339v2 = this.j0;
        C8071u2 c8071u2 = c8339v2.V;
        if (c8071u2 != null) {
            return c8071u2.getDrawable();
        }
        if (c8339v2.X) {
            return c8339v2.W;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.i0;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final boolean j(int i) {
        boolean zB = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof InterfaceC8607w2)) {
            zB = ((InterfaceC8607w2) childAt).b();
        }
        return (i <= 0 || !(childAt2 instanceof InterfaceC8607w2)) ? zB : zB | ((InterfaceC8607w2) childAt2).c();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C8339v2 c8339v2 = this.j0;
        if (c8339v2 != null) {
            c8339v2.e();
            C7535s2 c7535s2 = this.j0.f0;
            if (c7535s2 == null || !c7535s2.b()) {
                return;
            }
            this.j0.f();
            this.j0.k();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C8339v2 c8339v2 = this.j0;
        if (c8339v2 != null) {
            c8339v2.f();
            C7535s2 c7535s2 = c8339v2.g0;
            if (c7535s2 == null || !c7535s2.b()) {
                return;
            }
            c7535s2.j.dismiss();
        }
    }

    @Override // defpackage.GN0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.m0) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean zA = AbstractC7358rM2.a(this);
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                C8875x2 c8875x2 = (C8875x2) childAt.getLayoutParams();
                if (c8875x2.a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (j(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c8875x2).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c8875x2).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c8875x2).leftMargin) + ((LinearLayout.LayoutParams) c8875x2).rightMargin;
                    j(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (zA) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                C8875x2 c8875x3 = (C8875x2) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c8875x3.a) {
                    int i15 = width2 - ((LinearLayout.LayoutParams) c8875x3).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c8875x3).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            C8875x2 c8875x4 = (C8875x2) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c8875x4.a) {
                int i18 = paddingLeft2 + ((LinearLayout.LayoutParams) c8875x4).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) c8875x4).rightMargin + iMax + i18;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v26 */
    @Override // defpackage.GN0, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        ?? r1;
        int i7;
        MenuC3957ef1 menuC3957ef1;
        boolean z2 = this.m0;
        boolean z3 = View.MeasureSpec.getMode(i) == 1073741824;
        this.m0 = z3;
        if (z2 != z3) {
            this.n0 = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.m0 && (menuC3957ef1 = this.g0) != null && size != this.n0) {
            this.n0 = size;
            menuC3957ef1.o(true);
        }
        int childCount = getChildCount();
        if (!this.m0 || childCount <= 0) {
            for (int i8 = 0; i8 < childCount; i8++) {
                C8875x2 c8875x2 = (C8875x2) getChildAt(i8).getLayoutParams();
                ((LinearLayout.LayoutParams) c8875x2).rightMargin = 0;
                ((LinearLayout.LayoutParams) c8875x2).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i9 = size2 - paddingRight;
        int i10 = this.o0;
        int i11 = i9 / i10;
        int i12 = i9 % i10;
        if (i11 == 0) {
            setMeasuredDimension(i9, 0);
            return;
        }
        int i13 = (i12 / i11) + i10;
        int childCount2 = getChildCount();
        int i14 = 0;
        int iMax = 0;
        int i15 = 0;
        boolean z4 = false;
        int i16 = 0;
        int iMax2 = 0;
        long j = 0;
        while (true) {
            i3 = this.p0;
            if (i15 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i15);
            int i17 = size3;
            if (childAt.getVisibility() != 8) {
                boolean z5 = childAt instanceof ActionMenuItemView;
                int i18 = i14 + 1;
                if (z5) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                C8875x2 c8875x3 = (C8875x2) childAt.getLayoutParams();
                c8875x3.f = false;
                c8875x3.c = 0;
                c8875x3.b = 0;
                c8875x3.d = false;
                ((LinearLayout.LayoutParams) c8875x3).leftMargin = 0;
                ((LinearLayout.LayoutParams) c8875x3).rightMargin = 0;
                c8875x3.e = z5 && (TextUtils.isEmpty(((ActionMenuItemView) childAt).getText()) ^ true);
                int i19 = c8875x3.a ? 1 : i11;
                C8875x2 c8875x4 = (C8875x2) childAt.getLayoutParams();
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z5 ? (ActionMenuItemView) childAt : null;
                boolean z6 = actionMenuItemView != null && (TextUtils.isEmpty(actionMenuItemView.getText()) ^ true);
                if (i19 <= 0 || (z6 && i19 < 2)) {
                    i7 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i19 * i13, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i7 = measuredWidth / i13;
                    if (measuredWidth % i13 != 0) {
                        i7++;
                    }
                    if (z6 && i7 < 2) {
                        i7 = 2;
                    }
                }
                c8875x4.d = !c8875x4.a && z6;
                c8875x4.b = i7;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i7 * i13, 1073741824), iMakeMeasureSpec);
                iMax = Math.max(iMax, i7);
                if (c8875x3.d) {
                    i16++;
                }
                if (c8875x3.a) {
                    z4 = true;
                }
                i11 -= i7;
                iMax2 = Math.max(iMax2, childAt.getMeasuredHeight());
                if (i7 == 1) {
                    j |= (long) (1 << i15);
                }
                i14 = i18;
            }
            i15++;
            size3 = i17;
            paddingBottom = paddingBottom;
            i9 = i9;
        }
        int i20 = i9;
        int i21 = size3;
        int i22 = iMax2;
        boolean z7 = z4 && i14 == 2;
        boolean z8 = false;
        while (true) {
            if (i16 <= 0 || i11 <= 0) {
                i4 = i22;
                z = z8;
                break;
            }
            int i23 = Reader.READ_DONE;
            int i24 = 0;
            int i25 = 0;
            long j2 = 0;
            while (i25 < childCount2) {
                int i26 = i22;
                C8875x2 c8875x5 = (C8875x2) getChildAt(i25).getLayoutParams();
                boolean z9 = z8;
                if (c8875x5.d) {
                    int i27 = c8875x5.b;
                    if (i27 < i23) {
                        j2 = 1 << i25;
                        i23 = i27;
                        i24 = 1;
                    } else if (i27 == i23) {
                        i24++;
                        j2 |= 1 << i25;
                    }
                }
                i25++;
                z8 = z9;
                i22 = i26;
            }
            i4 = i22;
            z = z8;
            j |= j2;
            if (i24 > i11) {
                break;
            }
            int i28 = i23 + 1;
            int i29 = 0;
            while (i29 < childCount2) {
                View childAt2 = getChildAt(i29);
                C8875x2 c8875x6 = (C8875x2) childAt2.getLayoutParams();
                int i30 = mode;
                int i31 = childMeasureSpec;
                int i32 = childCount2;
                long j3 = 1 << i29;
                if ((j2 & j3) != 0) {
                    if (z7 && c8875x6.e) {
                        r1 = 1;
                        r1 = 1;
                        if (i11 == 1) {
                            childAt2.setPadding(i3 + i13, 0, i3, 0);
                        }
                    } else {
                        r1 = 1;
                    }
                    c8875x6.b += r1;
                    c8875x6.f = r1;
                    i11--;
                } else if (c8875x6.b == i28) {
                    j |= j3;
                }
                i29++;
                childMeasureSpec = i31;
                mode = i30;
                childCount2 = i32;
            }
            i22 = i4;
            z8 = true;
        }
        int i33 = childMeasureSpec;
        int i34 = childCount2;
        boolean z10 = !z4 && i14 == 1;
        if (i11 <= 0 || j == 0 || (i11 >= i14 - 1 && !z10 && iMax <= 1)) {
            i5 = i34;
        } else {
            float fBitCount = Long.bitCount(j);
            if (!z10) {
                if ((j & 1) != 0 && !((C8875x2) getChildAt(0).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
                int i35 = i34 - 1;
                if ((j & ((long) (1 << i35))) != 0 && !((C8875x2) getChildAt(i35).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
            }
            int i36 = fBitCount > 0.0f ? (int) ((i11 * i13) / fBitCount) : 0;
            i5 = i34;
            for (int i37 = 0; i37 < i5; i37++) {
                if ((j & ((long) (1 << i37))) != 0) {
                    View childAt3 = getChildAt(i37);
                    C8875x2 c8875x7 = (C8875x2) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c8875x7.c = i36;
                        c8875x7.f = true;
                        if (i37 == 0 && !c8875x7.e) {
                            ((LinearLayout.LayoutParams) c8875x7).leftMargin = (-i36) / 2;
                        }
                        z = true;
                    } else if (c8875x7.a) {
                        c8875x7.c = i36;
                        c8875x7.f = true;
                        ((LinearLayout.LayoutParams) c8875x7).rightMargin = (-i36) / 2;
                        z = true;
                    } else {
                        if (i37 != 0) {
                            ((LinearLayout.LayoutParams) c8875x7).leftMargin = i36 / 2;
                        }
                        if (i37 != i5 - 1) {
                            ((LinearLayout.LayoutParams) c8875x7).rightMargin = i36 / 2;
                        }
                    }
                }
            }
        }
        if (z) {
            int i38 = 0;
            while (i38 < i5) {
                View childAt4 = getChildAt(i38);
                C8875x2 c8875x8 = (C8875x2) childAt4.getLayoutParams();
                if (c8875x8.f) {
                    i6 = i33;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c8875x8.b * i13) + c8875x8.c, 1073741824), i6);
                } else {
                    i6 = i33;
                }
                i38++;
                i33 = i6;
            }
        }
        setMeasuredDimension(i20, mode != 1073741824 ? i4 : i21);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.j0.d0 = z;
    }

    public void setOnMenuItemClickListener(InterfaceC9143y2 interfaceC9143y2) {
        this.q0 = interfaceC9143y2;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C8339v2 c8339v2 = this.j0;
        C8071u2 c8071u2 = c8339v2.V;
        if (c8071u2 != null) {
            c8071u2.setImageDrawable(drawable);
        } else {
            c8339v2.X = true;
            c8339v2.W = drawable;
        }
    }

    public void setOverflowReserved(boolean z) {
    }

    public void setPopupTheme(int i) {
        if (this.i0 != i) {
            this.i0 = i;
            if (i == 0) {
                this.h0 = getContext();
            } else {
                this.h0 = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(C8339v2 c8339v2) {
        this.j0 = c8339v2;
        c8339v2.U = this;
        this.g0 = c8339v2.Q;
    }

    @Override // defpackage.GN0, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C8875x2(getContext(), attributeSet);
    }
}
