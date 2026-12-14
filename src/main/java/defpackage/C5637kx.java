package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: renamed from: kx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5637kx implements InterfaceC8048tx {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C5637kx(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    @Override // defpackage.InterfaceC8048tx
    public final boolean i(TotalCaptureResult totalCaptureResult) {
        C3229bx c3229bx;
        Integer num;
        switch (this.a) {
            case 0:
                C6173mx c6173mx = (C6173mx) this.b;
                if (c6173mx.g != null) {
                    Object tag = totalCaptureResult.getRequest().getTag();
                    if ((tag instanceof C2464Xr2) && (num = (Integer) ((C2464Xr2) tag).a.get("Camera2CameraControl")) != null && num.equals(Integer.valueOf(c6173mx.g.hashCode()))) {
                        c3229bx = c6173mx.g;
                        c6173mx.g = null;
                    } else {
                        c3229bx = null;
                    }
                } else {
                    c3229bx = null;
                }
                if (c3229bx != null) {
                    c3229bx.b(null);
                }
                break;
            default:
                U70 u70 = (U70) this.b;
                if (((C3229bx) u70.f) != null) {
                    Integer num2 = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
                    if ((num2 != null && num2.intValue() == 2) == u70.c) {
                        ((C3229bx) u70.f).b(null);
                        u70.f = null;
                    }
                }
                break;
        }
        return false;
    }
}
