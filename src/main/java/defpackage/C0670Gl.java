package defpackage;

/* JADX INFO: renamed from: Gl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0670Gl {
    public final int a;
    public final String b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public C0670Gl(int i, int i2, String str, int i3, int i4, int i5) {
        this.a = i;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.b = str;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0670Gl)) {
            return false;
        }
        C0670Gl c0670Gl = (C0670Gl) obj;
        return this.a == c0670Gl.a && this.b.equals(c0670Gl.b) && this.c == c0670Gl.c && this.d == c0670Gl.d && this.e == c0670Gl.e && this.f == c0670Gl.f;
    }

    public final int hashCode() {
        return ((((((((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003) ^ this.e) * 1000003) ^ this.f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioProfileProxy{codec=");
        sb.append(this.a);
        sb.append(", mediaType=");
        sb.append(this.b);
        sb.append(", bitrate=");
        sb.append(this.c);
        sb.append(", sampleRate=");
        sb.append(this.d);
        sb.append(", channels=");
        sb.append(this.e);
        sb.append(", profile=");
        return AbstractC3708dj.l(sb, this.f, "}");
    }
}
