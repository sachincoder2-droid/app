package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;

/* JADX INFO: renamed from: wc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8761wc extends TextPaint {
    public C0734Hb a;
    public C0521Ez2 b;
    public int c;
    public B92 d;
    public AbstractC8032tt e;
    public RY f;
    public C2088Ub2 g;
    public AbstractC3525d30 h;

    public final C0734Hb a() {
        C0734Hb c0734Hb = this.a;
        if (c0734Hb != null) {
            return c0734Hb;
        }
        C0734Hb c0734Hb2 = new C0734Hb(this);
        this.a = c0734Hb2;
        return c0734Hb2;
    }

    public final void b(int i) {
        if (We3.h(i, this.c)) {
            return;
        }
        a().h(i);
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    public final void c(AbstractC8032tt abstractC8032tt, long j, float f) {
        if (abstractC8032tt == null) {
            this.f = null;
            this.e = null;
            this.g = null;
            setShader(null);
            return;
        }
        if (abstractC8032tt instanceof C0453Ei2) {
            d(AbstractC3399ca3.f(f, ((C0453Ei2) abstractC8032tt).a));
            return;
        }
        if (abstractC8032tt instanceof AbstractC9449z92) {
            if (AbstractC2894ag3.b(this.e, abstractC8032tt)) {
                C2088Ub2 c2088Ub2 = this.g;
                if (!(c2088Ub2 == null ? false : C2088Ub2.a(c2088Ub2.a, j))) {
                    if (j != 9205357640488583168L) {
                        this.e = abstractC8032tt;
                        this.g = new C2088Ub2(j);
                        this.f = T03.d(new C8493vc(abstractC8032tt, j, 0));
                    }
                }
            } else {
                if (j != 9205357640488583168L) {
                    this.e = abstractC8032tt;
                    this.g = new C2088Ub2(j);
                    this.f = T03.d(new C8493vc(abstractC8032tt, j, 0));
                }
            }
            C0734Hb c0734HbA = a();
            RY ry = this.f;
            c0734HbA.m(ry != null ? (Shader) ry.getValue() : null);
            AbstractC9291ya3.e(this, f);
        }
    }

    public final void d(long j) {
        if (j != 16) {
            setColor(Qh3.n(j));
            this.f = null;
            this.e = null;
            this.g = null;
            setShader(null);
        }
    }

    public final void e(AbstractC3525d30 abstractC3525d30) {
        if (abstractC3525d30 == null || AbstractC2894ag3.b(this.h, abstractC3525d30)) {
            return;
        }
        this.h = abstractC3525d30;
        if (abstractC3525d30.equals(C6892pd0.a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (abstractC3525d30 instanceof C8279un2) {
            a().q(1);
            C8279un2 c8279un2 = (C8279un2) abstractC3525d30;
            a().p(c8279un2.a);
            ((Paint) a().b).setStrokeMiter(c8279un2.b);
            a().o(c8279un2.d);
            a().n(c8279un2.c);
            a().l(c8279un2.e);
        }
    }

    public final void f(B92 b92) {
        if (b92 == null || AbstractC2894ag3.b(this.d, b92)) {
            return;
        }
        this.d = b92;
        if (b92.equals(B92.d)) {
            clearShadowLayer();
            return;
        }
        B92 b93 = this.d;
        float f = b93.c;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, C1935Sp1.e(b93.b), C1935Sp1.f(this.d.b), Qh3.n(this.d.a));
    }

    public final void g(C0521Ez2 c0521Ez2) {
        if (c0521Ez2 == null || AbstractC2894ag3.b(this.b, c0521Ez2)) {
            return;
        }
        this.b = c0521Ez2;
        int i = c0521Ez2.a;
        setUnderlineText((i | 1) == i);
        C0521Ez2 c0521Ez3 = this.b;
        c0521Ez3.getClass();
        int i2 = c0521Ez3.a;
        setStrikeThruText((i2 | 2) == i2);
    }
}
