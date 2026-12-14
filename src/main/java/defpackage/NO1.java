package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class NO1 {
    public final /* synthetic */ P63 a;

    public /* synthetic */ NO1(P63 p63) {
        this.a = p63;
    }

    public final MediaMuxer a(int i, C2281Vy c2281Vy) throws IOException {
        Uri uri = Uri.EMPTY;
        P63 p63 = this.a;
        if (!(p63 instanceof C9572zd1)) {
            throw new AssertionError("Invalid output options type: ".concat(p63.getClass().getSimpleName()));
        }
        C2917am c2917am = ((C9572zd1) p63).P;
        ContentValues contentValues = c2917am.e;
        ContentResolver contentResolver = c2917am.c;
        ContentValues contentValues2 = new ContentValues(contentValues);
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues2.put("is_pending", (Integer) 1);
        }
        try {
            Uri uriInsert = contentResolver.insert(c2917am.d, contentValues2);
            if (uriInsert == null) {
                throw new IOException("Unable to create MediaStore entry.");
            }
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uriInsert, "rw");
            MediaMuxer mediaMuxerA = AbstractC3683de.a(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), i);
            parcelFileDescriptorOpenFileDescriptor.close();
            ((VO1) c2281Vy.b).F = uriInsert;
            return mediaMuxerA;
        } catch (RuntimeException e) {
            throw new IOException("Unable to create MediaStore entry by " + e, e);
        }
    }
}
