package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.getmaya.android.R;

/* JADX INFO: renamed from: nf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6365nf extends ImageButton {
    public final C5561kf O;
    public final C0991Jn0 P;
    public boolean Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6365nf(Context context) {
        super(context, null, R.attr.toolbarNavigationButtonStyle);
        TB2.a(context);
        this.Q = false;
        AbstractC5707lB2.a(this, getContext());
        C5561kf c5561kf = new C5561kf(this);
        this.O = c5561kf;
        c5561kf.k(null, R.attr.toolbarNavigationButtonStyle);
        C0991Jn0 c0991Jn0 = new C0991Jn0(this);
        this.P = c0991Jn0;
        c0991Jn0.k(R.attr.toolbarNavigationButtonStyle);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C5561kf c5561kf = this.O;
        if (c5561kf != null) {
            c5561kf.i();
        }
        C0991Jn0 c0991Jn0 = this.P;
        if (c0991Jn0 != null) {
            c0991Jn0.c();
        }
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

    public ColorStateList getSupportImageTintList() {
        XQ xq;
        C0991Jn0 c0991Jn0 = this.P;
        if (c0991Jn0 == null || (xq = (XQ) c0991Jn0.R) == null) {
            return null;
        }
        return (ColorStateList) xq.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        XQ xq;
        C0991Jn0 c0991Jn0 = this.P;
        if (c0991Jn0 == null || (xq = (XQ) c0991Jn0.R) == null) {
            return null;
        }
        return (PorterDuff.Mode) xq.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return ((((ImageView) this.P.Q).getBackground() instanceof RippleDrawable) ^ true) && super.hasOverlappingRendering();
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

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0991Jn0 c0991Jn0 = this.P;
        if (c0991Jn0 != null) {
            c0991Jn0.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C0991Jn0 c0991Jn0 = this.P;
        if (c0991Jn0 != null && drawable != null && !this.Q) {
            c0991Jn0.P = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (c0991Jn0 != null) {
            c0991Jn0.c();
            if (this.Q) {
                return;
            }
            ImageView imageView = (ImageView) c0991Jn0.Q;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c0991Jn0.P);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.Q = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        C0991Jn0 c0991Jn0 = this.P;
        ImageView imageView = (ImageView) c0991Jn0.Q;
        if (i != 0) {
            Drawable drawableC = Va3.c(imageView.getContext(), i);
            if (drawableC != null) {
                AbstractC4596h30.a(drawableC);
            }
            imageView.setImageDrawable(drawableC);
        } else {
            imageView.setImageDrawable(null);
        }
        c0991Jn0.c();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0991Jn0 c0991Jn0 = this.P;
        if (c0991Jn0 != null) {
            c0991Jn0.c();
        }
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

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0991Jn0 c0991Jn0 = this.P;
        if (c0991Jn0 != null) {
            if (((XQ) c0991Jn0.R) == null) {
                c0991Jn0.R = new XQ();
            }
            XQ xq = (XQ) c0991Jn0.R;
            xq.c = colorStateList;
            xq.b = true;
            c0991Jn0.c();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0991Jn0 c0991Jn0 = this.P;
        if (c0991Jn0 != null) {
            if (((XQ) c0991Jn0.R) == null) {
                c0991Jn0.R = new XQ();
            }
            XQ xq = (XQ) c0991Jn0.R;
            xq.d = mode;
            xq.a = true;
            c0991Jn0.c();
        }
    }
}
