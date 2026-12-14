package defpackage;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityService$TakeScreenshotCallback;
import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class EY0 implements AccessibilityService$TakeScreenshotCallback {
    public final /* synthetic */ InterfaceC2077Tz a;

    public EY0(C2181Uz c2181Uz) {
        this.a = c2181Uz;
    }

    public final void onFailure(int i) {
        if (this.a.c()) {
            this.a.l(null);
        }
    }

    public final void onSuccess(AccessibilityService.ScreenshotResult screenshotResult) {
        Bitmap bitmapCopy;
        byte[] byteArray = null;
        try {
            HardwareBuffer hardwareBuffer = screenshotResult.getHardwareBuffer();
            try {
                Bitmap bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, screenshotResult.getColorSpace());
                if (bitmapWrapHardwareBuffer != null) {
                    try {
                        bitmapCopy = bitmapWrapHardwareBuffer.copy(Bitmap.Config.ARGB_8888, false);
                    } catch (Throwable th) {
                        bitmapWrapHardwareBuffer.recycle();
                        throw th;
                    }
                } else {
                    bitmapCopy = null;
                }
                if (bitmapWrapHardwareBuffer != null) {
                    bitmapWrapHardwareBuffer.recycle();
                }
                try {
                    hardwareBuffer.close();
                } catch (Throwable unused) {
                }
                if (bitmapCopy != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmapCopy.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    bitmapCopy.recycle();
                    byteArray = byteArrayOutputStream.toByteArray();
                }
                if (this.a.c()) {
                    this.a.l(byteArray);
                }
            } catch (Throwable th2) {
                try {
                    hardwareBuffer.close();
                } catch (Throwable unused2) {
                }
                throw th2;
            }
        } catch (Exception unused3) {
        }
    }
}
