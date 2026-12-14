package defpackage;

/* JADX INFO: renamed from: uJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8148uJ0 {
    public final /* synthetic */ int a;
    public final C8322uy1 b;
    public final C8322uy1 c;
    public boolean d;
    public Object e;
    public final XJ0 f;

    public C8148uJ0(int i, int i2, int i3) {
        this.a = i3;
        switch (i3) {
            case 1:
                this.b = R03.d(i);
                this.c = R03.d(i2);
                this.f = new XJ0(i, 30, 100);
                break;
            default:
                this.b = R03.d(i);
                this.c = R03.d(i2);
                this.f = new XJ0(i, 90, 200);
                break;
        }
    }

    public final int a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.h();
    }

    public final int b() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.c.h();
    }

    public final void c(int i, int i2) {
        switch (this.a) {
            case 0:
                if (i >= 0.0f) {
                    this.b.i(i);
                    this.f.c(i);
                    this.c.i(i2);
                    return;
                } else {
                    throw new IllegalArgumentException(("Index should be non-negative (" + i + ')').toString());
                }
            default:
                if (i >= 0.0f) {
                    this.b.i(i);
                    this.f.c(i);
                    this.c.i(i2);
                    return;
                } else {
                    throw new IllegalArgumentException(("Index should be non-negative (" + i + ')').toString());
                }
        }
    }
}
