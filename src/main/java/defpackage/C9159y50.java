package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;

/* JADX INFO: renamed from: y50, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9159y50 implements InputFilter {
    public final TextView a;
    public C7667sX b;

    public C9159y50(TextView textView) {
        this.a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        TextView textView = this.a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int iB = C6748p50.a().b();
        if (iB != 0) {
            if (iB == 1) {
                if ((i4 == 0 && i3 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i != 0 || i2 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i, i2);
                }
                return C6748p50.a().g(0, charSequence.length(), 0, charSequence);
            }
            if (iB != 3) {
                return charSequence;
            }
        }
        C6748p50 c6748p50A = C6748p50.a();
        if (this.b == null) {
            this.b = new C7667sX(textView, this);
        }
        c6748p50A.h(this.b);
        return charSequence;
    }
}
