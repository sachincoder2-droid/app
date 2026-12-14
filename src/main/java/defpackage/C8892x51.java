package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* JADX INFO: renamed from: x51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8892x51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8892x51(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, String str) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8892x51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8892x51(interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        byte[] byteArray;
        Gg3.i(obj);
        Uri uri = Uri.parse(this.T);
        GD0 gd0 = MayaForegroundService.T5;
        MayaForegroundService mayaForegroundService = this.S;
        mayaForegroundService.getClass();
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            InputStream inputStreamOpenInputStream = mayaForegroundService.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                try {
                    BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                    AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(inputStreamOpenInputStream, th);
                        throw th2;
                    }
                }
            }
            int i = 1;
            while (true) {
                int i2 = i * 2;
                if (Math.max(options.outWidth, options.outHeight) / i2 < 1024) {
                    break;
                }
                i = i2;
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = i;
            InputStream inputStreamOpenInputStream2 = mayaForegroundService.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream2 == null) {
                return null;
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options2);
                if (bitmapDecodeStream == null) {
                    byteArray = null;
                } else {
                    float fMin = Math.min(1.0f, 1024 / Math.max(bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight()));
                    if (fMin < 1.0f) {
                        bitmapDecodeStream = Bitmap.createScaledBitmap(bitmapDecodeStream, (int) (bitmapDecodeStream.getWidth() * fMin), (int) (bitmapDecodeStream.getHeight() * fMin), true);
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmapDecodeStream.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                        AbstractC8254uh3.a(byteArrayOutputStream, null);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            AbstractC8254uh3.a(byteArrayOutputStream, th3);
                            throw th4;
                        }
                    }
                }
                AbstractC8254uh3.a(inputStreamOpenInputStream2, null);
                return byteArray;
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    AbstractC8254uh3.a(inputStreamOpenInputStream2, th5);
                    throw th6;
                }
            }
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError unused2) {
            AbstractC3806e6.c("IMAGE decode OOM for shared picture");
            return null;
        }
    }
}
