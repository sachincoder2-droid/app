package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.util.Size;
import java.util.List;

/* JADX INFO: renamed from: vo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8548vo implements InterfaceC1075Ki0 {
    public final /* synthetic */ int a;

    public /* synthetic */ C8548vo(int i) {
        this.a = i;
    }

    @Override // defpackage.InterfaceC1075Ki0
    public final Object apply(Object obj) throws Throwable {
        switch (this.a) {
            case 0:
                C0878Il c0878Il = (C0878Il) obj;
                if (c0878Il == null) {
                    return null;
                }
                C0778Hm c0778HmD = C0882Im.d();
                String str = c0878Il.b;
                if (str == null) {
                    throw new NullPointerException("Null mimeType");
                }
                c0778HmD.a = str;
                c0778HmD.b = Integer.valueOf(c0878Il.g);
                c0778HmD.d = new Size(c0878Il.e, c0878Il.f);
                c0778HmD.g = Integer.valueOf(c0878Il.d);
                c0778HmD.i = Integer.valueOf(c0878Il.c);
                c0778HmD.c = 1;
                C0882Im c0882ImA = c0778HmD.a();
                try {
                    MediaCodec mediaCodecB = new C5597kn(2).b(c0882ImA.b());
                    MediaCodecInfo codecInfo = mediaCodecB.getCodecInfo();
                    mediaCodecB.release();
                    C4945iL2 c4945iL2 = new C4945iL2(codecInfo, c0882ImA.a);
                    int i = c0882ImA.i;
                    int iIntValue = ((Integer) c4945iL2.P.getBitrateRange().clamp(Integer.valueOf(i))).intValue();
                    return iIntValue == i ? c0878Il : new C0878Il(c0878Il.a, c0878Il.b, iIntValue, c0878Il.d, c0878Il.e, c0878Il.f, c0878Il.g, c0878Il.h, c0878Il.i, c0878Il.j);
                } catch (C8660wD0 unused) {
                    return null;
                }
            case 1:
                return Boolean.TRUE;
            case 2:
                return Boolean.valueOf(((List) obj).contains(Boolean.TRUE));
            case 3:
                int i2 = C2173Ux.f;
                return Boolean.FALSE;
            case 4:
                C9117xw0 c9117xw0 = C9653zw0.v;
                return null;
            default:
                C0882Im c0882Im = (C0882Im) obj;
                try {
                    MediaCodec mediaCodecB2 = new C5597kn(2).b(c0882Im.b());
                    MediaCodecInfo codecInfo2 = mediaCodecB2.getCodecInfo();
                    mediaCodecB2.release();
                    return new C4945iL2(codecInfo2, c0882Im.a);
                } catch (C8660wD0 unused2) {
                    return null;
                }
        }
    }
}
