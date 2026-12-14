package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: Af, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0022Af extends TextView {
    public final C5561kf O;
    public final C9044xf P;
    public final RA0 Q;
    public C6097mf R;
    public boolean S;
    public C6666om0 T;
    public Future U;

    public C0022Af(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private C6097mf getEmojiTextViewHelper() {
        if (this.R == null) {
            this.R = new C6097mf(this);
        }
        return this.R;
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

    public final void f() {
        Future future = this.U;
        if (future == null) {
            return;
        }
        try {
            this.U = null;
            AbstractC9355yo2.m(future.get());
            if (Build.VERSION.SDK_INT >= 29) {
                throw null;
            }
            Za3.h(this);
            throw null;
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AbstractC7358rM2.a) {
            return super.getAutoSizeMaxTextSize();
        }
        C9044xf c9044xf = this.P;
        if (c9044xf != null) {
            return Math.round(c9044xf.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (AbstractC7358rM2.a) {
            return super.getAutoSizeMinTextSize();
        }
        C9044xf c9044xf = this.P;
        if (c9044xf != null) {
            return Math.round(c9044xf.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (AbstractC7358rM2.a) {
            return super.getAutoSizeStepGranularity();
        }
        C9044xf c9044xf = this.P;
        if (c9044xf != null) {
            return Math.round(c9044xf.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (AbstractC7358rM2.a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C9044xf c9044xf = this.P;
        return c9044xf != null ? c9044xf.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (AbstractC7358rM2.a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C9044xf c9044xf = this.P;
        if (c9044xf != null) {
            return c9044xf.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        ActionMode.Callback customSelectionActionModeCallback = super.getCustomSelectionActionModeCallback();
        return customSelectionActionModeCallback instanceof ActionModeCallbackC4637hB2 ? ((ActionModeCallbackC4637hB2) customSelectionActionModeCallback).a : customSelectionActionModeCallback;
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public InterfaceC9312yf getSuperCaller() {
        if (this.T == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                this.T = new C9580zf(this);
            } else {
                this.T = new C6666om0(this, 6);
            }
        }
        return this.T;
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

    @Override // android.widget.TextView
    public CharSequence getText() {
        f();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        RA0 ra0;
        if (Build.VERSION.SDK_INT >= 28 || (ra0 = this.Q) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) ra0.Q;
        return textClassifier == null ? AbstractC7169qf.a((TextView) ra0.P) : textClassifier;
    }

    public UJ1 getTextMetricsParamsCompat() {
        return Za3.h(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.P.getClass();
        if (Build.VERSION.SDK_INT < 30 && inputConnectionOnCreateInputConnection != null) {
            X53.c(editorInfo, getText());
        }
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C9044xf c9044xf = this.P;
        if (c9044xf == null || AbstractC7358rM2.a) {
            return;
        }
        c9044xf.i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        f();
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C9044xf c9044xf = this.P;
        if (c9044xf == null || AbstractC7358rM2.a) {
            return;
        }
        C0750Hf c0750Hf = c9044xf.i;
        if (c0750Hf.a != 0) {
            c0750Hf.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        ((AbstractC9167y63) getEmojiTextViewHelper().b.P).h(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (AbstractC7358rM2.a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        C9044xf c9044xf = this.P;
        if (c9044xf != null) {
            C0750Hf c0750Hf = c9044xf.i;
            DisplayMetrics displayMetrics = c0750Hf.j.getResources().getDisplayMetrics();
            c0750Hf.i(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (c0750Hf.g()) {
                c0750Hf.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (AbstractC7358rM2.a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        C9044xf c9044xf = this.P;
        if (c9044xf != null) {
            C0750Hf c0750Hf = c9044xf.i;
            c0750Hf.getClass();
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c0750Hf.j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArrCopyOf[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                c0750Hf.f = C0750Hf.b(iArrCopyOf);
                if (!c0750Hf.h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                c0750Hf.g = false;
            }
            if (c0750Hf.g()) {
                c0750Hf.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (AbstractC7358rM2.a) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        C9044xf c9044xf = this.P;
        if (c9044xf != null) {
            C0750Hf c0750Hf = c9044xf.i;
            if (i == 0) {
                c0750Hf.a = 0;
                c0750Hf.d = -1.0f;
                c0750Hf.e = -1.0f;
                c0750Hf.c = -1.0f;
                c0750Hf.f = new int[0];
                c0750Hf.b = false;
                return;
            }
            if (i != 1) {
                c0750Hf.getClass();
                throw new IllegalArgumentException(AbstractC6494o8.j("Unknown auto-size text type: ", i));
            }
            DisplayMetrics displayMetrics = c0750Hf.j.getResources().getDisplayMetrics();
            c0750Hf.i(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c0750Hf.g()) {
                c0750Hf.a();
            }
        }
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
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C9044xf c9044xf = this.P;
        if (c9044xf != null) {
            c9044xf.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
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

    public void setEmojiCompatEnabled(boolean z) {
        ((AbstractC9167y63) getEmojiTextViewHelper().b.P).i(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((AbstractC9167y63) getEmojiTextViewHelper().b.P).c(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().u(i);
        } else {
            Za3.i(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().n(i);
        } else {
            Za3.j(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        int fontMetricsInt = getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    public void setPrecomputedText(VJ1 vj1) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        Za3.h(this);
        throw null;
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

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        RA0 ra0;
        if (Build.VERSION.SDK_INT >= 28 || (ra0 = this.Q) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            ra0.Q = textClassifier;
        }
    }

    public void setTextFuture(Future<VJ1> future) {
        this.U = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(UJ1 uj1) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = uj1.b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(uj1.a);
        AbstractC3833eB2.e(this, uj1.c);
        AbstractC3833eB2.h(this, uj1.d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = AbstractC7358rM2.a;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        C9044xf c9044xf = this.P;
        if (c9044xf == null || z) {
            return;
        }
        C0750Hf c0750Hf = c9044xf.i;
        if (c0750Hf.a != 0) {
            return;
        }
        c0750Hf.f(f, i);
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i) {
        Typeface typefaceCreate;
        if (this.S) {
            return;
        }
        if (typeface == null || i <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            AbstractC7158qc3 abstractC7158qc3 = AbstractC3051bG2.a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i);
        }
        this.S = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.S = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0022Af(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TB2.a(context);
        this.S = false;
        this.T = null;
        AbstractC5707lB2.a(this, getContext());
        C5561kf c5561kf = new C5561kf(this);
        this.O = c5561kf;
        c5561kf.k(attributeSet, i);
        C9044xf c9044xf = new C9044xf(this);
        this.P = c9044xf;
        c9044xf.d(attributeSet, i);
        c9044xf.b();
        RA0 ra0 = new RA0(2, false);
        ra0.P = this;
        this.Q = ra0;
        C6097mf emojiTextViewHelper = getEmojiTextViewHelper();
        TypedArray typedArrayObtainStyledAttributes = emojiTextViewHelper.a.getContext().obtainStyledAttributes(attributeSet, JN1.g, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            ((AbstractC9167y63) emojiTextViewHelper.b.P).i(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? Va3.c(context, i) : null, i2 != 0 ? Va3.c(context, i2) : null, i3 != 0 ? Va3.c(context, i3) : null, i4 != 0 ? Va3.c(context, i4) : null);
        C9044xf c9044xf = this.P;
        if (c9044xf != null) {
            c9044xf.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? Va3.c(context, i) : null, i2 != 0 ? Va3.c(context, i2) : null, i3 != 0 ? Va3.c(context, i3) : null, i4 != 0 ? Va3.c(context, i4) : null);
        C9044xf c9044xf = this.P;
        if (c9044xf != null) {
            c9044xf.b();
        }
    }
}
