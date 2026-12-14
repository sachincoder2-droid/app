package defpackage;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: renamed from: e30, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3792e30 extends CharacterStyle implements UpdateAppearance {
    public final AbstractC3525d30 a;

    public C3792e30(AbstractC3525d30 abstractC3525d30) {
        this.a = abstractC3525d30;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Paint.Join join;
        Paint.Cap cap;
        if (textPaint != null) {
            C6892pd0 c6892pd0 = C6892pd0.a;
            AbstractC3525d30 abstractC3525d30 = this.a;
            if (AbstractC2894ag3.b(abstractC3525d30, c6892pd0)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (abstractC3525d30 instanceof C8279un2) {
                textPaint.setStyle(Paint.Style.STROKE);
                textPaint.setStrokeWidth(((C8279un2) abstractC3525d30).a);
                textPaint.setStrokeMiter(((C8279un2) abstractC3525d30).b);
                int i = ((C8279un2) abstractC3525d30).d;
                if (AbstractC7827t63.c(i, 0)) {
                    join = Paint.Join.MITER;
                } else if (AbstractC7827t63.c(i, 1)) {
                    join = Paint.Join.ROUND;
                } else {
                    join = AbstractC7827t63.c(i, 2) ? Paint.Join.BEVEL : Paint.Join.MITER;
                }
                textPaint.setStrokeJoin(join);
                int i2 = ((C8279un2) abstractC3525d30).c;
                if (AbstractC7291r63.a(i2, 0)) {
                    cap = Paint.Cap.BUTT;
                } else if (AbstractC7291r63.a(i2, 1)) {
                    cap = Paint.Cap.ROUND;
                } else {
                    cap = AbstractC7291r63.a(i2, 2) ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
                }
                textPaint.setStrokeCap(cap);
                C1565Pb c1565Pb = ((C8279un2) abstractC3525d30).e;
                textPaint.setPathEffect(c1565Pb != null ? c1565Pb.a : null);
            }
        }
    }
}
