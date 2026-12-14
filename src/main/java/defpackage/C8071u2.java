package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.getmaya.android.R;

/* JADX INFO: renamed from: u2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8071u2 extends C6633of implements InterfaceC8607w2 {
    public final /* synthetic */ C8339v2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8071u2(C8339v2 c8339v2, Context context) {
        super(context, R.attr.actionOverflowButtonStyle);
        this.R = c8339v2;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        NC2.a(this, getContentDescription());
        setOnTouchListener(new ViewOnTouchListenerC7000q2(this, this));
    }

    @Override // defpackage.InterfaceC8607w2
    public final boolean b() {
        return false;
    }

    @Override // defpackage.InterfaceC8607w2
    public final boolean c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.R.k();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            AbstractC4328g30.f(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
