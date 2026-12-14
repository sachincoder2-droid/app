package defpackage;

import android.media.MediaCodecInfo;
import android.util.Range;
import java.util.Objects;

/* JADX INFO: renamed from: iL2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4945iL2 extends P63 implements InterfaceC4677hL2 {
    public final MediaCodecInfo.VideoCapabilities P;

    public C4945iL2(MediaCodecInfo mediaCodecInfo, String str) {
        super(mediaCodecInfo, str);
        MediaCodecInfo.VideoCapabilities videoCapabilities = ((MediaCodecInfo.CodecCapabilities) this.O).getVideoCapabilities();
        Objects.requireNonNull(videoCapabilities);
        this.P = videoCapabilities;
    }

    @Override // defpackage.InterfaceC4677hL2
    public final int a() {
        return this.P.getWidthAlignment();
    }

    @Override // defpackage.InterfaceC4677hL2
    public final Range c() {
        return this.P.getBitrateRange();
    }

    @Override // defpackage.InterfaceC4677hL2
    public final Range d(int i) {
        try {
            return this.P.getSupportedWidthsFor(i);
        } catch (Throwable th) {
            if (th instanceof IllegalArgumentException) {
                throw th;
            }
            throw new IllegalArgumentException(th);
        }
    }

    @Override // defpackage.InterfaceC4677hL2
    public final Range g(int i) {
        try {
            return this.P.getSupportedHeightsFor(i);
        } catch (Throwable th) {
            if (th instanceof IllegalArgumentException) {
                throw th;
            }
            throw new IllegalArgumentException(th);
        }
    }

    @Override // defpackage.InterfaceC4677hL2
    public final int h() {
        return this.P.getHeightAlignment();
    }

    @Override // defpackage.InterfaceC4677hL2
    public final Range i() {
        return this.P.getSupportedWidths();
    }

    @Override // defpackage.InterfaceC4677hL2
    public final boolean l(int i, int i2) {
        return this.P.isSizeSupported(i, i2);
    }

    @Override // defpackage.InterfaceC4677hL2
    public final Range o() {
        return this.P.getSupportedHeights();
    }
}
