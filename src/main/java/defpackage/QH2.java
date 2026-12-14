package defpackage;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes.dex */
public final class QH2 implements Spannable {
    public boolean O = false;
    public Spannable P;

    public QH2(Spannable spannable) {
        this.P = spannable;
    }

    public final void a() {
        Spannable spannable = this.P;
        if (!this.O) {
            if ((Build.VERSION.SDK_INT < 28 ? new UF0(15) : new PH2(15)).s(spannable)) {
                this.P = new SpannableString(spannable);
            }
        }
        this.O = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.P.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.P.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.P.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.P.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.P.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.P.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        return this.P.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.P.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.P.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.P.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        a();
        this.P.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.P.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.P.toString();
    }
}
