package defpackage;

import android.text.InputFilter;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class G50 extends AbstractC9167y63 {
    public final F50 b;

    public G50(TextView textView) {
        this.b = new F50(textView);
    }

    @Override // defpackage.AbstractC9167y63
    public final InputFilter[] c(InputFilter[] inputFilterArr) {
        return C6748p50.c() ^ true ? inputFilterArr : this.b.c(inputFilterArr);
    }

    @Override // defpackage.AbstractC9167y63
    public final void h(boolean z) {
        if (!C6748p50.c()) {
            return;
        }
        this.b.h(z);
    }

    @Override // defpackage.AbstractC9167y63
    public final void i(boolean z) {
        boolean z2 = !C6748p50.c();
        F50 f50 = this.b;
        if (z2) {
            f50.d = z;
        } else {
            f50.i(z);
        }
    }
}
