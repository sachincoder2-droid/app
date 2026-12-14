package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: renamed from: em, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3987em {
    public final Object a;
    public final C5423k80 b;
    public final int c;
    public final Size d;
    public final Rect e;
    public final int f;
    public final Matrix g;
    public final InterfaceC5909ly h;

    public C3987em(Object obj, C5423k80 c5423k80, int i, Size size, Rect rect, int i2, Matrix matrix, InterfaceC5909ly interfaceC5909ly) {
        if (obj == null) {
            throw new NullPointerException("Null data");
        }
        this.a = obj;
        this.b = c5423k80;
        this.c = i;
        this.d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.e = rect;
        this.f = i2;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.g = matrix;
        if (interfaceC5909ly == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.h = interfaceC5909ly;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3987em)) {
            return false;
        }
        C3987em c3987em = (C3987em) obj;
        if (this.a.equals(c3987em.a)) {
            C5423k80 c5423k80 = c3987em.b;
            C5423k80 c5423k81 = this.b;
            if (c5423k81 != null ? c5423k81.equals(c5423k80) : c5423k80 == null) {
                if (this.c == c3987em.c && this.d.equals(c3987em.d) && this.e.equals(c3987em.e) && this.f == c3987em.f && this.g.equals(c3987em.g) && this.h.equals(c3987em.h)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        C5423k80 c5423k80 = this.b;
        return ((((((((((((iHashCode ^ (c5423k80 == null ? 0 : c5423k80.hashCode())) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode();
    }

    public final String toString() {
        return "Packet{data=" + this.a + ", exif=" + this.b + ", format=" + this.c + ", size=" + this.d + ", cropRect=" + this.e + ", rotationDegrees=" + this.f + ", sensorToBufferTransform=" + this.g + ", cameraCaptureResult=" + this.h + "}";
    }
}
