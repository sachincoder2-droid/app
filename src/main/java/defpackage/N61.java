package defpackage;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Base64;
import com.getmaya.android.core.MayaForegroundService;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class N61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N61(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((N61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new N61(this.S, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String strEncodeToString;
        String strEncodeToString2;
        Gg3.i(obj);
        ZP1 zp1 = ZP1.i;
        Context applicationContext = this.S.getApplicationContext();
        ZP1 zp2 = ZP1.i;
        String str = null;
        if (zp2 == null) {
            strEncodeToString = null;
        } else {
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(applicationContext, zp2.c.a);
                    Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime();
                    if (frameAtTime != null) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        frameAtTime.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
                        frameAtTime.recycle();
                        strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    } else {
                        strEncodeToString = null;
                    }
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable th) {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Throwable unused2) {
                    }
                    throw th;
                }
            } catch (Exception unused3) {
                strEncodeToString = null;
            }
        }
        if (strEncodeToString != null) {
            return strEncodeToString;
        }
        MayaForegroundService mayaForegroundService = this.S;
        mayaForegroundService.getClass();
        try {
            ContentResolver contentResolver = mayaForegroundService.getContentResolver();
            Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            Cursor cursorQuery = contentResolver.query(uri, new String[]{"_id", "date_added"}, null, null, "date_added DESC");
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        Uri uriWithAppendedId = ContentUris.withAppendedId(uri, cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id")));
                        MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                        mediaMetadataRetriever2.setDataSource(mayaForegroundService, uriWithAppendedId);
                        Bitmap frameAtTime2 = mediaMetadataRetriever2.getFrameAtTime();
                        mediaMetadataRetriever2.release();
                        if (frameAtTime2 != null) {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            frameAtTime2.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream2);
                            frameAtTime2.recycle();
                            strEncodeToString2 = Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 2);
                        } else {
                            strEncodeToString2 = null;
                        }
                    } else {
                        strEncodeToString2 = null;
                    }
                    AbstractC8254uh3.a(cursorQuery, null);
                    str = strEncodeToString2;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC8254uh3.a(cursorQuery, th2);
                        throw th3;
                    }
                }
            }
        } catch (Exception unused4) {
        }
        return str;
    }
}
