package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ol, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6661ol {
    public final C9076xm a;
    public final int b;
    public final Size c;
    public final W30 d;
    public final List e;
    public final LQ f;
    public final Range g;

    public C6661ol(C9076xm c9076xm, int i, Size size, W30 w30, ArrayList arrayList, LQ lq, Range range) {
        if (c9076xm == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.a = c9076xm;
        this.b = i;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.c = size;
        if (w30 == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.d = w30;
        this.e = arrayList;
        this.f = lq;
        this.g = range;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6661ol)) {
            return false;
        }
        C6661ol c6661ol = (C6661ol) obj;
        if (this.a.equals(c6661ol.a) && this.b == c6661ol.b && this.c.equals(c6661ol.c) && this.d.equals(c6661ol.d) && this.e.equals(c6661ol.e)) {
            LQ lq = c6661ol.f;
            LQ lq2 = this.f;
            if (lq2 != null ? lq2.equals(lq) : lq == null) {
                Range range = c6661ol.g;
                Range range2 = this.g;
                if (range2 == null) {
                    if (range == null) {
                        return true;
                    }
                } else if (range2.equals(range)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        LQ lq = this.f;
        int iHashCode2 = (iHashCode ^ (lq == null ? 0 : lq.hashCode())) * 1000003;
        Range range = this.g;
        return iHashCode2 ^ (range != null ? range.hashCode() : 0);
    }

    public final String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.a + ", imageFormat=" + this.b + ", size=" + this.c + ", dynamicRange=" + this.d + ", captureTypes=" + this.e + ", implementationOptions=" + this.f + ", targetFrameRate=" + this.g + "}";
    }
}
