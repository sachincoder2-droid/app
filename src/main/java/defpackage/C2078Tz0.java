package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;

/* JADX INFO: renamed from: Tz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2078Tz0 implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i6)) != layout.getLineCount() - 1) {
            return;
        }
        C9667zz2 c9667zz2 = JA2.a;
        if (layout.getEllipsisCount(lineForOffset) > 0) {
            float fD = AbstractC5833lf3.d(layout, lineForOffset, paint) + AbstractC5833lf3.c(layout, lineForOffset, paint);
            if (fD == 0.0f) {
                return;
            }
            canvas.translate(fD, 0.0f);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        return 0;
    }
}
