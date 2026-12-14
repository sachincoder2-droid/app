package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: bp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3197bp {
    public final C0109Ba2 a;
    public volatile boolean b;
    public final float[] c;
    public final float[] d;
    public volatile float e;
    public final float[] f;
    public int g;

    public C3197bp(Context context) {
        C0109Ba2 c0109Ba2;
        try {
            c0109Ba2 = new C0109Ba2(context.getApplicationContext());
        } catch (Throwable unused) {
            c0109Ba2 = null;
        }
        this.a = c0109Ba2;
        C2215Vh1 c2215Vh1 = C2215Vh1.a;
        if (c0109Ba2 != null && C2215Vh1.b == 1) {
            AbstractC3806e6.c("BARGE speech detector on the careful rung");
        } else if (c0109Ba2 == null && C2215Vh1.b == 1) {
            AbstractC3806e6.c("BARGE speech detector not started (a core is parked) — interrupts open on level");
        } else if (c0109Ba2 == null && C2215Vh1.c()) {
            AbstractC3806e6.c("BARGE speech detector off on this phone — interrupts open on level");
        }
        this.c = new float[9600];
        this.d = new float[18];
        this.f = new float[512];
    }
}
