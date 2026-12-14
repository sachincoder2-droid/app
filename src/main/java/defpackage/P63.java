package defpackage;

import android.graphics.Rect;
import android.media.MediaCodecInfo;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class P63 implements InterfaceC0202By {
    public Object O;

    public abstract void A(Object obj, long j, float f);

    public abstract boolean B(long j, Object obj);

    @Override // defpackage.InterfaceC0202By
    public LQ b() {
        return ((InterfaceC0202By) this.O).b();
    }

    @Override // defpackage.InterfaceC0202By
    public void e(LQ lq) {
        ((InterfaceC0202By) this.O).e(lq);
    }

    @Override // defpackage.InterfaceC0202By
    public void f() {
        ((InterfaceC0202By) this.O).f();
    }

    @Override // defpackage.InterfaceC0202By
    public Rect j() {
        return ((InterfaceC0202By) this.O).j();
    }

    @Override // defpackage.InterfaceC0202By
    public void k(int i) {
        ((InterfaceC0202By) this.O).k(i);
    }

    @Override // defpackage.InterfaceC0202By
    public InterfaceFutureC7364rO0 m(int i, int i2, ArrayList arrayList) {
        return ((InterfaceC0202By) this.O).m(i, i2, arrayList);
    }

    @Override // defpackage.InterfaceC0202By
    public void n(C5946m52 c5946m52) {
        ((InterfaceC0202By) this.O).n(c5946m52);
    }

    public void p(Bundle bundle) {
        bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", t());
    }

    public abstract void q(C5410k52 c5410k52);

    public abstract Object r(Object obj);

    public Object s(Object obj) {
        synchronized (((HashMap) this.O)) {
            try {
                if (((HashMap) this.O).containsKey(obj)) {
                    return ((HashMap) this.O).get(obj);
                }
                Object objR = r(obj);
                ((HashMap) this.O).put(obj, objR);
                return objR;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract String t();

    public void u(C0892Io1 c0892Io1) {
        if (((C0892Io1) this.O) != c0892Io1) {
            this.O = c0892Io1;
            if (c0892Io1 != null) {
                c0892Io1.e(this);
            }
        }
    }

    public abstract double v(long j, Object obj);

    public abstract float w(long j, Object obj);

    public abstract void x(Object obj, long j, boolean z);

    public abstract void y(Object obj, long j, byte b);

    public abstract void z(Object obj, long j, double d);

    public P63(int i) {
        switch (i) {
            case 4:
                this.O = new HashMap();
                break;
            default:
                this.O = new LinkedHashMap();
                break;
        }
    }

    public P63(MediaCodecInfo mediaCodecInfo, String str) throws C8660wD0 {
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
            Objects.requireNonNull(capabilitiesForType);
            this.O = capabilitiesForType;
        } catch (RuntimeException e) {
            throw new C8660wD0(AbstractC1329Mu.h("Unable to get CodecCapabilities for mime: ", str), e);
        }
    }
}
