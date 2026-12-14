package com.google.android.libraries.barhopper;

import android.graphics.Bitmap;
import defpackage.AbstractC6079mb1;
import defpackage.C3528d33;
import defpackage.C4803hp;
import defpackage.C5070ip;
import defpackage.C6746p43;
import defpackage.C7554s53;
import defpackage.C8080u33;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class BarhopperV3 implements Closeable {
    public long O;

    private native void closeNative(long j);

    private native long createNativeWithClientOptions(byte[] bArr);

    private native byte[] recognizeBitmapNative(long j, Bitmap bitmap, RecognitionOptions recognitionOptions);

    private native byte[] recognizeBufferNative(long j, int i, int i2, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions);

    private native byte[] recognizeNative(long j, int i, int i2, byte[] bArr, RecognitionOptions recognitionOptions);

    public static C4803hp w(byte[] bArr) {
        bArr.getClass();
        try {
            C8080u33 c8080u33 = C8080u33.b;
            C7554s53 c7554s53 = C7554s53.c;
            return C4803hp.n(bArr, C8080u33.b);
        } catch (C6746p43 e) {
            throw new IllegalStateException("Received unexpected BarhopperResponse buffer: {0}", e);
        }
    }

    public final void c(C5070ip c5070ip) {
        if (this.O != 0) {
            return;
        }
        try {
            int iC = c5070ip.c();
            byte[] bArr = new byte[iC];
            C3528d33 c3528d33 = new C3528d33(bArr, iC);
            c5070ip.l(c3528d33);
            if (iC - c3528d33.d != 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            long jCreateNativeWithClientOptions = createNativeWithClientOptions(bArr);
            this.O = jCreateNativeWithClientOptions;
            if (jCreateNativeWithClientOptions == 0) {
                throw new IllegalArgumentException("Failed to create native pointer with client options.");
            }
        } catch (IOException e) {
            throw new RuntimeException(AbstractC6079mb1.e("Serializing ", C5070ip.class.getName(), " to a byte array threw an IOException (should never happen)."), e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j = this.O;
        if (j != 0) {
            closeNative(j);
            this.O = 0L;
        }
    }

    public final C4803hp d(int i, int i2, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions) {
        long j = this.O;
        if (j != 0) {
            return w(recognizeBufferNative(j, i, i2, byteBuffer, recognitionOptions));
        }
        throw new IllegalStateException("Native pointer does not exist.");
    }

    public final C4803hp g(int i, int i2, byte[] bArr, RecognitionOptions recognitionOptions) {
        long j = this.O;
        if (j != 0) {
            return w(recognizeNative(j, i, i2, bArr, recognitionOptions));
        }
        throw new IllegalStateException("Native pointer does not exist.");
    }

    public final C4803hp m(Bitmap bitmap, RecognitionOptions recognitionOptions) {
        if (this.O == 0) {
            throw new IllegalStateException("Native pointer does not exist.");
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            "Input bitmap config is not ARGB_8888. Converting it to ARGB_8888 from ".concat(String.valueOf(bitmap.getConfig()));
            bitmap = bitmap.copy(config2, bitmap.isMutable());
        }
        return w(recognizeBitmapNative(this.O, bitmap, recognitionOptions));
    }
}
