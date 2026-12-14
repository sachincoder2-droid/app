package defpackage;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* JADX INFO: renamed from: oV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C6591oV2 {
    public static final C7127qV2 b;
    public final C7127qV2 a;

    static {
        AbstractC4717hV2 c4181fV2;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            c4181fV2 = new C4449gV2();
        } else {
            c4181fV2 = i >= 29 ? new C4181fV2() : new C3913eV2();
        }
        b = c4181fV2.b().a.a().a.b().a.c();
    }

    public C6591oV2(C7127qV2 c7127qV2) {
        this.a = c7127qV2;
    }

    public C7127qV2 a() {
        return this.a;
    }

    public C7127qV2 b() {
        return this.a;
    }

    public C7127qV2 c() {
        return this.a;
    }

    public void d(View view) {
    }

    public C6455o00 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6591oV2)) {
            return false;
        }
        C6591oV2 c6591oV2 = (C6591oV2) obj;
        return o() == c6591oV2.o() && n() == c6591oV2.n() && Objects.equals(k(), c6591oV2.k()) && Objects.equals(i(), c6591oV2.i()) && Objects.equals(e(), c6591oV2.e());
    }

    public YA0 f(int i) {
        return YA0.e;
    }

    public YA0 g(int i) {
        if ((i & 8) == 0) {
            return YA0.e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public YA0 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public YA0 i() {
        return YA0.e;
    }

    public YA0 j() {
        return k();
    }

    public YA0 k() {
        return YA0.e;
    }

    public YA0 l() {
        return k();
    }

    public C7127qV2 m(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean n() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public boolean p(int i) {
        return true;
    }

    public void q(YA0[] ya0Arr) {
    }

    public void r(C7127qV2 c7127qV2) {
    }

    public void s(YA0 ya0) {
    }
}
