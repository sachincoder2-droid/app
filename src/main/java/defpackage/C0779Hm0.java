package defpackage;

import android.text.TextPaint;

/* JADX INFO: renamed from: Hm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0779Hm0 extends Xa3 {
    public final CharSequence O;
    public final TextPaint P;

    public C0779Hm0(CharSequence charSequence, TextPaint textPaint) {
        this.O = charSequence;
        this.P = textPaint;
    }

    @Override // defpackage.Xa3
    public final int o(int i) {
        CharSequence charSequence = this.O;
        return this.P.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
    }

    @Override // defpackage.Xa3
    public final int q(int i) {
        CharSequence charSequence = this.O;
        return this.P.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
    }
}
