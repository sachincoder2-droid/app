package defpackage;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: renamed from: Sx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1965Sx implements InterfaceC8048tx {
    public C3229bx a;
    public final long c;
    public final C5407k5 d;
    public final C4031ex b = Kf3.i(new O2(this, 8));
    public volatile Long e = null;

    public C1965Sx(long j, C5407k5 c5407k5) {
        this.c = j;
        this.d = c5407k5;
    }

    @Override // defpackage.InterfaceC8048tx
    public final boolean i(TotalCaptureResult totalCaptureResult) {
        Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l != null && this.e == null) {
            this.e = l;
        }
        Long l2 = this.e;
        if (0 != this.c && l2 != null && l != null && l.longValue() - l2.longValue() > this.c) {
            this.a.b(null);
            return true;
        }
        C5407k5 c5407k5 = this.d;
        if (c5407k5 != null && !c5407k5.e(totalCaptureResult)) {
            return false;
        }
        this.a.b(totalCaptureResult);
        return true;
    }
}
