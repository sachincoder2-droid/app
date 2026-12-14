package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YJ0 {
    public final Object a;
    public final ZJ0 b;
    public final C8322uy1 c = R03.d(-1);
    public final C8322uy1 d = R03.d(0);
    public final C9126xy1 e;
    public final C9126xy1 f;

    public YJ0(Object obj, ZJ0 zj0) {
        this.a = obj;
        this.b = zj0;
        H53 h53 = H53.Y;
        this.e = T03.h(null, h53);
        this.f = T03.h(null, h53);
    }

    public final int a() {
        return this.d.h();
    }

    public final YJ0 b() {
        C8322uy1 c8322uy1 = this.d;
        if (c8322uy1.h() == 0) {
            this.b.O.add(this);
            YJ0 yj0 = (YJ0) this.f.getValue();
            if (yj0 != null) {
                yj0.b();
            } else {
                yj0 = null;
            }
            this.e.setValue(yj0);
        }
        c8322uy1.i(c8322uy1.h() + 1);
        return this;
    }

    public final void c() {
        C8322uy1 c8322uy1 = this.d;
        if (c8322uy1.h() <= 0) {
            throw new IllegalStateException("Release should only be called once".toString());
        }
        c8322uy1.i(c8322uy1.h() - 1);
        if (c8322uy1.h() == 0) {
            this.b.O.remove(this);
            C9126xy1 c9126xy1 = this.e;
            YJ0 yj0 = (YJ0) c9126xy1.getValue();
            if (yj0 != null) {
                yj0.c();
            }
            c9126xy1.setValue(null);
        }
    }
}
