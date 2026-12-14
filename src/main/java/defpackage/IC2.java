package defpackage;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class IC2 extends ViewGroup.MarginLayoutParams {
    public int a;
    public int b;

    public IC2(IC2 ic2) {
        super((ViewGroup.MarginLayoutParams) ic2);
        this.a = 0;
        this.a = ic2.a;
    }

    public IC2(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.a = 0;
    }
}
