package defpackage;

import android.os.Build;
import android.view.View;
import com.getmaya.android.R;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: tV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7930tV2 {
    public static final WeakHashMap v = new WeakHashMap();
    public final C2193Vc a = UF0.l(4, "captionBar");
    public final C2193Vc b;
    public final C2193Vc c;
    public final C2193Vc d;
    public final C2193Vc e;
    public final C2193Vc f;
    public final C2193Vc g;
    public final C2193Vc h;
    public final C2193Vc i;
    public final SJ2 j;
    public final TG2 k;
    public final SJ2 l;
    public final SJ2 m;
    public final SJ2 n;
    public final SJ2 o;
    public final SJ2 p;
    public final SJ2 q;
    public final SJ2 r;
    public final boolean s;
    public int t;
    public final ZA0 u;

    public C7930tV2(View view) {
        C2193Vc c2193VcL = UF0.l(128, "displayCutout");
        this.b = c2193VcL;
        C2193Vc c2193VcL2 = UF0.l(8, "ime");
        this.c = c2193VcL2;
        C2193Vc c2193VcL3 = UF0.l(32, "mandatorySystemGestures");
        this.d = c2193VcL3;
        this.e = UF0.l(2, "navigationBars");
        this.f = UF0.l(1, "statusBars");
        C2193Vc c2193VcL4 = UF0.l(7, "systemBars");
        this.g = c2193VcL4;
        C2193Vc c2193VcL5 = UF0.l(16, "systemGestures");
        this.h = c2193VcL5;
        C2193Vc c2193VcL6 = UF0.l(64, "tappableElement");
        this.i = c2193VcL6;
        SJ2 sj2 = new SJ2(new C3564dB0(0, 0, 0, 0), "waterfall");
        this.j = sj2;
        this.k = new TG2(new TG2(c2193VcL4, c2193VcL2), c2193VcL);
        new TG2(new TG2(new TG2(c2193VcL6, c2193VcL3), c2193VcL5), sj2);
        this.l = UF0.m(4, "captionBarIgnoringVisibility");
        this.m = UF0.m(2, "navigationBarsIgnoringVisibility");
        this.n = UF0.m(1, "statusBarsIgnoringVisibility");
        this.o = UF0.m(7, "systemBarsIgnoringVisibility");
        this.p = UF0.m(64, "tappableElementIgnoringVisibility");
        this.q = UF0.m(8, "imeAnimationTarget");
        this.r = UF0.m(8, "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.s = bool != null ? bool.booleanValue() : true;
        this.u = new ZA0(this);
    }

    public static void a(C7930tV2 c7930tV2, C7127qV2 c7127qV2) {
        boolean z = false;
        c7930tV2.a.f(c7127qV2, 0);
        c7930tV2.c.f(c7127qV2, 0);
        c7930tV2.b.f(c7127qV2, 0);
        c7930tV2.e.f(c7127qV2, 0);
        c7930tV2.f.f(c7127qV2, 0);
        c7930tV2.g.f(c7127qV2, 0);
        c7930tV2.h.f(c7127qV2, 0);
        c7930tV2.i.f(c7127qV2, 0);
        c7930tV2.d.f(c7127qV2, 0);
        c7930tV2.l.f(Fg3.f(c7127qV2.a.g(4)));
        c7930tV2.m.f(Fg3.f(c7127qV2.a.g(2)));
        c7930tV2.n.f(Fg3.f(c7127qV2.a.g(1)));
        c7930tV2.o.f(Fg3.f(c7127qV2.a.g(7)));
        c7930tV2.p.f(Fg3.f(c7127qV2.a.g(64)));
        C6455o00 c6455o00E = c7127qV2.a.e();
        if (c6455o00E != null) {
            c7930tV2.j.f(Fg3.f(Build.VERSION.SDK_INT >= 30 ? YA0.c(AbstractC6187n00.b(c6455o00E.a)) : YA0.e));
        }
        synchronized (AbstractC0757Hg2.b) {
            C5319jk1 c5319jk1 = ((C8273um0) AbstractC0757Hg2.i.get()).h;
            if (c5319jk1 != null && c5319jk1.h()) {
                z = true;
            }
        }
        if (z) {
            AbstractC0757Hg2.a();
        }
    }
}
