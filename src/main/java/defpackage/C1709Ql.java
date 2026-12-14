package defpackage;

import android.graphics.Matrix;

/* JADX INFO: renamed from: Ql, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1709Ql implements InterfaceC9389yx0 {
    public final C2464Xr2 a;
    public final long b;
    public final int c;
    public final Matrix d;

    public C1709Ql(C2464Xr2 c2464Xr2, long j, int i, Matrix matrix) {
        if (c2464Xr2 == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.a = c2464Xr2;
        this.b = j;
        this.c = i;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.d = matrix;
    }

    @Override // defpackage.InterfaceC9389yx0
    public final void a(C6495o80 c6495o80) {
        c6495o80.d(this.c);
    }

    @Override // defpackage.InterfaceC9389yx0
    public final int b() {
        return this.c;
    }

    @Override // defpackage.InterfaceC9389yx0
    public final C2464Xr2 c() {
        return this.a;
    }

    @Override // defpackage.InterfaceC9389yx0
    public final long d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1709Ql)) {
            return false;
        }
        C1709Ql c1709Ql = (C1709Ql) obj;
        return this.a.equals(c1709Ql.a) && this.b == c1709Ql.b && this.c == c1709Ql.c && this.d.equals(c1709Ql.d);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        long j = this.b;
        return ((((iHashCode ^ ((int) ((j >>> 32) ^ j))) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.a + ", timestamp=" + this.b + ", rotationDegrees=" + this.c + ", sensorToBufferTransformMatrix=" + this.d + "}";
    }
}
