package defpackage;

import android.hardware.camera2.params.OutputConfiguration;

/* JADX INFO: renamed from: zw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C9654zw1 extends C9118xw1 {
    @Override // defpackage.C9118xw1
    public Object c() {
        Object obj = this.a;
        Re3.c(obj instanceof C9386yw1);
        return ((C9386yw1) obj).a;
    }

    @Override // defpackage.C9118xw1
    public final String d() {
        return null;
    }

    @Override // defpackage.C9118xw1
    public void f(long j) {
        ((C9386yw1) this.a).b = j;
    }

    @Override // defpackage.C9118xw1
    public final void g(String str) {
        ((OutputConfiguration) c()).setPhysicalCameraId(str);
    }
}
