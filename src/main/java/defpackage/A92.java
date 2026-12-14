package defpackage;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: loaded from: classes.dex */
public final class A92 extends CharacterStyle implements UpdateAppearance {
    public final AbstractC9449z92 a;
    public final float b;
    public final C9126xy1 c = T03.h(new C2088Ub2(9205357640488583168L), H53.Y);
    public final RY d = T03.d(new C4956iO1(this, 10));

    public A92(AbstractC9449z92 abstractC9449z92, float f) {
        this.a = abstractC9449z92;
        this.b = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        AbstractC9291ya3.e(textPaint, this.b);
        textPaint.setShader((Shader) this.d.getValue());
    }
}
