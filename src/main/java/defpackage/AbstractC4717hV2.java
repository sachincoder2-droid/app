package defpackage;

/* JADX INFO: renamed from: hV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4717hV2 {
    public final C7127qV2 a;
    public YA0[] b;

    public AbstractC4717hV2() {
        this(new C7127qV2());
    }

    public final void a() {
        YA0[] ya0Arr = this.b;
        if (ya0Arr != null) {
            YA0 ya0F = ya0Arr[0];
            YA0 ya0F2 = ya0Arr[1];
            C7127qV2 c7127qV2 = this.a;
            if (ya0F2 == null) {
                ya0F2 = c7127qV2.a.f(2);
            }
            if (ya0F == null) {
                ya0F = c7127qV2.a.f(1);
            }
            g(YA0.a(ya0F, ya0F2));
            YA0 ya0 = this.b[4];
            if (ya0 != null) {
                f(ya0);
            }
            YA0 ya1 = this.b[5];
            if (ya1 != null) {
                d(ya1);
            }
            YA0 ya2 = this.b[6];
            if (ya2 != null) {
                h(ya2);
            }
        }
    }

    public abstract C7127qV2 b();

    public void c(int i, YA0 ya0) {
        char c;
        if (this.b == null) {
            this.b = new YA0[9];
        }
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                YA0[] ya0Arr = this.b;
                if (i2 != 1) {
                    c = 2;
                    if (i2 == 2) {
                        c = 1;
                    } else if (i2 != 4) {
                        c = '\b';
                        if (i2 == 8) {
                            c = 3;
                        } else if (i2 == 16) {
                            c = 4;
                        } else if (i2 == 32) {
                            c = 5;
                        } else if (i2 == 64) {
                            c = 6;
                        } else if (i2 == 128) {
                            c = 7;
                        } else if (i2 != 256) {
                            throw new IllegalArgumentException(AbstractC6494o8.j("type needs to be >= FIRST and <= LAST, type=", i2));
                        }
                    }
                } else {
                    c = 0;
                }
                ya0Arr[c] = ya0;
            }
        }
    }

    public void d(YA0 ya0) {
    }

    public abstract void e(YA0 ya0);

    public void f(YA0 ya0) {
    }

    public abstract void g(YA0 ya0);

    public void h(YA0 ya0) {
    }

    public AbstractC4717hV2(C7127qV2 c7127qV2) {
        this.a = c7127qV2;
    }
}
