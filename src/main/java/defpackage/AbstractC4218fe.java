package defpackage;

import android.media.MediaCodecInfo;
import android.util.Range;

/* JADX INFO: renamed from: fe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4218fe {
    public static Range<Integer> a(MediaCodecInfo.EncoderCapabilities encoderCapabilities) {
        return encoderCapabilities.getQualityRange();
    }
}
