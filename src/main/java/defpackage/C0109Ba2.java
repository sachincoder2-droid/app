package defpackage;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Map;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: renamed from: Ba2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0109Ba2 {
    public final Interpreter a;
    public final float[] b = new float[128];
    public final float[] c = new float[128];
    public final float[][] d = {new float[512]};
    public final float[][][] e = {new float[][]{new float[64]}, new float[][]{new float[64]}};
    public final float[][][] f = {new float[][]{new float[64]}, new float[][]{new float[64]}};
    public final float[][] g = {new float[1]};
    public final float[][][] h;
    public final float[][][] i;
    public final Object[] j;
    public final Map k;

    public C0109Ba2(Context context) throws IOException {
        float[][] fArr = new float[2][];
        for (int i = 0; i < 2; i++) {
            fArr[i] = new float[64];
        }
        this.h = new float[][][]{fArr};
        float[][] fArr2 = new float[2][];
        for (int i2 = 0; i2 < 2; i2++) {
            fArr2[i2] = new float[64];
        }
        float[][][] fArr3 = {fArr2};
        this.i = fArr3;
        this.j = new Object[]{this.d, this.e, this.f};
        this.k = PU0.g(new C5911ly1(0, this.g), new C5911ly1(1, this.h), new C5911ly1(2, fArr3));
        InputStream inputStreamOpen = context.getAssets().open("guardian/silero_vad.tflite");
        try {
            byte[] bArrG = AbstractC9048xf3.g(inputStreamOpen);
            AbstractC8254uh3.a(inputStreamOpen, null);
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(bArrG.length).order(ByteOrder.nativeOrder());
            byteBufferOrder.put(bArrG);
            byteBufferOrder.rewind();
            Interpreter interpreter = new Interpreter(byteBufferOrder, C2215Vh1.a.d(1));
            try {
                if (interpreter.getInputTensorCount() == 3 && interpreter.getOutputTensorCount() == 3) {
                    b(interpreter.getInputTensor(0).shape(), new int[]{1, 512}, "input x");
                    b(interpreter.getInputTensor(1).shape(), new int[]{2, 1, 64}, "input h");
                    b(interpreter.getInputTensor(2).shape(), new int[]{2, 1, 64}, "input c");
                    b(interpreter.getOutputTensor(0).shape(), new int[]{1, 1}, "output prob");
                    b(interpreter.getOutputTensor(1).shape(), new int[]{1, 2, 64}, "output h");
                    b(interpreter.getOutputTensor(2).shape(), new int[]{1, 2, 64}, "output c");
                    this.a = interpreter;
                    return;
                }
                throw new IllegalArgumentException(("silero: expected 3 in / 3 out, got " + interpreter.getInputTensorCount() + "/" + interpreter.getOutputTensorCount()).toString());
            } catch (Throwable th) {
                interpreter.close();
                throw th;
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC8254uh3.a(inputStreamOpen, th2);
                throw th3;
            }
        }
    }

    public static void b(int[] iArr, int[] iArr2, String str) {
        if (Arrays.equals(iArr, iArr2)) {
            return;
        }
        throw new IllegalArgumentException(("silero: " + str + " shape " + AbstractC0450Ei.P(iArr) + ", expected " + AbstractC0450Ei.P(iArr2)).toString());
    }

    public final float a(float[] fArr, int i) {
        System.arraycopy(fArr, i, this.d[0], 0, 512);
        float[][][] fArr2 = this.e;
        float[] fArr3 = fArr2[0][0];
        float[] fArr4 = this.b;
        System.arraycopy(fArr4, 0, fArr3, 0, 64);
        System.arraycopy(fArr4, 64, fArr2[1][0], 0, 64);
        float[][][] fArr5 = this.f;
        float[] fArr6 = fArr5[0][0];
        float[] fArr7 = this.c;
        System.arraycopy(fArr7, 0, fArr6, 0, 64);
        System.arraycopy(fArr7, 64, fArr5[1][0], 0, 64);
        this.a.runForMultipleInputsOutputs(this.j, this.k);
        float[][][] fArr8 = this.h;
        System.arraycopy(fArr8[0][0], 0, fArr4, 0, 64);
        System.arraycopy(fArr8[0][1], 0, fArr4, 64, 64);
        float[][][] fArr9 = this.i;
        System.arraycopy(fArr9[0][0], 0, fArr7, 0, 64);
        System.arraycopy(fArr9[0][1], 0, fArr7, 64, 64);
        return this.g[0][0];
    }
}
