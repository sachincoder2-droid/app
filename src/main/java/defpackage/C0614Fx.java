package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Pair;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Fx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0614Fx implements InterfaceC1449Ny {
    public final String a;
    public final C9124xy b;
    public final LW1 c;
    public C8316ux e;
    public final C0510Ex f;
    public final KA h;
    public final C6137mo i;
    public final Object d = new Object();
    public ArrayList g = null;

    public C0614Fx(String str, C5913lz c5913lz) {
        str.getClass();
        this.a = str;
        C9124xy c9124xyB = c5913lz.b(str);
        this.b = c9124xyB;
        this.c = new LW1(this, 10);
        this.h = Yf3.h(c9124xyB);
        this.i = new C6137mo(str);
        this.f = new C0510Ex(new C9072xl(5, null));
    }

    @Override // defpackage.InterfaceC1449Ny
    public final Set a() {
        return ((InterfaceC2727a40) LS1.h(this.b).O).a();
    }

    @Override // defpackage.InterfaceC1449Ny
    public final int b() {
        return h(0);
    }

    @Override // defpackage.InterfaceC1449Ny
    public final int c() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.LENS_FACING);
        Re3.b("Unable to get the lens facing of the camera.", num != null);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return 0;
        }
        if (iIntValue == 1) {
            return 1;
        }
        if (iIntValue == 2) {
            return 2;
        }
        throw new IllegalArgumentException(AbstractC1329Mu.g("The given lens facing integer: ", iIntValue, " can not be recognized."));
    }

    @Override // defpackage.InterfaceC1449Ny
    public final int d() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE);
        num.getClass();
        return num.intValue() != 1 ? 1 : 2;
    }

    @Override // defpackage.InterfaceC1449Ny
    public final String e() {
        return this.a;
    }

    @Override // defpackage.InterfaceC1449Ny
    public final String f() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        num.getClass();
        return num.intValue() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // defpackage.InterfaceC1449Ny
    public final List g(int i) {
        C5410k52 c5410k52B = this.b.b();
        HashMap map = (HashMap) c5410k52B.R;
        Size[] sizeArr = null;
        if (!map.containsKey(Integer.valueOf(i))) {
            Size[] sizeArrA = AbstractC3994en2.a((StreamConfigurationMap) ((RF0) c5410k52B.O).P, i);
            if (sizeArrA != null && sizeArrA.length > 0) {
                sizeArrA = ((C7131qW2) c5410k52B.P).f(sizeArrA, i);
            }
            map.put(Integer.valueOf(i), sizeArrA);
            if (sizeArrA != null) {
                sizeArr = (Size[]) sizeArrA.clone();
            }
        } else if (((Size[]) map.get(Integer.valueOf(i))) != null) {
            sizeArr = (Size[]) ((Size[]) map.get(Integer.valueOf(i))).clone();
        }
        return sizeArr != null ? Arrays.asList(sizeArr) : Collections.emptyList();
    }

    @Override // defpackage.InterfaceC1449Ny
    public final int h(int i) {
        Integer num = (Integer) this.b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        num.getClass();
        return Xf3.b(Xf3.d(i), num.intValue(), 1 == c());
    }

    @Override // defpackage.InterfaceC1449Ny
    public final void j(ExecutorC3510d00 executorC3510d00, C7512rx c7512rx) {
        synchronized (this.d) {
            try {
                C8316ux c8316ux = this.e;
                if (c8316ux != null) {
                    c8316ux.P.execute(new RunnableC3524d3(c8316ux, executorC3510d00, c7512rx, 4));
                } else {
                    if (this.g == null) {
                        this.g = new ArrayList();
                    }
                    this.g.add(new Pair(c7512rx, executorC3510d00));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC1449Ny
    public final InterfaceC8896x60 k() {
        return this.i;
    }

    @Override // defpackage.InterfaceC1449Ny
    public final KA l() {
        return this.h;
    }

    @Override // defpackage.InterfaceC1449Ny
    public final List m(int i) {
        Size[] sizeArrJ = this.b.b().j(i);
        return sizeArrJ != null ? Arrays.asList(sizeArrJ) : Collections.emptyList();
    }

    @Override // defpackage.InterfaceC1449Ny
    public final void n(AbstractC4839hy abstractC4839hy) {
        synchronized (this.d) {
            try {
                C8316ux c8316ux = this.e;
                if (c8316ux != null) {
                    c8316ux.P.execute(new M7(9, c8316ux, abstractC4839hy));
                    return;
                }
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((Pair) it.next()).first == abstractC4839hy) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(C8316ux c8316ux) {
        synchronized (this.d) {
            try {
                this.e = c8316ux;
                ArrayList<Pair> arrayList = this.g;
                if (arrayList != null) {
                    for (Pair pair : arrayList) {
                        C8316ux c8316ux2 = this.e;
                        Executor executor = (Executor) pair.second;
                        AbstractC4839hy abstractC4839hy = (AbstractC4839hy) pair.first;
                        c8316ux2.getClass();
                        c8316ux2.P.execute(new RunnableC3524d3(c8316ux2, executor, abstractC4839hy, 4));
                    }
                    this.g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ((Integer) this.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).getClass();
    }
}
