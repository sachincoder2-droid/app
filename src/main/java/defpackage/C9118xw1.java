package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;

/* JADX INFO: renamed from: xw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C9118xw1 {
    public final Object a;

    public C9118xw1(Object obj) {
        this.a = obj;
    }

    public final void a(Surface surface) {
        ((OutputConfiguration) c()).addSurface(surface);
    }

    public final void b() {
        ((OutputConfiguration) c()).enableSurfaceSharing();
    }

    public Object c() {
        Object obj = this.a;
        Re3.c(obj instanceof C8850ww1);
        return ((C8850ww1) obj).a;
    }

    public String d() {
        return ((C8850ww1) this.a).b;
    }

    public final Surface e() {
        return ((OutputConfiguration) c()).getSurface();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9118xw1)) {
            return false;
        }
        return Objects.equals(this.a, ((C9118xw1) obj).a);
    }

    public void f(long j) {
        ((C8850ww1) this.a).c = j;
    }

    public void g(String str) {
        ((C8850ww1) this.a).b = str;
    }

    public void h(long j) {
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
