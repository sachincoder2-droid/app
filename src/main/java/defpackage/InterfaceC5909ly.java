package defpackage;

import android.hardware.camera2.CaptureResult;
import java.util.ArrayList;

/* JADX INFO: renamed from: ly, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5909ly {
    default void a(C6495o80 c6495o80) {
        int i;
        int iL = l();
        if (iL == 1) {
            return;
        }
        int iC = AbstractC0094Ax.C(iL);
        if (iC == 1) {
            i = 32;
        } else if (iC == 2) {
            i = 0;
        } else {
            if (iC != 3) {
                if (iL != 1 && iL != 2 && iL != 3 && iL != 4) {
                    throw null;
                }
                return;
            }
            i = 1;
        }
        int i2 = i & 1;
        ArrayList arrayList = c6495o80.a;
        if (i2 == 1) {
            c6495o80.c("LightSource", String.valueOf(4), arrayList);
        }
        c6495o80.c("Flash", String.valueOf(i), arrayList);
    }

    C2464Xr2 c();

    long d();

    EnumC5105iy g();

    EnumC5641ky j();

    int l();

    default CaptureResult q() {
        return new C6536oI(22).q();
    }

    EnumC5373jy r();
}
