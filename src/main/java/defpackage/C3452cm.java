package defpackage;

import android.opengl.EGLSurface;

/* JADX INFO: renamed from: cm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3452cm {
    public final EGLSurface a;
    public final int b;
    public final int c;

    public C3452cm(EGLSurface eGLSurface, int i, int i2) {
        if (eGLSurface == null) {
            throw new NullPointerException("Null eglSurface");
        }
        this.a = eGLSurface;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3452cm)) {
            return false;
        }
        C3452cm c3452cm = (C3452cm) obj;
        return this.a.equals(c3452cm.a) && this.b == c3452cm.b && this.c == c3452cm.c;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutputSurface{eglSurface=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        return AbstractC3708dj.l(sb, this.c, "}");
    }
}
