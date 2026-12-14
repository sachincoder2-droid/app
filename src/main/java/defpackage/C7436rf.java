package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: rf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7436rf extends Cg3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ WeakReference c;
    public final /* synthetic */ C9044xf d;

    public C7436rf(C9044xf c9044xf, int i, int i2, WeakReference weakReference) {
        this.d = c9044xf;
        this.a = i;
        this.b = i2;
        this.c = weakReference;
    }

    @Override // defpackage.Cg3
    public final void e(int i) {
    }

    @Override // defpackage.Cg3
    public final void f(Typeface typeface) {
        int i;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.a) != -1) {
            typeface = AbstractC8776wf.a(typeface, i, (this.b & 2) != 0);
        }
        C9044xf c9044xf = this.d;
        if (c9044xf.m) {
            c9044xf.l = typeface;
            TextView textView = (TextView) this.c.get();
            if (textView != null) {
                Field field = EL2.a;
                if (textView.isAttachedToWindow()) {
                    textView.post(new RunnableC7704sf(textView, typeface, c9044xf.j, 0));
                } else {
                    textView.setTypeface(typeface, c9044xf.j);
                }
            }
        }
    }
}
