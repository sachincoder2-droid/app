package defpackage;

import android.media.MediaMuxer;
import java.io.FileDescriptor;

/* JADX INFO: renamed from: de, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3683de {
    public static MediaMuxer a(FileDescriptor fileDescriptor, int i) {
        return new MediaMuxer(fileDescriptor, i);
    }
}
