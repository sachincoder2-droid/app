package defpackage;

import android.media.MediaScannerConnection;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class QO1 implements MediaScannerConnection.OnScanCompletedListener {
    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public final void onScanCompleted(String str, Uri uri) {
        if (uri == null) {
            return;
        }
        String.format("File scan completed successfully [path: %s, URI: %s]", str, uri);
    }
}
