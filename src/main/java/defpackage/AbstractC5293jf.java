package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;

/* JADX INFO: renamed from: jf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5293jf extends AutoCompleteTextView {
    public static final int[] R = {R.attr.popupBackground};
    public final C5561kf O;
    public final C9044xf P;
    public final LW1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC5293jf(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.getmaya.android.R.attr.autoCompleteTextViewStyle);
        TB2.a(context);
        AbstractC5707lB2.a(this, getContext());
        C2231Vl1 c2231Vl1R = C2231Vl1.r(getContext(), attributeSet, R, com.getmaya.android.R.attr.autoCompleteTextViewStyle, 0);
        if (((TypedArray) c2231Vl1R.Q).hasValue(0)) {
            setDropDownBackgroundDrawable(c2231Vl1R.k(0));
        }
        c2231Vl1R.v();
        C5561kf c5561kf = new C5561kf(this);
        this.O = c5561kf;
        c5561kf.k(attributeSet, com.getmaya.android.R.attr.autoCompleteTextViewStyle);
        C9044xf c9044xf = new C9044xf(this);
        this.P = c9044xf;
        c9044xf.d(attributeSet, com.getmaya.android.R.attr.autoCompleteTextViewStyle);
        c9044xf.b();
        LW1 lw1 = new LW1(this);
        this.Q = lw1;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, JN1.g, com.getmaya.android.R.attr.autoCompleteTextViewStyle, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            lw1.L(z);
            KeyListener keyListener = getKeyListener();
            if (!(keyListener instanceof NumberKeyListener)) {
                boolean zIsFocusable = super.isFocusable();
                boolean zIsClickable = super.isClickable();
                boolean zIsLongClickable = super.isLongClickable();
                int inputType = super.getInputType();
                KeyListener keyListenerD = lw1.D(keyListener);
                if (keyListenerD == keyListener) {
                    return;
                }
                super.setKeyListener(keyListenerD);
                super.setRawInputType(inputType);
                super.setFocusable(zIsFocusable);
                super.setClickable(zIsClickable);
                super.setLongClickable(zIsLongClickable);
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C5561kf c5561kf = this.O;
        if (c5561kf != null) {
            c5561kf.i();
        }
        C9044xf c9044xf = this.P;
        if (c9044xf != null) {
            c9044xf.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        ActionMode.Callback customSelectionActionModeCallback = super.getCustomSelectionActionModeCallback();
        return customSelectionActionModeCallback instanceof ActionModeCallbackC4637hB2 ? ((ActionModeCallbackC4637hB2) customSelectionActionModeCallback).a : customSelectionActionModeCallback;
    }

    public ColorStateList getSupportBackgroundTintList() {
        XQ xq;
        C5561kf c5561kf = this.O;
        if (c5561kf == null || (xq = (XQ) c5561kf.e) == null) {
            return null;
        }
        return (ColorStateList) xq.c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        XQ xq;
        C5561kf c5561kf = this.O;
        if (c5561kf == null || (xq = (XQ) c5561kf.e) == null) {
            return null;
        }
        return (PorterDuff.Mode) xq.d;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        XQ xq = this.P.h;
        if (xq != null) {
            return (ColorStateList) xq.c;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        XQ xq = this.P.h;
        if (xq != null) {
            return (PorterDuff.Mode) xq.d;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        LS1 ls1 = (LS1) this.Q.P;
        if (inputConnectionOnCreateInputConnection == null) {
            ls1.getClass();
            return null;
        }
        RA0 ra0 = (RA0) ls1.O;
        ra0.getClass();
        if (!(inputConnectionOnCreateInputConnection instanceof C8891x50)) {
            inputConnectionOnCreateInputConnection = new C8891x50((EditText) ra0.P, inputConnectionOnCreateInputConnection, editorInfo);
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C5561kf c5561kf = this.O;
        if (c5561kf != null) {
            c5561kf.a = -1;
            c5561kf.n(null);
            c5561kf.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C5561kf c5561kf = this.O;
        if (c5561kf != null) {
            c5561kf.m(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C9044xf c9044xf = this.P;
        if (c9044xf != null) {
            c9044xf.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C9044xf c9044xf = this.P;
        if (c9044xf != null) {
            c9044xf.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        if (Build.VERSION.SDK_INT <= 27 && !(callback instanceof ActionModeCallbackC4637hB2) && callback != null) {
            callback = new ActionModeCallbackC4637hB2(callback, this);
        }
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(Va3.c(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.Q.L(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.Q.D(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C5561kf c5561kf = this.O;
        if (c5561kf != null) {
            c5561kf.o(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C5561kf c5561kf = this.O;
        if (c5561kf != null) {
            c5561kf.p(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C9044xf c9044xf = this.P;
        if (c9044xf.h == null) {
            c9044xf.h = new XQ();
        }
        XQ xq = c9044xf.h;
        xq.c = colorStateList;
        xq.b = colorStateList != null;
        c9044xf.b = xq;
        c9044xf.c = xq;
        c9044xf.d = xq;
        c9044xf.e = xq;
        c9044xf.f = xq;
        c9044xf.g = xq;
        c9044xf.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C9044xf c9044xf = this.P;
        if (c9044xf.h == null) {
            c9044xf.h = new XQ();
        }
        XQ xq = c9044xf.h;
        xq.d = mode;
        xq.a = mode != null;
        c9044xf.b = xq;
        c9044xf.c = xq;
        c9044xf.d = xq;
        c9044xf.e = xq;
        c9044xf.f = xq;
        c9044xf.g = xq;
        c9044xf.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C9044xf c9044xf = this.P;
        if (c9044xf != null) {
            c9044xf.e(context, i);
        }
    }
}
