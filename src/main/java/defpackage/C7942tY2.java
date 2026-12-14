package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.media.ImageWriter;

/* JADX INFO: renamed from: tY2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7942tY2 {
    public final C9124xy a;
    public final C8478vY2 b;
    public boolean c = false;
    public boolean d = false;
    public final boolean e;
    public final boolean f;
    public C7937tX1 g;
    public C2311Wf1 h;
    public C0935Iz0 i;
    public ImageWriter j;

    public C7942tY2(C9124xy c9124xy) {
        boolean z;
        this.e = false;
        this.f = false;
        this.a = c9124xy;
        int[] iArr = (int[]) c9124xy.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr == null) {
            z = false;
            break;
        }
        int length = iArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            } else {
                if (iArr[i] == 4) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.e = z;
        this.f = DZ.a.d(C8210uY2.class) != null;
        this.b = new C8478vY2(3, new C2485Xx());
    }
}
