package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ZU2 extends WindowInsetsAnimation$Callback {
    public final ZA0 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public ZU2(ZA0 za0) {
        super(za0.P);
        this.d = new HashMap();
        this.a = za0;
    }

    public final C3378cV2 a(WindowInsetsAnimation windowInsetsAnimation) {
        C3378cV2 c3378cV2 = (C3378cV2) this.d.get(windowInsetsAnimation);
        if (c3378cV2 == null) {
            c3378cV2 = new C3378cV2(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                c3378cV2.a = new C2843aV2(windowInsetsAnimation);
            }
            this.d.put(windowInsetsAnimation, c3378cV2);
        }
        return c3378cV2;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.b(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        ZA0 za0 = this.a;
        a(windowInsetsAnimation);
        za0.R = true;
        za0.S = true;
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationL = AbstractC3490cv1.l(list.get(size));
            C3378cV2 c3378cV2A = a(windowInsetsAnimationL);
            c3378cV2A.a.c(windowInsetsAnimationL.getFraction());
            this.c.add(c3378cV2A);
        }
        ZA0 za0 = this.a;
        C7127qV2 c7127qV2C = C7127qV2.c(null, windowInsets);
        C7930tV2 c7930tV2 = za0.Q;
        C7930tV2.a(c7930tV2, c7127qV2C);
        if (c7930tV2.s) {
            c7127qV2C = C7127qV2.b;
        }
        return c7127qV2C.b();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        ZA0 za0 = this.a;
        a(windowInsetsAnimation);
        YA0 ya0C = YA0.c(bounds.getLowerBound());
        YA0 ya0C2 = YA0.c(bounds.getUpperBound());
        za0.R = false;
        AbstractC3490cv1.q();
        return AbstractC3490cv1.j(ya0C.d(), ya0C2.d());
    }
}
