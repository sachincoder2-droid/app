package defpackage;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class J0 extends ClickableSpan {
    public final int a;
    public final C2979b1 b;
    public final int c;

    public J0(int i, C2979b1 c2979b1, int i2) {
        this.a = i;
        this.b = c2979b1;
        this.c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.a);
        this.b.a.performAction(this.c, bundle);
    }
}
