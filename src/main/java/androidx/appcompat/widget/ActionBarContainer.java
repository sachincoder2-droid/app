package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.getmaya.android.R;
import defpackage.AbstractC9409z12;
import defpackage.C5660l2;
import defpackage.EL2;
import defpackage.JN1;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {
    public boolean O;
    public View P;
    public View Q;
    public Drawable R;
    public Drawable S;
    public Drawable T;
    public final boolean U;
    public boolean V;
    public final int W;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C5660l2 c5660l2 = new C5660l2(this);
        Field field = EL2.a;
        setBackground(c5660l2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, JN1.a);
        boolean z = false;
        this.R = typedArrayObtainStyledAttributes.getDrawable(0);
        this.S = typedArrayObtainStyledAttributes.getDrawable(2);
        this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.U = true;
            this.T = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.U ? !(this.R != null || this.S != null) : this.T == null) {
            z = true;
        }
        setWillNotDraw(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.R;
        if (drawable != null && drawable.isStateful()) {
            this.R.setState(getDrawableState());
        }
        Drawable drawable2 = this.S;
        if (drawable2 != null && drawable2.isStateful()) {
            this.S.setState(getDrawableState());
        }
        Drawable drawable3 = this.T;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.T.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.S;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.T;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.P = findViewById(R.id.action_bar);
        this.Q = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.O || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (this.U) {
            Drawable drawable = this.T;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.R == null) {
                z2 = false;
            } else if (this.P.getVisibility() == 0) {
                this.R.setBounds(this.P.getLeft(), this.P.getTop(), this.P.getRight(), this.P.getBottom());
            } else {
                View view = this.Q;
                if (view == null || view.getVisibility() != 0) {
                    this.R.setBounds(0, 0, 0, 0);
                } else {
                    this.R.setBounds(this.Q.getLeft(), this.Q.getTop(), this.Q.getRight(), this.Q.getBottom());
                }
            }
            this.V = false;
        }
        if (z2) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.P == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i3 = this.W) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.P == null) {
            return;
        }
        View.MeasureSpec.getMode(i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.R;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.R);
        }
        this.R = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.P;
            if (view != null) {
                this.R.setBounds(view.getLeft(), this.P.getTop(), this.P.getRight(), this.P.getBottom());
            }
        }
        boolean z = false;
        if (!this.U ? !(this.R != null || this.S != null) : this.T == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.T;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.T);
        }
        this.T = drawable;
        boolean z = this.U;
        boolean z2 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z && (drawable2 = this.T) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z ? !(this.R != null || this.S != null) : this.T == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.S;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.S);
        }
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.V && this.S != null) {
                throw null;
            }
        }
        boolean z = false;
        if (!this.U ? !(this.R != null || this.S != null) : this.T == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(AbstractC9409z12 abstractC9409z12) {
    }

    public void setTransitioning(boolean z) {
        this.O = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.S;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.T;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.R;
        boolean z = this.U;
        return (drawable == drawable2 && !z) || (drawable == this.S && this.V) || ((drawable == this.T && z) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }
}
