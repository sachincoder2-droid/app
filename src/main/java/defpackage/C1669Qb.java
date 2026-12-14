package defpackage;

import android.graphics.PathMeasure;

/* JADX INFO: renamed from: Qb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1669Qb {
    public final PathMeasure a;

    public C1669Qb(PathMeasure pathMeasure) {
        this.a = pathMeasure;
    }

    public final void a(float f, float f2, InterfaceC0620Fy1 interfaceC0620Fy1) {
        if (!(interfaceC0620Fy1 instanceof C1461Ob)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        this.a.getSegment(f, f2, ((C1461Ob) interfaceC0620Fy1).a, true);
    }
}
