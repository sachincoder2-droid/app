package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Vx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2277Vx {
    public static final Set h = Collections.unmodifiableSet(EnumSet.of(EnumC5373jy.R, EnumC5373jy.S, EnumC5373jy.T, EnumC5373jy.U));
    public static final Set i = Collections.unmodifiableSet(EnumSet.of(EnumC5641ky.R, EnumC5641ky.O));
    public static final Set j;
    public static final Set k;
    public final C8316ux a;
    public final C5597kn b;
    public final boolean c;
    public final KA d;
    public final Executor e;
    public final boolean f;
    public int g = 1;

    static {
        EnumC5105iy enumC5105iy = EnumC5105iy.S;
        EnumC5105iy enumC5105iy2 = EnumC5105iy.R;
        EnumC5105iy enumC5105iy3 = EnumC5105iy.O;
        Set setUnmodifiableSet = Collections.unmodifiableSet(EnumSet.of(enumC5105iy, enumC5105iy2, enumC5105iy3));
        j = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(enumC5105iy2);
        enumSetCopyOf.remove(enumC5105iy3);
        k = Collections.unmodifiableSet(enumSetCopyOf);
    }

    public C2277Vx(C8316ux c8316ux, C9124xy c9124xy, KA ka, ExecutorC3804e52 executorC3804e52) {
        this.a = c8316ux;
        Integer num = (Integer) c9124xy.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f = num != null && num.intValue() == 2;
        this.e = executorC3804e52;
        this.d = ka;
        C5597kn c5597kn = new C5597kn();
        c5597kn.a = ka.c(VI2.class);
        this.b = c5597kn;
        this.c = AbstractC6230n83.f(new O2(c9124xy, 5));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:34:0x007a  */
    public static boolean a(TotalCaptureResult totalCaptureResult, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        if (totalCaptureResult == null) {
            return false;
        }
        C7131qW2 c7131qW2 = new C7131qW2(3, C2464Xr2.b, totalCaptureResult);
        if (c7131qW2.i() == 2 || c7131qW2.i() == 1) {
            z2 = true;
        } else {
            if (h.contains(c7131qW2.r())) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        boolean z5 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 0;
        if (z) {
            if (!z5) {
                if (!k.contains(c7131qW2.g())) {
                    z3 = false;
                }
            }
            z3 = true;
        } else {
            if (!z5) {
                if (!j.contains(c7131qW2.g())) {
                    z3 = false;
                }
            }
            z3 = true;
        }
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AWB_MODE)).intValue() == 0) {
            z4 = true;
        } else {
            if (i.contains(c7131qW2.j())) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        c7131qW2.g().toString();
        c7131qW2.r().toString();
        c7131qW2.j().toString();
        return z2 && z3 && z4;
    }

    public static boolean b(int i2, TotalCaptureResult totalCaptureResult) {
        if (i2 == 0) {
            Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
            return num != null && num.intValue() == 4;
        }
        if (i2 == 1) {
            return true;
        }
        if (i2 == 2) {
            return false;
        }
        throw new AssertionError(i2);
    }
}
