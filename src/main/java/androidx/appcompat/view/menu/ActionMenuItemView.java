package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import defpackage.AbstractC7267r2;
import defpackage.C0022Af;
import defpackage.InterfaceC0128Bf1;
import defpackage.InterfaceC3690df1;
import defpackage.InterfaceC8607w2;
import defpackage.JN1;
import defpackage.MenuC3957ef1;
import defpackage.MenuItemC5295jf1;
import defpackage.NC2;
import defpackage.ViewOnTouchListenerC7000q2;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends C0022Af implements InterfaceC0128Bf1, View.OnClickListener, InterfaceC8607w2 {
    public MenuItemC5295jf1 V;
    public CharSequence W;
    public Drawable a0;
    public InterfaceC3690df1 b0;
    public ViewOnTouchListenerC7000q2 c0;
    public AbstractC7267r2 d0;
    public boolean e0;
    public boolean f0;
    public final int g0;
    public int h0;
    public final int i0;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.e0 = g();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, JN1.c, 0, 0);
        this.g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.i0 = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.h0 = -1;
        setSaveEnabled(false);
    }

    @Override // defpackage.InterfaceC0128Bf1
    public final void a(MenuItemC5295jf1 menuItemC5295jf1) {
        this.V = menuItemC5295jf1;
        setIcon(menuItemC5295jf1.getIcon());
        setTitle(menuItemC5295jf1.getTitleCondensed());
        setId(menuItemC5295jf1.a);
        setVisibility(menuItemC5295jf1.isVisible() ? 0 : 8);
        setEnabled(menuItemC5295jf1.isEnabled());
        if (menuItemC5295jf1.hasSubMenu() && this.c0 == null) {
            this.c0 = new ViewOnTouchListenerC7000q2(this);
        }
    }

    @Override // defpackage.InterfaceC8607w2
    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // defpackage.InterfaceC8607w2
    public final boolean c() {
        return (TextUtils.isEmpty(getText()) ^ true) && this.V.getIcon() == null;
    }

    public final boolean g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // defpackage.InterfaceC0128Bf1
    public MenuItemC5295jf1 getItemData() {
        return this.V;
    }

    public final void h() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.W);
        if (this.a0 != null && ((this.V.y & 4) != 4 || (!this.e0 && !this.f0))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.W : null);
        CharSequence charSequence = this.V.q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.V.e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.V.r;
        if (TextUtils.isEmpty(charSequence2)) {
            NC2.a(this, z3 ? null : this.V.e);
        } else {
            NC2.a(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC3690df1 interfaceC3690df1 = this.b0;
        if (interfaceC3690df1 != null) {
            interfaceC3690df1.a(this.V);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.e0 = g();
        h();
    }

    @Override // defpackage.C0022Af, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean z = !TextUtils.isEmpty(getText());
        if (z && (i3 = this.h0) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.g0;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (z || this.a0 == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.a0.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewOnTouchListenerC7000q2 viewOnTouchListenerC7000q2;
        if (this.V.hasSubMenu() && (viewOnTouchListenerC7000q2 = this.c0) != null && viewOnTouchListenerC7000q2.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.f0 != z) {
            this.f0 = z;
            MenuItemC5295jf1 menuItemC5295jf1 = this.V;
            if (menuItemC5295jf1 != null) {
                MenuC3957ef1 menuC3957ef1 = menuItemC5295jf1.n;
                menuC3957ef1.k = true;
                menuC3957ef1.o(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.a0 = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.i0;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        h();
    }

    public void setItemInvoker(InterfaceC3690df1 interfaceC3690df1) {
        this.b0 = interfaceC3690df1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.h0 = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(AbstractC7267r2 abstractC7267r2) {
        this.d0 = abstractC7267r2;
    }

    public void setTitle(CharSequence charSequence) {
        this.W = charSequence;
        h();
    }
}
