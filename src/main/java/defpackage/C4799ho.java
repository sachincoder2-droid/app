package defpackage;

import android.window.BackEvent;

/* JADX INFO: renamed from: ho, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4799ho {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public C4799ho(BackEvent backEvent) {
        C5824le c5824le = C5824le.a;
        float fD = c5824le.d(backEvent);
        float fE = c5824le.e(backEvent);
        float fB = c5824le.b(backEvent);
        int iC = c5824le.c(backEvent);
        this.a = fD;
        this.b = fE;
        this.c = fB;
        this.d = iC;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.a);
        sb.append(", touchY=");
        sb.append(this.b);
        sb.append(", progress=");
        sb.append(this.c);
        sb.append(", swipeEdge=");
        return AbstractC3708dj.k(sb, this.d, '}');
    }
}
