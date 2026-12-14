package defpackage;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityService$TakeScreenshotCallback;
import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class DY0 implements AccessibilityService$TakeScreenshotCallback {
    public final /* synthetic */ InterfaceC2077Tz a;
    public final /* synthetic */ int b;

    public DY0(C2181Uz c2181Uz, int i) {
        this.a = c2181Uz;
        this.b = i;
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
                    int i = this.b;
                    float fMax = 768 / Math.max(bitmapCopy.getWidth(), bitmapCopy.getHeight());
                    int width = (int) (bitmapCopy.getWidth() * fMax);
                    if (width < 2) {
                        width = 2;
                    }
                    int i2 = (width / 2) * 2;
                    int height = (int) (bitmapCopy.getHeight() * fMax);
                    if (height < 2) {
                        height = 2;
                    }
                    int i3 = (height / 2) * 2;
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCopy, i2, i3, true);
                    if (bitmapCreateScaledBitmap != bitmapCopy) {
                        bitmapCopy.recycle();
                    }
                    if (C8711wQ.j == 0 && i2 > 0 && i3 > 0) {
                        C8711wQ.j = i2;
                        C8711wQ.k = i3;
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
                    bitmapCreateScaledBitmap.recycle();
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
