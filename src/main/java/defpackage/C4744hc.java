package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;

/* JADX INFO: renamed from: hc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4744hc implements InterfaceC7674sY2 {
    public final Range O;
    public float P = 1.0f;

    public C4744hc(C9124xy c9124xy) {
        this.O = (Range) c9124xy.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
    }

    @Override // defpackage.InterfaceC7674sY2
    public final void i(TotalCaptureResult totalCaptureResult) {
    }

    @Override // defpackage.InterfaceC7674sY2
    public final float q() {
        return ((Float) this.O.getUpper()).floatValue();
    }

    @Override // defpackage.InterfaceC7674sY2
    public final void r(C2965ay c2965ay) {
        c2965ay.c(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(this.P));
    }

    @Override // defpackage.InterfaceC7674sY2
    public final float w() {
        return ((Float) this.O.getLower()).floatValue();
    }

    @Override // defpackage.InterfaceC7674sY2
    public final void y() {
        this.P = 1.0f;
    }
}
