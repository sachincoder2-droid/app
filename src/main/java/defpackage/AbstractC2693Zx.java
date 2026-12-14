package defpackage;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;

/* JADX INFO: renamed from: Zx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2693Zx {
    public static EncoderProfiles a(String str, int i) {
        return CamcorderProfile.getAll(str, i);
    }
}
