package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: renamed from: Cm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0258Cm {
    public final Rect a;
    public final int b;
    public final int c;
    public final boolean d;
    public final Matrix e;
    public final boolean f;

    public C0258Cm(Rect rect, int i, int i2, boolean z, Matrix matrix, boolean z2) {
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.a = rect;
        this.b = i;
        this.c = i2;
        this.d = z;
        if (matrix == null) {
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        this.e = matrix;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0258Cm)) {
            return false;
        }
        C0258Cm c0258Cm = (C0258Cm) obj;
        return this.a.equals(c0258Cm.a) && this.b == c0258Cm.b && this.c == c0258Cm.c && this.d == c0258Cm.d && this.e.equals(c0258Cm.e) && this.f == c0258Cm.f;
    }

    public final int hashCode() {
        return ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003) ^ (this.d ? 1231 : 1237)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ (this.f ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransformationInfo{getCropRect=");
        sb.append(this.a);
        sb.append(", getRotationDegrees=");
        sb.append(this.b);
        sb.append(", getTargetRotation=");
        sb.append(this.c);
        sb.append(", hasCameraTransform=");
        sb.append(this.d);
        sb.append(", getSensorToBufferTransform=");
        sb.append(this.e);
        sb.append(", getMirroring=");
        return PU1.e(sb, this.f, "}");
    }
}
