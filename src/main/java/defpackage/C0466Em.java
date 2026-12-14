package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Em, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0466Em {
    public int a;
    public final Executor b;
    public final AbstractC3424cf3 c;
    public final InterfaceC9385yw0 d;
    public final C6956pr2 e;
    public final Rect f;
    public final Matrix g;
    public final int h;
    public final int i;
    public final int j;
    public final List k;

    public C0466Em(Executor executor, AbstractC3424cf3 abstractC3424cf3, InterfaceC9385yw0 interfaceC9385yw0, C6956pr2 c6956pr2, Rect rect, Matrix matrix, int i, int i2, int i3, List list) {
        this.a = ((C6772pA) AZ.a.d(C6772pA.class)) == null ? 0 : 1;
        if (executor == null) {
            throw new NullPointerException("Null appExecutor");
        }
        this.b = executor;
        this.c = abstractC3424cf3;
        this.d = interfaceC9385yw0;
        this.e = c6956pr2;
        this.f = rect;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.g = matrix;
        this.h = i;
        this.i = i2;
        this.j = i3;
        if (list == null) {
            throw new NullPointerException("Null sessionConfigCameraCaptureCallbacks");
        }
        this.k = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0466Em)) {
            return false;
        }
        C0466Em c0466Em = (C0466Em) obj;
        if (this.b.equals(c0466Em.b)) {
            AbstractC3424cf3 abstractC3424cf3 = c0466Em.c;
            AbstractC3424cf3 abstractC3424cf4 = this.c;
            if (abstractC3424cf4 != null ? abstractC3424cf4.equals(abstractC3424cf3) : abstractC3424cf3 == null) {
                InterfaceC9385yw0 interfaceC9385yw0 = c0466Em.d;
                InterfaceC9385yw0 interfaceC9385yw1 = this.d;
                if (interfaceC9385yw1 != null ? interfaceC9385yw1.equals(interfaceC9385yw0) : interfaceC9385yw0 == null) {
                    C6956pr2 c6956pr2 = c0466Em.e;
                    C6956pr2 c6956pr3 = this.e;
                    if (c6956pr3 != null ? c6956pr3.equals(c6956pr2) : c6956pr2 == null) {
                        if (this.f.equals(c0466Em.f) && this.g.equals(c0466Em.g) && this.h == c0466Em.h && this.i == c0466Em.i && this.j == c0466Em.j && this.k.equals(c0466Em.k)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() ^ 1000003) * 1000003;
        AbstractC3424cf3 abstractC3424cf3 = this.c;
        int iHashCode2 = (iHashCode ^ (abstractC3424cf3 == null ? 0 : abstractC3424cf3.hashCode())) * 1000003;
        InterfaceC9385yw0 interfaceC9385yw0 = this.d;
        int iHashCode3 = (iHashCode2 ^ (interfaceC9385yw0 == null ? 0 : interfaceC9385yw0.hashCode())) * 1000003;
        C6956pr2 c6956pr2 = this.e;
        return ((((((((((((iHashCode3 ^ (c6956pr2 != null ? c6956pr2.hashCode() : 0)) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h) * 1000003) ^ this.i) * 1000003) ^ this.j) * 1000003) ^ this.k.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TakePictureRequest{appExecutor=");
        sb.append(this.b);
        sb.append(", inMemoryCallback=");
        sb.append(this.c);
        sb.append(", onDiskCallback=");
        sb.append(this.d);
        sb.append(", outputFileOptions=");
        sb.append(this.e);
        sb.append(", cropRect=");
        sb.append(this.f);
        sb.append(", sensorToBufferTransform=");
        sb.append(this.g);
        sb.append(", rotationDegrees=");
        sb.append(this.h);
        sb.append(", jpegQuality=");
        sb.append(this.i);
        sb.append(", captureMode=");
        sb.append(this.j);
        sb.append(", sessionConfigCameraCaptureCallbacks=");
        return AbstractC3708dj.m(sb, this.k, "}");
    }
}
